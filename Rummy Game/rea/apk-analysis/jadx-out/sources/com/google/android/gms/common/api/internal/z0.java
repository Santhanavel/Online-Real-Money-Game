package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class z0 {
    private final y0 a;

    protected z0(y0 y0Var) {
        this.a = y0Var;
    }

    protected abstract void a();

    public final void b(b1 b1Var) {
        Lock lock;
        b1Var.a.lock();
        try {
            if (b1Var.k != this.a) {
                lock = b1Var.a;
            } else {
                a();
                lock = b1Var.a;
            }
            lock.unlock();
        } catch (Throwable th) {
            b1Var.a.unlock();
            throw th;
        }
    }
}
