// Module ID: 1689
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var o=r(d[0]),t=function(t){var n=t.message,v=void 0===n?'':n,u=t.duration,f=void 0===u?2e3:u,s=t.gravity,l=void 0===s?o.ToastAndroid.BOTTOM:s;'android'===o.Platform.OS&&o.ToastAndroid.showWithGravity(v,f,l)};e.default=t}
