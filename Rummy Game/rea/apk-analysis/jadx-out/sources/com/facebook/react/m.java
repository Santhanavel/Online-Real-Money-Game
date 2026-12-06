package com.facebook.react;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;

/* JADX INFO: compiled from: ReactInstancePackage.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class m implements o {
    public abstract List<NativeModule> a(ReactApplicationContext reactApplicationContext, k kVar);

    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        throw new RuntimeException("ReactInstancePackage must be passed in the ReactInstanceManager.");
    }
}
