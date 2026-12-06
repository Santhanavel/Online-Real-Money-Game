// Module ID: 3572
// Dependencies: [501,506,490,483,505,493,502,496]
function(g,r,i,a,m,e,d){var t=r(d[0]),n=r(d[1]),o=r(d[2]),f=r(d[3]),u=r(d[4]),c=r(d[5]),p=r(d[6]),l=r(d[7]),s='[object Map]',y='[object Set]',b=Object.prototype.hasOwnProperty;m.exports=function(h){if(null==h)return!0;if(u(h)&&(f(h)||'string'==typeof h||'function'==typeof h.splice||c(h)||l(h)||o(h)))return!h.length;var j=n(h);if(j==s||j==y)return!h.size;if(p(h))return!t(h).length;for(var v in h)if(b.call(h,v))return!1;return!0}}
