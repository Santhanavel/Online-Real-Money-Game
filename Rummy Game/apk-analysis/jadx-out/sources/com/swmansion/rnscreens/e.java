package com.swmansion.rnscreens;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.List;

/* JADX INFO: compiled from: RNScreensPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.facebook.react.o {
    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(reactApplicationContext, "reactContext");
        return kotlin.collections.o.i();
    }

    @Override // com.facebook.react.o
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(reactApplicationContext, "reactContext");
        return kotlin.collections.o.k(new ScreenContainerViewManager(), new ScreenViewManager(), new ScreenStackViewManager(), new ScreenStackHeaderConfigViewManager(), new ScreenStackHeaderSubviewManager(), new SearchBarManager());
    }
}
