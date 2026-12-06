// Module ID: 1173
// Dependencies: [1174,1177,1189,1190]
function(g,r,i,a,m,e,d){var o=r(d[0]),n=r(d[1]),t=r(d[2]),c=r(d[3]);e.polling=function(c){var f=!1,l=!1,p=!1!==c.jsonp;if("undefined"!=typeof location){var s="https:"===location.protocol,u=location.port;u||(u=s?443:80),f=c.hostname!==location.hostname||u!==c.port,l=c.secure!==s}if(c.xdomain=f,c.xscheme=l,"open"in new o(c)&&!c.forceJSONP)return new n(c);if(!p)throw new Error("JSONP disabled");return new t(c)},e.websocket=c}
