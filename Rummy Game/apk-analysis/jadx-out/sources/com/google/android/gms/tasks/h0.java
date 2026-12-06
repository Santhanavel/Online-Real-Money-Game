package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 implements Runnable {
    final /* synthetic */ g0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f4064b;

    h0(g0 g0Var, Callable callable) {
        this.a = g0Var;
        this.f4064b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.v(this.f4064b.call());
        } catch (Exception e2) {
            this.a.u(e2);
        } catch (Throwable th) {
            this.a.u(new RuntimeException(th));
        }
    }
}
