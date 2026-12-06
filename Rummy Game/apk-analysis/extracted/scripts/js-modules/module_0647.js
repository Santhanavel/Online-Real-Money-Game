// Module ID: 647
// Dependencies: [1,172,643]
function(g,r,i,a,m,e,d){var n=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.useLockListener=function(n){var c=(0,t.useRef)();(0,t.useEffect)(function(){c.current=n},[n]),(0,t.useEffect)(function(){function n(n){c.current(n)}return u.default.addLockListener(n),function(){u.default.removeLockListener(n)}},[])};var t=r(d[1]),u=n(r(d[2]))}
