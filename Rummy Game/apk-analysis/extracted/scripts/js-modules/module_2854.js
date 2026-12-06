// Module ID: 2854
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.SCREEN_WIDTH=e.SCREEN_HEIGHT=void 0,e.default=function(o){var n='height'===(arguments.length>1&&void 0!==arguments[1]?arguments[1]:'width')?o*E:o*u;if('ios'===t.Platform.OS)return Math.round(t.PixelRatio.roundToNearestPixel(n));return Math.round(t.PixelRatio.roundToNearestPixel(n))};var t=r(d[0]),o=t.Dimensions.get('window'),n=o.width,h=o.height;e.SCREEN_HEIGHT=h,e.SCREEN_WIDTH=n;var u=Math.min(n,h)/360,E=Math.max(h,n)/640}
