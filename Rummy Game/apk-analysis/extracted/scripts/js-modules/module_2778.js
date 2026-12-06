// Module ID: 2778
// Dependencies: [1,38,172,2,2502,970]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var n=t(r(d[1])),u=r(d[2]),f=r(d[3]),A=r(d[4]),_=r(d[5]),l=function(t){var l=(0,u.useState)(new f.Animated.Value(0)),o=(0,n.default)(l,1)[0],M=(0,u.useState)(!1),c=(0,n.default)(M,2),s=c[0],v=c[1];return(0,u.useEffect)(function(){var n=(0,A.AnimatedTiming)(o,1,_.MODAL_ANIMATION_TIME),u=(0,A.AnimatedTiming)(o,0,_.MODAL_ANIMATION_TIME);t?(v(!0),n.start()):u.start(function(){v(!1)})},[t]),[s,o]};e.default=l}
