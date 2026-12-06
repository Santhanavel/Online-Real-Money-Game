// Module ID: 2975
// Dependencies: []
function(g,r,i,a,m,e,d){"use strict";function t(t){var n=t.filter(function(t){return t.matchStrength}).length;return n>0&&n===t.length}Object.defineProperty(e,"__esModule",{value:!0}),e.findBestMatch=void 0,e.findBestMatch=function(n){return t(n)?n.reduce(function(t,n){return t?Number(t.matchStrength)<Number(n.matchStrength)?n:t:n}):null}}
