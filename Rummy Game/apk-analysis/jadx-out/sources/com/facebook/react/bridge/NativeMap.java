package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public abstract class NativeMap {

    @a
    private HybridData mHybridData;

    static {
        ReactBridge.staticInit();
    }

    public NativeMap(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native String toString();
}
