// Module ID: 1398
// Dependencies: [1396,1397]
function(g,r,_i,a,m,e,d){var n=r(d[0]),o=r(d[1]);m.exports=function(t,f,i){var u=f&&i||0;'string'==typeof t&&(f='binary'===t?new Array(16):null,t=null);var l=(t=t||{}).random||(t.rng||n)();if(l[6]=15&l[6]|64,l[8]=63&l[8]|128,f)for(var v=0;v<16;++v)f[u+v]=l[v];return f||o(l)}}
