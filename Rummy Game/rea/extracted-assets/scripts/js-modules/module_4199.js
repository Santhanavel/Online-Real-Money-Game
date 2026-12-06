// Module ID: 4199
// Dependencies: [4200]
function(g,r,_i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.parse=void 0;var t=r(d[0]);e.parse=function(o,n,u){var c=n&&u||0,f=0;for(n=n||[],o.toLowerCase().replace(/[0-9a-f]{2}/g,function(o){return f<16&&n&&(n[c+f++]=t.hexToByte[o]),''});f<16;)n[c+f++]=0;return n}}
