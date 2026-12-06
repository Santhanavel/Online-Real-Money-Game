// Module ID: 2976
// Dependencies: []
function(g,r,i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.cardholderName=void 0;var t=/^[\d\s-]*$/,n=255;function l(t,n){return{isValid:t,isPotentiallyValid:n}}e.cardholderName=function(o){return"string"!=typeof o?l(!1,!1):0===o.length?l(!1,!0):o.length>n?l(!1,!1):t.test(o)?l(!1,!0):l(!0,!0)}}
