// Module ID: 725
// Dependencies: [720,726,721,723,724]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var t=r(d[0]),n=r(d[1]),s=r(d[2]),o=r(d[3]),c=r(d[4]);e.getFID=function(u,f){var p,v=n.getVisibilityWatcher(),b=s.initMetric('FID'),l=function(t){p&&t.startTime<v.firstHiddenTime&&(b.value=t.processingStart-t.startTime,b.entries.push(t),p(!0))},_=o.observe('first-input',l);_&&(p=t.bindReporter(u,b,f),c.onHidden(function(){_.takeRecords().map(l),_.disconnect()},!0))}}
