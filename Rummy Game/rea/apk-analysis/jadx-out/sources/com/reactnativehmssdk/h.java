package com.reactnativehmssdk;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import com.facebook.react.uimanager.ViewManager;
import java.util.List;
import kotlin.collections.n;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HmssdkPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements o {
    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        l.e(reactApplicationContext, "reactContext");
        return n.d(new HMSManager(reactApplicationContext));
    }

    @Override // com.facebook.react.o
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        l.e(reactApplicationContext, "reactContext");
        return n.d(new HMSSDKViewManager());
    }
}
