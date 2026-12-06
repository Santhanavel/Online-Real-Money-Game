// Module ID: 1472
// Dependencies: [1223,1227,1297]
function(g,r,_i,a,m,e,d){'use strict';var n=r(d[0]),t=r(d[1]),o=r(d[2]),i=[].slice,c={},u=function(n,t,o){if(!(t in c)){for(var i=[],u=0;u<t;u++)i[u]='a['+u+']';c[t]=Function('F,a','return new F('+i.join(',')+')')}return c[t](n,o)};m.exports=Function.bind||function(c){var f=n(this),p=i.call(arguments,1),s=function n(){var t=p.concat(i.call(arguments));return this instanceof n?u(f,t.length,t):o(f,t,c)};return t(f.prototype)&&(s.prototype=f.prototype),s}}
