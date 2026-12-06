// Module ID: 2983
// Dependencies: []
function(g,r,i,a,m,e,d){"use strict";function t(t,n,o){return{isValid:t,isPotentiallyValid:n,isValidForThisYear:o||!1}}Object.defineProperty(e,"__esModule",{value:!0}),e.expirationMonth=void 0,e.expirationMonth=function(n){var o=(new Date).getMonth()+1;if("string"!=typeof n)return t(!1,!1);if(""===n.replace(/\s/g,"")||"0"===n)return t(!1,!0);if(!/^\d*$/.test(n))return t(!1,!1);var u=parseInt(n,10);if(isNaN(Number(n)))return t(!1,!1);var s=u>0&&u<13;return t(s,s,s&&u>=o)}}
