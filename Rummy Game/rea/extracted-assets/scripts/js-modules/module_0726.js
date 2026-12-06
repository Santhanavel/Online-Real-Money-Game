// Module ID: 726
// Dependencies: [658,724]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var t=r(d[0]),n=r(d[1]),o=-1;e.getVisibilityWatcher=function(){return o<0&&(o='hidden'===t.getGlobalObject().document.visibilityState?0:1/0,n.onHidden(function(t){var n=t.timeStamp;o=n},!0)),{get firstHiddenTime(){return o}}}}
