package com.facebook.react;

import com.facebook.react.bridge.CxxModuleWrapper;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReactPackageTurboModuleManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends TurboModuleManagerDelegate {
    private final List<t> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<t, Map<String, ReactModuleInfo>> f3115b;
    private final ReactApplicationContext c;

    /* JADX INFO: compiled from: ReactPackageTurboModuleManagerDelegate.java */
    public static abstract class a {
        public abstract r a();

        public abstract a b(List<o> list);

        public abstract a c(ReactApplicationContext reactApplicationContext);
    }

    private TurboModule a(String str) {
        NativeModule nativeModule = null;
        for (t tVar : this.a) {
            try {
                ReactModuleInfo reactModuleInfo = this.f3115b.get(tVar).get(str);
                if (reactModuleInfo != null && reactModuleInfo.e() && (nativeModule == null || reactModuleInfo.a())) {
                    NativeModule nativeModuleC = tVar.c(str, this.c);
                    if (nativeModuleC != null) {
                        nativeModule = nativeModuleC;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (nativeModule instanceof TurboModule) {
            return (TurboModule) nativeModule;
        }
        return null;
    }

    @Override // com.facebook.react.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        ArrayList arrayList = new ArrayList();
        Iterator<t> it = this.a.iterator();
        while (it.hasNext()) {
            for (ReactModuleInfo reactModuleInfo : it.next().e().a().values()) {
                if (reactModuleInfo.e() && reactModuleInfo.g()) {
                    arrayList.add(reactModuleInfo.f());
                }
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.turbomodule.core.TurboModuleManagerDelegate
    @p1.b.i.a.a
    public CxxModuleWrapper getLegacyCxxModule(String str) {
        Object objA = a(str);
        if (objA != null && (objA instanceof CxxModuleWrapper)) {
            return (CxxModuleWrapper) objA;
        }
        return null;
    }

    @Override // com.facebook.react.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String str) {
        TurboModule turboModuleA = a(str);
        if (turboModuleA == null || (turboModuleA instanceof CxxModuleWrapper)) {
            return null;
        }
        return turboModuleA;
    }
}
