package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 implements com.google.android.gms.common.internal.c.InterfaceC0224c {
    private final WeakReference<s0> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<?> f3492b;
    private final boolean c;

    public h0(s0 s0Var, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        this.a = new WeakReference<>(s0Var);
        this.f3492b = aVar;
        this.c = z;
    }

    @Override // com.google.android.gms.common.internal.c.InterfaceC0224c
    public final void a(com.google.android.gms.common.b bVar) {
        Lock lock;
        s0 s0Var = this.a.get();
        if (s0Var == null) {
            return;
        }
        com.google.android.gms.common.internal.r.o(Looper.myLooper() == s0Var.a.n.l(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        s0Var.f3522b.lock();
        try {
            if (s0Var.o(0)) {
                if (!bVar.a0()) {
                    s0Var.m(bVar, this.f3492b, this.c);
                }
                if (s0Var.p()) {
                    s0Var.n();
                }
                lock = s0Var.f3522b;
            } else {
                lock = s0Var.f3522b;
            }
            lock.unlock();
        } catch (Throwable th) {
            s0Var.f3522b.unlock();
            throw th;
        }
    }
}
