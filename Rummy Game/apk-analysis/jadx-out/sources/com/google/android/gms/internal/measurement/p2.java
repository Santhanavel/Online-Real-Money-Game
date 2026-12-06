package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class p2 implements Runnable {
    final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f3746b;
    final boolean c;
    final /* synthetic */ a3 d;

    p2(a3 a3Var, boolean z) {
        this.d = a3Var;
        this.a = a3Var.f3654b.a();
        this.f3746b = a3Var.f3654b.c();
        this.c = z;
    }

    abstract void a() throws RemoteException;

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e2) {
            this.d.o(e2, false, this.c);
            b();
        }
    }
}
