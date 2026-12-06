// Module ID: 2971
// Dependencies: [2972,2973]
function(g,r,_i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.addMatchingCardsToResults=void 0;var t=r(d[0]),n=r(d[1]);e.addMatchingCardsToResults=function(s,i,h){var c,l;for(c=0;c<i.patterns.length;c++){var o=i.patterns[c];if(n.matches(s,o)){var u=t.clone(i);l=Array.isArray(o)?String(o[0]).length:String(o).length,s.length>=l&&(u.matchStrength=l),h.push(u);break}}}}
