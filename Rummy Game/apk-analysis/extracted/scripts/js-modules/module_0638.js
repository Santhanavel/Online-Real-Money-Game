// Module ID: 638
// Dependencies: [172,618,639]
function(g,r,i,a,m,e,d){"use strict";e.__esModule=!0,e.createStoreHook=n,e.useStore=void 0;var t=r(d[0]),o=r(d[1]),u=r(d[2]);function n(n){void 0===n&&(n=o.ReactReduxContext);var c=n===o.ReactReduxContext?u.useReduxContext:function(){return(0,t.useContext)(n)};return function(){return c().store}}var c=n();e.useStore=c}
