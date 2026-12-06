// Module ID: 4101
// Dependencies: []
function(g,r,_i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var t={isFileURI:function(t){return'string'==typeof t&&/^RNFetchBlob-file\:\/\//.test(t)},isJSONStreamURI:function(t){return'string'==typeof t&&/^JSONStream\:\/\//.test(t)},removeURIScheme:function(t,n){n=n||1;for(var i=t,o=0;o<n;o++)i=String(i).replace(/^[^\:]+\:\/\//,'');return String(i)},unwrapFileURI:function(t){return String(t).replace(/^RNFetchBlob-file\:\/\//,'')}};e.default=t}
