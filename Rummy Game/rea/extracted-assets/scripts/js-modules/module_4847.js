// Module ID: 4847
// Dependencies: [1,3181,4255]
function(g,r,i,a,m,e,d){var n=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.initDeeplinkListener=e.getLaunchDeeplinkParam=void 0;var t=n(r(d[1])),u=r(d[2]);e.initDeeplinkListener=function(n){return(0,t.default)().onLink(function(t){var l=(0,u.deeplinkParser)(t.url);void 0!=l.extras&&(l.extras.link=t.url),n(l)})};e.getLaunchDeeplinkParam=function(){return new Promise(function(n){(0,t.default)().getInitialLink().then(function(t){if(t){var l=(0,u.deeplinkParser)(t.url);void 0!=l.extras&&(l.extras.link=t.url),n(l)}})})}}
