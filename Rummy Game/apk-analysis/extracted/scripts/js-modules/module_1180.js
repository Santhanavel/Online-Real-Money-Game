// Module ID: 1180
// Dependencies: [1181,1183]
function(g,r,_i,a,m,e,d){var o=r(d[0]),n=r(d[1]),t=String.fromCharCode(30);m.exports={protocol:4,encodePacket:o,encodePayload:function(n,c){var f=n.length,i=new Array(f),u=0;n.forEach(function(n,l){o(n,!1,function(o){i[l]=o,++u===f&&c(i.join(t))})})},decodePacket:n,decodePayload:function(o,c){for(var f=o.split(t),i=[],u=0;u<f.length;u++){var l=n(f[u],c);if(i.push(l),"error"===l.type)break}return i}}}
