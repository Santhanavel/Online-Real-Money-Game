// Module ID: 1255
// Dependencies: [1243,1216]
function(g,r,_i,_a,m,e,d){var t=r(d[0]),n=r(d[1]);m.exports=function(c){return function(o,i){var a,u,h=String(n(o)),f=t(i),v=h.length;return f<0||f>=v?c?'':void 0:(a=h.charCodeAt(f))<55296||a>56319||f+1===v||(u=h.charCodeAt(f+1))<56320||u>57343?c?h.charAt(f):a:c?h.slice(f,f+2):u-56320+(a-55296<<10)+65536}}}
