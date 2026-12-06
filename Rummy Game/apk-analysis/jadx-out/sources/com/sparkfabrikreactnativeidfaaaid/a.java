package com.sparkfabrikreactnativeidfaaaid;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import com.facebook.react.uimanager.ViewManager;
import java.util.Arrays;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ReactNativeIdfaAaidPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements o {
    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        l.f(reactApplicationContext, "reactContext");
        List<NativeModule> listAsList = Arrays.asList(new ReactNativeIdfaAaidModule(reactApplicationContext));
        l.b(listAsList, "Arrays.asList<NativeModu…AaidModule(reactContext))");
        return listAsList;
    }

    @Override // com.facebook.react.o
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        l.f(reactApplicationContext, "reactContext");
        return kotlin.collections.o.i();
    }
}
