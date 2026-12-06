// Module ID: 4206
// Dependencies: [4202]
function(g,r,_i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.stringify=void 0;for(var i=r(d[0]),t=[],n=0;n<256;++n)t.push((n+256).toString(16).substr(1));e.stringify=function(n){var o=arguments.length>1&&void 0!==arguments[1]?arguments[1]:0,s=(t[n[o+0]]+t[n[o+1]]+t[n[o+2]]+t[n[o+3]]+'-'+t[n[o+4]]+t[n[o+5]]+'-'+t[n[o+6]]+t[n[o+7]]+'-'+t[n[o+8]]+t[n[o+9]]+'-'+t[n[o+10]]+t[n[o+11]]+t[n[o+12]]+t[n[o+13]]+t[n[o+14]]+t[n[o+15]]).toLowerCase();if(!i.validate(s))throw TypeError('Stringified UUID is invalid');return s}}
