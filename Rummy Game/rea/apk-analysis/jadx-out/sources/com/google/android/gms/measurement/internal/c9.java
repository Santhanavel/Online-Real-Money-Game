package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c9 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3863b;
    final /* synthetic */ String c;
    final /* synthetic */ hb d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m9 f3864e;

    c9(m9 m9Var, AtomicReference atomicReference, String str, String str2, String str3, hb hbVar) {
        this.f3864e = m9Var;
        this.a = atomicReference;
        this.f3863b = str2;
        this.c = str3;
        this.d = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    m9 m9Var = this.f3864e;
                    u3 u3Var = m9Var.d;
                    if (u3Var == null) {
                        m9Var.a.b().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f3863b, this.c);
                        this.a.set(Collections.emptyList());
                        this.a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        com.google.android.gms.common.internal.r.k(this.d);
                        this.a.set(u3Var.C0(this.f3863b, this.c, this.d));
                    } else {
                        this.a.set(u3Var.Y(null, this.f3863b, this.c));
                    }
                    this.f3864e.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f3864e.a.b().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.f3863b, e2);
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
