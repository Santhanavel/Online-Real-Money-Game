// Module ID: 1718
// Dependencies: [1,38,172,2,1649,1614]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.useAHHandDeckCard=e.asd=void 0;var n=t(r(d[1])),u=r(d[2]),_=r(d[3]),A=r(d[4]),s=r(d[5]);e.useAHHandDeckCard=function(t,N,c){var f=(0,u.useState)(new _.Animated.ValueXY(t)),I=(0,n.default)(f,1)[0],o=(0,A.AnimatedTiming)(I,t,c?s.HAND_DECK_PAN_IN_PROGRESS_ANIMATION_TIME:s.HAND_DECK_ANIMATION_TIME);return(0,u.useEffect)(function(){N?I.setValue(t):o.start()},[t.x,t.y]),[I]};e.asd=1}
