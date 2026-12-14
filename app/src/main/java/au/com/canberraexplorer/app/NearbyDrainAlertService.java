package au.com.canberraexplorer.app;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class NearbyDrainAlertService extends Service implements LocationListener {
    private static final String CHANNEL_ID = "nearby_drain_alerts";
    private static final int SERVICE_NOTIFICATION_ID = 4301;
    private static final double ALERT_RADIUS_METRES = 10000.0;
    private static final long ALERT_COOLDOWN_MS = 12L * 60L * 60L * 1000L;
    private static final long UPDATE_INTERVAL_MS = 5L * 60L * 1000L;
    private static final float MIN_DISTANCE_METRES = 500f;
    private final List<DrainPoint> points = new ArrayList<>();
    private LocationManager locationManager;

    private static class DrainPoint {
        final String id, name;
        final double lat, lon;
        DrainPoint(String id, String name, double lat, double lon) {
            this.id=id; this.name=name; this.lat=lat; this.lon=lon;
        }
    }

    @Override public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
    }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        if (!getSharedPreferences("canberra_explorer_drain_alerts", MODE_PRIVATE).getBoolean("enabled", false)) {
            stopSelf(); return START_NOT_STICKY;
        }
        startForeground(SERVICE_NOTIFICATION_ID, buildServiceNotification());
        loadPoints();
        beginLocationUpdates();
        return START_STICKY;
    }

    private void loadPoints() {
        points.clear();
        try (FileInputStream input = openFileInput("nearby_drain_alert_locations.json");
             BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            StringBuilder data = new StringBuilder(); char[] buffer = new char[8192]; int n;
            while ((n=reader.read(buffer))>0 && data.length()<4000000) data.append(buffer,0,n);
            JSONArray array = new JSONArray(data.toString());
            for (int i=0; i<array.length() && i<25000; i++) {
                JSONObject item=array.optJSONObject(i); if(item==null) continue;
                double lat=item.optDouble("lat", Double.NaN), lon=item.optDouble("lon", Double.NaN);
                if(!Double.isFinite(lat)||!Double.isFinite(lon)||Math.abs(lat)>90||Math.abs(lon)>180) continue;
                points.add(new DrainPoint(item.optString("id","point-"+i), item.optString("name","Mapped public surface-water asset"), lat, lon));
            }
        } catch (Exception ignored) { }
    }

    private void beginLocationUpdates() {
        if (locationManager == null) return;
        if (Build.VERSION.SDK_INT >= 23 &&
            checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) { stopSelf(); return; }
        if (Build.VERSION.SDK_INT >= 29 && checkSelfPermission(Manifest.permission.ACCESS_BACKGROUND_LOCATION) != PackageManager.PERMISSION_GRANTED) { stopSelf(); return; }
        try {
            if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER))
                locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, UPDATE_INTERVAL_MS, MIN_DISTANCE_METRES, this);
            if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                && locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER))
                locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, UPDATE_INTERVAL_MS, MIN_DISTANCE_METRES, this);
            Location last = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            if (last == null && checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)
                last = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            if (last != null) checkNearby(last);
        } catch (SecurityException ignored) { stopSelf(); }
    }

    @Override public void onLocationChanged(Location location) { if(location!=null) checkNearby(location); }
    @Override public void onStatusChanged(String provider, int status, Bundle extras) { }
    @Override public void onProviderEnabled(String provider) { }
    @Override public void onProviderDisabled(String provider) { }

    private void checkNearby(Location userLocation) {
        long now=System.currentTimeMillis();
        android.content.SharedPreferences prefs=getSharedPreferences("canberra_explorer_drain_alerts", MODE_PRIVATE);
        if(now-prefs.getLong("last_summary_alert",0L) < ALERT_COOLDOWN_MS) return;
        class Nearby {
            final DrainPoint point; final float distance;
            Nearby(DrainPoint point,float distance){this.point=point;this.distance=distance;}
        }
        List<Nearby> nearby=new ArrayList<>();
        for(DrainPoint point:points) {
            float[] result=new float[1];
            Location.distanceBetween(userLocation.getLatitude(), userLocation.getLongitude(), point.lat, point.lon, result);
            if(result[0] <= ALERT_RADIUS_METRES) nearby.add(new Nearby(point,result[0]));
        }
        if(nearby.isEmpty()) return;
        java.util.Collections.sort(nearby,(a,b)->Float.compare(a.distance,b.distance));
        prefs.edit().putLong("last_summary_alert",now).apply();
        showNearbySummaryNotification(nearby);
    }

    private void showNearbySummaryNotification(List<?> rawNearby) {
        @SuppressWarnings("unchecked")
        List<Object> nearby=(List<Object>)rawNearby;
        Object first=nearby.get(0);
        try {
            java.lang.reflect.Field pointField=first.getClass().getDeclaredField("point");
            java.lang.reflect.Field distanceField=first.getClass().getDeclaredField("distance");
            pointField.setAccessible(true); distanceField.setAccessible(true);
            DrainPoint closest=(DrainPoint)pointField.get(first);
            float closestDistance=distanceField.getFloat(first);
            Intent open=new Intent(this, MainActivity.class);
            open.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            open.putExtra("drain_alert_name",closest.name);
            open.putExtra("drain_alert_lat",closest.lat);
            open.putExtra("drain_alert_lon",closest.lon);
            PendingIntent pending=PendingIntent.getActivity(this, 4302, open,
                PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0));
            StringBuilder details=new StringBuilder();
            int limit=Math.min(5,nearby.size());
            for(int i=0;i<limit;i++) {
                Object item=nearby.get(i);
                DrainPoint point=(DrainPoint)item.getClass().getDeclaredField("point").get(item);
                float distance=item.getClass().getDeclaredField("distance").getFloat(item);
                if(details.length()>0)details.append("\\n");
                details.append(point.name).append(" · ").append(formatDistance(distance));
            }
            String text=nearby.size()+" mapped surface locations within 10 km. Closest: "+closest.name+" · "+formatDistance(closestDistance);
            Notification notification=new NotificationCompat.Builder(this,CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_map)
                .setContentTitle("Mapped Drains locations nearby")
                .setContentText(text)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(text+"\\n\\nNearby:\\n"+details+"\\n\\nSurface map references only. Stay on public paths; never enter stormwater infrastructure."))
                .setContentIntent(pending).setAutoCancel(true).setPriority(NotificationCompat.PRIORITY_DEFAULT).build();
            NotificationManager manager=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);
            if(manager!=null) manager.notify(4302,notification);
        } catch(Exception ignored) { }
    }

    private String formatDistance(float distance) {
        return distance<1000?Math.round(distance)+" m":String.format(java.util.Locale.getDefault(),"%.1f km",distance/1000.0);
    }

    private Notification buildServiceNotification() {
        Intent open=new Intent(this,MainActivity.class);
        PendingIntent pending=PendingIntent.getActivity(this,0,open,PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0));
        return new NotificationCompat.Builder(this,CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
            .setContentTitle("Nearby Drains alerts are on")
            .setContentText("Checking mapped public surface locations within 10 km.")
            .setContentIntent(pending).setOngoing(true).setPriority(NotificationCompat.PRIORITY_LOW).build();
    }

    private void createNotificationChannel() {
        if(Build.VERSION.SDK_INT>=26) {
            NotificationChannel channel=new NotificationChannel(CHANNEL_ID,"Nearby Drains alerts",NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("Opt-in alerts for mapped public surface-water locations within 10 km.");
            NotificationManager manager=(NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE);
            if(manager!=null) manager.createNotificationChannel(channel);
        }
    }

    @Override public void onDestroy() {
        if(locationManager!=null) locationManager.removeUpdates(this);
        super.onDestroy();
    }
    @Override public IBinder onBind(Intent intent) { return null; }
}