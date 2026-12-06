// Module ID: 2957
// Dependencies: []
function(g,r,i,a,m,e,d){'use strict';var n=function(n){switch(typeof n){case'string':return n;case'boolean':return n?'true':'false';case'number':return isFinite(n)?n:'';default:return''}};m.exports=function(o,t,c,u){return t=t||'&',c=c||'=',null===o&&(o=void 0),'object'==typeof o?Object.keys(o).map(function(u){var s=encodeURIComponent(n(u))+c;return Array.isArray(o[u])?o[u].map(function(o){return s+encodeURIComponent(n(o))}).join(t):s+encodeURIComponent(n(o[u]))}).join(t):u?encodeURIComponent(n(u))+c+encodeURIComponent(n(o)):''}}
