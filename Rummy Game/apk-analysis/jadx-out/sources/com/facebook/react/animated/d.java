package com.facebook.react.animated;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: AnimationDriver.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {
    boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s f2992b;
    Callback c;
    int d;

    d() {
    }

    public void a(ReadableMap readableMap) {
        throw new JSApplicationCausedNativeException("Animation config for " + getClass().getSimpleName() + " cannot be reset");
    }

    public abstract void b(long j);
}
