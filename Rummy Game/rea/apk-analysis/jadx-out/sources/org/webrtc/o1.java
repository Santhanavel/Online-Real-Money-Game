package org.webrtc;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RefCountDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class o1 {
    private final AtomicInteger a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f6875b;

    public o1(Runnable runnable) {
        this.f6875b = runnable;
    }

    public void a() {
        Runnable runnable;
        int iDecrementAndGet = this.a.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("release() called on an object with refcount < 1");
        }
        if (iDecrementAndGet != 0 || (runnable = this.f6875b) == null) {
            return;
        }
        runnable.run();
    }

    public void b() {
        if (this.a.incrementAndGet() < 2) {
            throw new IllegalStateException("retain() called on an object with refcount < 1");
        }
    }
}
