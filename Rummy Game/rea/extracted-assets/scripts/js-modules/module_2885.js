// Module ID: 2885
// Dependencies: [2886,2887,2888,2907,2893,2905,2910,2906,2909,2911,2912]
function(g,r,i,a,m,e,d){'use strict';var t=r(d[0]),n=r(d[1]),o=r(d[2]),s=r(d[3]);var u=(function u(c){var l=new o(c),p=n(o.prototype.request,l);return t.extend(p,o.prototype,l),t.extend(p,l),p.create=function(t){return u(s(c,t))},p})(r(d[4]));u.Axios=o,u.Cancel=r(d[5]),u.CancelToken=r(d[6]),u.isCancel=r(d[7]),u.VERSION=r(d[8]).version,u.all=function(t){return Promise.all(t)},u.spread=r(d[9]),u.isAxiosError=r(d[10]),m.exports=u,m.exports.default=u}
