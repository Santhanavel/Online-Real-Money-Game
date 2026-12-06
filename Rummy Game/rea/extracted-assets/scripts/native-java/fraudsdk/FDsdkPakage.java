package com.gameskraft.fraudsdk;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FDsdkPakage.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class FDsdkPakage implements o {
    public List<Class<? extends JavaScriptModule>> createJSModules() {
        throw new j(l.l("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        l.e(reactApplicationContext, "reactContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RNWrapper(reactApplicationContext));
        return arrayList;
    }

    @Override // com.facebook.react.o
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        l.e(reactApplicationContext, "reactContext");
        return kotlin.collections.o.i();
    }
}
