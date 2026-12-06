// Module ID: 645
// Dependencies: [1,172,643]
function(g,r,i,a,m,e,d){var n=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.useOrientationChange=function(n){var f=(0,t.useRef)();(0,t.useEffect)(function(){f.current=n},[n]),(0,t.useEffect)(function(){function n(n){f.current(n)}var t=u.default.getInitialOrientation();return n(t),u.default.addOrientationListener(n),function(){u.default.removeOrientationListener(n)}},[])};var t=r(d[1]),u=n(r(d[2]))}
