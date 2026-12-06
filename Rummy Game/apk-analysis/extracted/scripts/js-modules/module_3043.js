// Module ID: 3043
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var o=r(d[0]),t=function(t){var n=t.message,v=void 0===n?'':n,s=t.duration,f=void 0===s?2e3:s,l=t.gravity,u=void 0===l?o.ToastAndroid.BOTTOM:l,c=t.cb,O=void 0===c?function(){}:c;'android'===o.Platform.OS?o.ToastAndroid.showWithGravity(v,f,u):'ios'===o.Platform.OS&&o.Alert.alert(v,void 0,[{onPress:O}])};e.default=t}
