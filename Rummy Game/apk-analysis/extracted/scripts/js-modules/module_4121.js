// Module ID: 4121
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var o=r(d[0]),t=o.NativeModules.RNFetchBlob;var u={openDocument:function(u,n){return'ios'===o.Platform.OS?t.openDocument('file://'+u,n):Promise.reject('RNFetchBlob.previewDocument only supports IOS.')},previewDocument:function(u,n){return'ios'===o.Platform.OS?t.previewDocument('file://'+u,n):Promise.reject('RNFetchBlob.openDocument only supports IOS.')},excludeFromBackupKey:function(o){return t.excludeFromBackupKey('file://'+o)}};e.default=u}
