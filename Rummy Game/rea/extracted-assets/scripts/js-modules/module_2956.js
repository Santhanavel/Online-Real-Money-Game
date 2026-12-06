// Module ID: 2956
// Dependencies: []
function(g,r,_i,a,m,e,d){'use strict';function t(t,n){return Object.prototype.hasOwnProperty.call(t,n)}m.exports=function(n,o,s,p){o=o||'&',s=s||'=';var u={};if('string'!=typeof n||0===n.length)return u;var c=/\+/g;n=n.split(o);var i=1e3;p&&'number'==typeof p.maxKeys&&(i=p.maxKeys);var f=n.length;i>0&&f>i&&(f=i);for(var y=0;y<f;++y){var l,v,b,h,x=n[y].replace(c,'%20'),O=x.indexOf(s);O>=0?(l=x.substr(0,O),v=x.substr(O+1)):(l=x,v=''),b=decodeURIComponent(l),h=decodeURIComponent(v),t(u,b)?Array.isArray(u[b])?u[b].push(h):u[b]=[u[b],h]:u[b]=h}return u}}
