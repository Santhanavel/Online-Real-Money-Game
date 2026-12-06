package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n7 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3950b;

    n7(w7 w7Var, AtomicReference atomicReference) {
        this.f3950b = w7Var;
        this.a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            try {
                this.a.set(Integer.valueOf(this.f3950b.a.z().o(this.f3950b.a.B().s(), r3.N)));
                this.a.notify();
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
