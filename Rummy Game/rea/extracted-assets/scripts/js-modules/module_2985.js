// Module ID: 2985
// Dependencies: []
function(g,r,i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.postalCode=void 0;var t=3;function n(t,n){return{isValid:t,isPotentiallyValid:n}}e.postalCode=function(o,l){void 0===l&&(l={});var s=l.minLength||t;return"string"!=typeof o?n(!1,!1):o.length<s?n(!1,!0):n(!0,!0)}}
