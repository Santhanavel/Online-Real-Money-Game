// Module ID: 719
// Dependencies: [720,721,723,724]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var t=r(d[0]),n=r(d[1]),u=r(d[2]),o=r(d[3]);e.getCLS=function(s,l){var v,c=n.initMetric('CLS',0),f=0,h=[],p=function(t){if(t&&!t.hadRecentInput){var n=h[0],u=h[h.length-1];f&&0!==h.length&&t.startTime-u.startTime<1e3&&t.startTime-n.startTime<5e3?(f+=t.value,h.push(t)):(f=t.value,h=[t]),f>c.value&&(c.value=f,c.entries=h,v&&v())}},T=u.observe('layout-shift',p);T&&(v=t.bindReporter(s,c,l),o.onHidden(function(){T.takeRecords().map(p),v(!0)}))}}
