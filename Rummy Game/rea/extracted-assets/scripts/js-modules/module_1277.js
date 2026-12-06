// Module ID: 1277
// Dependencies: [1222,1214,1253,1242,1278]
function(g,r,i,a,m,e,d){var n=r(d[0]),t=r(d[1]),u=r(d[2]),s=r(d[3]),c=r(d[4]);m.exports=function(f,o){var v=1==f,h=2==f,l=3==f,p=4==f,_=6==f,w=5==f||_,x=o||c;return function(c,o,b){for(var j,k,q=u(c),y=t(q),z=n(o,b,3),A=s(y.length),B=0,C=v?x(c,A):h?x(c,0):void 0;A>B;B++)if((w||B in y)&&(k=z(j=y[B],B,q),f))if(v)C[B]=k;else if(k)switch(f){case 3:return!0;case 5:return j;case 6:return B;case 2:C.push(j)}else if(p)return!1;return _?-1:l||p?p:C}}}
