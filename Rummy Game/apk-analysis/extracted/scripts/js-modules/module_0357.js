// Module ID: 357
// Dependencies: [1,358,6]
function(g,r,_i,a,m,e,d){var n=r(d[0]),t=n(r(d[1])),i=[];n(r(d[2])).default.addListener('hardwareBackPress',function(){for(var n=i.length-1;n>=0;n--)if(i[n]())return;f.exitApp()});var f={exitApp:function(){t.default&&t.default.invokeDefaultBackPressHandler()},addEventListener:function(n,t){return-1===i.indexOf(t)&&i.push(t),{remove:function(){return f.removeEventListener(n,t)}}},removeEventListener:function(n,t){-1!==i.indexOf(t)&&i.splice(i.indexOf(t),1)}};m.exports=f}
