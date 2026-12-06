// Module ID: 1237
// Dependencies: [1226,1238,1248,1245,1231,1249]
function(g,r,_i,a,m,e,d){var t=r(d[0]),n=r(d[1]),o=r(d[2]),c=r(d[3])('IE_PROTO'),p=function(){},i=function(){var t,n=r(d[4])('iframe'),c=o.length;for(n.style.display='none',r(d[5]).appendChild(n),n.src='javascript:',(t=n.contentWindow.document).open(),t.write("<script>document.F=Object<\/script>"),t.close(),i=t.F;c--;)delete i.prototype[o[c]];return i()};m.exports=Object.create||function(o,l){var u;return null!==o?(p.prototype=t(o),u=new p,p.prototype=null,u[c]=o):u=i(),void 0===l?u:n(u,l)}}
