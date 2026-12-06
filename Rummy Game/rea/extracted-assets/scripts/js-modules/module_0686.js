// Module ID: 686
// Dependencies: [685,683]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var t=r(d[0]),n=r(d[1]);e.createClientReportEnvelope=function(o,c,p){var s=[{type:'client_report'},{timestamp:p||n.dateTimestampInSeconds(),discarded_events:o}];return t.createEnvelope(c?{dsn:c}:{},[s])}}
