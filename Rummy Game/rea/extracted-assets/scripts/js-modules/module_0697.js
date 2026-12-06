// Module ID: 697
// Dependencies: [656,658]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var n=r(d[0]),t=r(d[1]);e.initAndBind=function(u,l){!0===l.debug&&t.isDebugBuild()&&t.logger.enable();var o=n.getCurrentHub(),b=o.getScope();b&&b.update(l.initialScope);var c=new u(l);o.bindClient(c)}}
