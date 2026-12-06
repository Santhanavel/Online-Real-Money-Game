// Module ID: 1174
// Dependencies: [1175,1176]
function(g,r,i,a,m,_e,d){var e=r(d[0]),t=r(d[1]);m.exports=function(n){var c=n.xdomain,o=n.xscheme,u=n.enablesXDR;try{if("undefined"!=typeof XMLHttpRequest&&(!c||e))return new XMLHttpRequest}catch(e){}try{if("undefined"!=typeof XDomainRequest&&!o&&u)return new XDomainRequest}catch(e){}if(!c)try{return new(t[["Active"].concat("Object").join("X")])("Microsoft.XMLHTTP")}catch(e){}}}
