package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class r0 implements Runnable {
    final /* synthetic */ s0 a;

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        this.a.f3522b.lock();
        try {
            try {
                if (Thread.interrupted()) {
                    lock = this.a.f3522b;
                } else {
                    a();
                    lock = this.a.f3522b;
                }
            } catch (RuntimeException e2) {
                this.a.a.r(e2);
                lock = this.a.f3522b;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.a.f3522b.unlock();
            throw th;
        }
    }
}
