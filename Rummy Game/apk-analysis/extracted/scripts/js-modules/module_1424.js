// Module ID: 1424
// Dependencies: [9,10]
function(g,r,i,a,m,e,d){"use strict";var t=r(d[0]),n=r(d[1]);Object.defineProperty(e,"__esModule",{value:!0}),e.Configuration=void 0;var o=(function(){function o(n){var s=arguments.length>1&&void 0!==arguments[1]?arguments[1]:{};t(this,o);var u=s.notifications||{},c="https://ers."+(u.region||s.region||'us1')+".twilio.com/v1/registrations";this.registrarUrl=u.ersUrl||c,this._token=n}return n(o,[{key:"updateToken",value:function(t){this._token=t}},{key:"token",get:function(){return this._token}}]),o})();e.Configuration=o}
