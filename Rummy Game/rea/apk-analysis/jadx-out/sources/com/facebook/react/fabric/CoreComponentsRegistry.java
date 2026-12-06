package com.facebook.react.fabric;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes2.dex */
@p1.b.i.a.a
public class CoreComponentsRegistry {

    @p1.b.i.a.a
    private final HybridData mHybridData;

    static {
        SoLoader.j("fabricjni");
    }

    @p1.b.i.a.a
    private CoreComponentsRegistry(ComponentFactory componentFactory) {
        this.mHybridData = initHybrid(componentFactory);
    }

    @p1.b.i.a.a
    private native HybridData initHybrid(ComponentFactory componentFactory);

    @p1.b.i.a.a
    public static CoreComponentsRegistry register(ComponentFactory componentFactory) {
        return new CoreComponentsRegistry(componentFactory);
    }
}
