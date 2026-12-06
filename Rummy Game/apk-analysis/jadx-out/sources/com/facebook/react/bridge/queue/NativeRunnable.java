package com.facebook.react.bridge.queue;

import com.facebook.jni.HybridData;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public class NativeRunnable implements Runnable {
    private final HybridData mHybridData;

    @a
    private NativeRunnable(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // java.lang.Runnable
    public native void run();
}
