// Module ID: 1098
// Dependencies: [2,1099]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var t=r(d[0]),o=t.NativeModules,c=t.TurboModuleRegistry,l=r(d[1]),S=o.PlatformLocalStorage||o.RNC_AsyncSQLiteDBStorage||o.RNCAsyncStorage;!S&&l()&&(S=c?c.get('AsyncSQLiteDBStorage')||c.get('AsyncLocalStorage'):o.AsyncSQLiteDBStorage||o.AsyncLocalStorage);var n=S;e.default=n}
