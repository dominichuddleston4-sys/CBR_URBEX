const CACHE_NAME="canberra-explorer-v43";
const APP_SHELL=["./","./index.html","./manifest.json","./icon.svg","./icon-192.png","./icon-512.png","./places.json","./sigma-map-leads.js"];
self.addEventListener("install",event=>{
  event.waitUntil(caches.open(CACHE_NAME).then(cache=>cache.addAll(APP_SHELL)));
});
self.addEventListener("activate",event=>{
  event.waitUntil(caches.keys().then(keys=>Promise.all(
    keys.filter(key=>key.startsWith("canberra-explorer-")&&key!==CACHE_NAME).map(key=>caches.delete(key))
  )).then(()=>self.clients.claim()));
});
self.addEventListener("fetch",event=>{
  const request=event.request;
  if(request.method!=="GET")return;
  const url=new URL(request.url);
  // Do not cache authentication, Firebase, photo, map-tile or third-party responses.
  if(url.origin!==self.location.origin){event.respondWith(fetch(request));return;}
  const refreshable=request.mode==="navigate"||url.pathname.endsWith("/index.html")||url.pathname.endsWith("/places.json")||url.pathname.endsWith("/sigma-map-leads.js");
  if(refreshable){
    event.respondWith(fetch(request,{cache:"no-store"}).then(response=>{
      if(response&&response.ok){
        const copy=response.clone();
        event.waitUntil(caches.open(CACHE_NAME).then(cache=>cache.put(request,copy)).catch(()=>{}));
      }
      return response;
    }).catch(()=>caches.match(request).then(cached=>cached||caches.match("./index.html"))));
    return;
  }
  event.respondWith(caches.match(request).then(cached=>cached||fetch(request).then(response=>{
    if(response&&response.ok){
      const copy=response.clone();
      event.waitUntil(caches.open(CACHE_NAME).then(cache=>cache.put(request,copy)).catch(()=>{}));
    }
    return response;
  })));
});
self.addEventListener("message",event=>{
  if(event.data&&event.data.type==="SKIP_WAITING")self.skipWaiting();
});
