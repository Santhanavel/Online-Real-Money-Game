package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: GuardedFrameCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends com.facebook.react.modules.core.a.AbstractC0189a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReactContext f3139b;

    protected f(ReactContext reactContext) {
        this.f3139b = reactContext;
    }

    @Override // com.facebook.react.modules.core.a.AbstractC0189a
    public final void a(long j) {
        try {
            c(j);
        } catch (RuntimeException e2) {
            this.f3139b.handleException(e2);
        }
    }

    protected abstract void c(long j);
}
