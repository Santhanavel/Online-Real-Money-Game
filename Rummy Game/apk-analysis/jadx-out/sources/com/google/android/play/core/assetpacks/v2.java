package com.google.android.play.core.assetpacks;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class v2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.play.core.internal.g f4368e = new com.google.android.play.core.internal.g("AssetPackManager");
    private final a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.c1<j3> f4369b;
    private final u c;
    private final com.google.android.play.core.internal.c1<Executor> d;

    v2(a0 a0Var, com.google.android.play.core.internal.c1<j3> c1Var, u uVar, com.google.android.play.core.splitinstall.j jVar, k1 k1Var, w0 w0Var, k0 k0Var, com.google.android.play.core.internal.c1<Executor> c1Var2, com.google.android.play.core.common.b bVar) {
        new Handler(Looper.getMainLooper());
        this.a = a0Var;
        this.f4369b = c1Var;
        this.c = uVar;
        this.d = c1Var2;
    }

    private final void d() {
        this.d.a().execute(new Runnable(this) { // from class: com.google.android.play.core.assetpacks.s2
            private final v2 a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }

    final void a(boolean z) {
        boolean zE = this.c.e();
        this.c.c(z);
        if (!z || zE) {
            return;
        }
        d();
    }

    final /* synthetic */ void b() {
        com.google.android.play.core.tasks.d<List<String>> dVarF = this.f4369b.a().f(this.a.q());
        Executor executorA = this.d.a();
        a0 a0Var = this.a;
        a0Var.getClass();
        dVarF.c(executorA, t2.a(a0Var));
        dVarF.b(this.d.a(), u2.a);
    }
}
