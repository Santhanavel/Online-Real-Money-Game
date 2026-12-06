// Module ID: 2984
// Dependencies: []
function(g,r,_i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.cvv=void 0;var n=3;function t(n,t){for(var i=0;i<n.length;i++)if(t===n[i])return!0;return!1}function i(t){for(var i=n,l=0;l<t.length;l++)i=t[l]>i?t[l]:i;return i}function l(n,t){return{isValid:n,isPotentiallyValid:t}}e.cvv=function(o,u){return void 0===u&&(u=n),u=u instanceof Array?u:[u],"string"!=typeof o?l(!1,!1):/^\d*$/.test(o)?t(u,o.length)?l(!0,!0):o.length<Math.min.apply(null,u)?l(!1,!0):o.length>i(u)?l(!1,!1):l(!0,!0):l(!1,!1)}}
