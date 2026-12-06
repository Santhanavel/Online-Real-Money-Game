// Module ID: 3842
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.getBoundaryCrossedAnim=function(t,o){return n.Animated.spring(t,{overshootClamping:!0,toValue:o,useNativeDriver:!0})},e.getPanMomentumDecayAnim=function(t,o){return n.Animated.decay(t,{velocity:o,deceleration:.994,useNativeDriver:!0})},e.getZoomToAnimation=function(t,o){return n.Animated.timing(t,{easing:n.Easing.out(n.Easing.ease),toValue:o,useNativeDriver:!0})};var n=r(d[0])}
