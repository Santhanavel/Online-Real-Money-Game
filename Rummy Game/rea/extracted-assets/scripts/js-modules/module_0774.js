// Module ID: 774
// Dependencies: [279,775,90]
function(g,r,i,a,m,e,d){'use strict';var n=r(d[0]),t=r(d[1]);m.exports=function(s){var o,u,c,l;return n.async(function(f){for(;;)switch(f.prev=f.next){case 0:if((u=t()).bundleLoadedFromServer){f.next=3;break}throw new Error('Bundle was not loaded from Metro.');case 3:return c=null!=(o=g.fetch)?o:r(d[2]),f.next=6,n.awrap(c(u.url+'symbolicate',{method:'POST',body:JSON.stringify({stack:s})}));case 6:return l=f.sent,f.next=9,n.awrap(l.json());case 9:return f.abrupt("return",f.sent);case 10:case"end":return f.stop()}},null,null,null,Promise)}}
