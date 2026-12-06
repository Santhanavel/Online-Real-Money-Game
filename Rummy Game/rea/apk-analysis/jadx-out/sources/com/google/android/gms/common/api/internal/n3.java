package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n3 implements q1 {
    final /* synthetic */ w a;

    /* synthetic */ n3(w wVar, m3 m3Var) {
        this.a = wVar;
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void a(Bundle bundle) {
        this.a.m.lock();
        try {
            w.x(this.a, bundle);
            this.a.j = com.google.android.gms.common.b.f3550e;
            w.y(this.a);
        } finally {
            this.a.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void b(int i, boolean z) {
        Lock lock;
        this.a.m.lock();
        try {
            w wVar = this.a;
            if (wVar.l || wVar.k == null || !wVar.k.a0()) {
                this.a.l = false;
                w.w(this.a, i, z);
                lock = this.a.m;
            } else {
                this.a.l = true;
                this.a.f3536e.j(i);
                lock = this.a.m;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.a.m.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void c(com.google.android.gms.common.b bVar) {
        this.a.m.lock();
        try {
            this.a.j = bVar;
            w.y(this.a);
        } finally {
            this.a.m.unlock();
        }
    }
}
