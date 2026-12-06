// Module ID: 2873
// Dependencies: [1,2874,2918]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var n=r(d[1]),c=t(r(d[2])),l={recordEvent:function(t,c){(0,n.getSDKCallbacks)().logEvent(t,c)},trackEvent:function(t,l){try{(0,n.getSDKCallbacks)().trackCleverTapEvents(t,l)}catch(t){c.default.write("Error in recording CleverTap Events "+JSON.stringify(t))}}};e.default=l}
