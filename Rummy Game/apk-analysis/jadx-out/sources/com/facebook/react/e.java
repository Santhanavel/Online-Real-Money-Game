package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: NativeModuleRegistryBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f3020b;
    private final Map<String, ModuleHolder> c = new HashMap();

    public e(ReactApplicationContext reactApplicationContext, k kVar) {
        this.a = reactApplicationContext;
        this.f3020b = kVar;
    }

    public NativeModuleRegistry a() {
        return new NativeModuleRegistry(this.a, this.c);
    }

    public void b(o oVar) {
        Iterable<ModuleHolder> iterableA = oVar instanceof c ? ((c) oVar).a(this.a) : oVar instanceof t ? ((t) oVar).d(this.a) : p.a(oVar, this.a, this.f3020b);
        for (ModuleHolder moduleHolder : iterableA) {
            String name = moduleHolder.getName();
            if (this.c.containsKey(name)) {
                ModuleHolder moduleHolder2 = this.c.get(name);
                if (!moduleHolder.getCanOverrideExistingModule()) {
                    throw new IllegalStateException("Native module " + name + " tried to override " + moduleHolder2.getClassName() + ". Check the getPackages() method in MainApplication.java, it might be that module is being created twice. If this was your intention, set canOverrideExistingModule=true. This error may also be present if the package is present only once in getPackages() but is also automatically added later during build time by autolinking. Try removing the existing entry and rebuild.");
                }
                this.c.remove(moduleHolder2);
            }
            this.c.put(name, moduleHolder);
        }
    }
}
