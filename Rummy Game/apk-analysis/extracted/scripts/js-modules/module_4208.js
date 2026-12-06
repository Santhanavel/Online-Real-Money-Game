// Module ID: 4208
// Dependencies: [4201,4207]
function(g,r,_i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.v4=void 0;var n=r(d[0]),o=r(d[1]);e.v4=function(t,i,u){var v=i&&u||0,f=o.rng();if(!t||t instanceof String||(t.random&&(f=t.random),t.rng&&(f=t.rng())),f[6]=15&f[6]|64,f[8]=63&f[8]|128,i)for(var c=0;c<16;c++)i[v+c]=f[c];return i||n.unparse(f)}}
