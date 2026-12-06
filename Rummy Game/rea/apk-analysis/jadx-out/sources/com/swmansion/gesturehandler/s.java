package com.swmansion.gesturehandler;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.util.List;

/* JADX INFO: compiled from: RNGestureHandlerPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements com.facebook.react.o {
    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(reactApplicationContext, "reactContext");
        return kotlin.collections.n.d(new RNGestureHandlerModule(reactApplicationContext));
    }

    @Override // com.facebook.react.o
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(reactApplicationContext, "reactContext");
        return kotlin.collections.o.k(new RNGestureHandlerRootViewManager(), new RNGestureHandlerButtonViewManager());
    }
}
