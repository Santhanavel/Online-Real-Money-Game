package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public abstract class JavaScriptExecutor {
    private final HybridData mHybridData;

    protected JavaScriptExecutor(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public void close() {
        this.mHybridData.resetNative();
    }

    public abstract String getName();
}
