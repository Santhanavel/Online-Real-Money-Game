// Module ID: 957
// Dependencies: [1,958,960,963,1022,970]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.navigate=e.default=void 0;var n=t(r(d[1])),l=t(r(d[2])),u=r(d[3]),v=r(d[4]),c=r(d[5]),f=function(t,f){switch(t){case c.NAVIGATION_ROUTES.BACK:case c.NAVIGATION_ROUTES.LOBBY:setTimeout(function(){n.default.isBridgeActive()&&!l.default.isFeatureEnabled(u.SDK_FEATURE.Lobby)?n.default.navigateToLobby():(0,v.getSDKCallbacks)().navigate(t,f)},0);break;default:(0,v.getSDKCallbacks)().navigate(t,f)}};e.navigate=f;var o={navigate:f};e.default=o}
