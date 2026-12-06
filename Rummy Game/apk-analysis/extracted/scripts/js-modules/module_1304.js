// Module ID: 1304
// Dependencies: [1219,1221,1220,1295,1302]
function(g,r,i,a,m,_e,d){'use strict';var n=r(d[0]),t=r(d[1]),e=(g=r(d[2]),r(d[3])),o=r(d[4]);n(n.P+n.R,'Promise',{finally:function(n){var u=e(this,t.Promise||g.Promise),f='function'==typeof n;return this.then(f?function(t){return o(u,n()).then(function(){return t})}:n,f?function(t){return o(u,n()).then(function(){throw t})}:n)}})}
