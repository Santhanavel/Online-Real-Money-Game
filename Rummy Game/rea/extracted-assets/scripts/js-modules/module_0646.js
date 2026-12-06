// Module ID: 646
// Dependencies: [1,172,643]
function(g,r,i,a,m,e,d){var n=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.useDeviceOrientationChange=function(n){var f=(0,t.useRef)();(0,t.useEffect)(function(){f.current=n},[n]),(0,t.useEffect)(function(){function n(n){f.current(n)}var t=u.default.getInitialOrientation();return n(t),u.default.addDeviceOrientationListener(n),function(){u.default.removeDeviceOrientationListener(n)}},[])};var t=r(d[1]),u=n(r(d[2]))}
