package com.facebook.react.fabric;

import com.facebook.jni.HybridData;

/* JADX INFO: loaded from: classes2.dex */
@p1.b.i.a.a
public class ComponentFactory {

    @p1.b.i.a.a
    private final HybridData mHybridData = initHybrid();

    static {
        b.a();
    }

    @p1.b.i.a.a
    public ComponentFactory() {
    }

    @p1.b.i.a.a
    private static native HybridData initHybrid();
}
