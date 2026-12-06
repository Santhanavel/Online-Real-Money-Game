package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e9 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3880b;
    final /* synthetic */ String c;
    final /* synthetic */ hb d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f3881e;
    final /* synthetic */ m9 f;

    e9(m9 m9Var, AtomicReference atomicReference, String str, String str2, String str3, hb hbVar, boolean z) {
        this.f = m9Var;
        this.a = atomicReference;
        this.f3880b = str2;
        this.c = str3;
        this.d = hbVar;
        this.f3881e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    m9 m9Var = this.f;
                    u3 u3Var = m9Var.d;
                    if (u3Var == null) {
                        m9Var.a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f3880b, this.c);
                        this.a.set(Collections.emptyList());
                        this.a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        com.google.android.gms.common.internal.r.k(this.d);
                        this.a.set(u3Var.i1(this.f3880b, this.c, this.f3881e, this.d));
                    } else {
                        this.a.set(u3Var.A(null, this.f3880b, this.c, this.f3881e));
                    }
                    this.f.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f.a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.f3880b, e2);
                    this.a.set(Collections.emptyList());
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
