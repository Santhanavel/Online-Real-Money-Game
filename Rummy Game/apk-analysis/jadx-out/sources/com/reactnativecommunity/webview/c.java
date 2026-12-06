package com.reactnativecommunity.webview;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import java.util.List;
import kotlin.collections.n;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNCWebViewPackage.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements o {
    @Override // com.facebook.react.o
    public List<RNCWebViewModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        l.f(reactApplicationContext, "reactContext");
        return n.d(new RNCWebViewModule(reactApplicationContext));
    }

    @Override // com.facebook.react.o
    public List<RNCWebViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        l.f(reactApplicationContext, "reactContext");
        return n.d(new RNCWebViewManager());
    }
}
