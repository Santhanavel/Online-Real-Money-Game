package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class d2 {
    private final a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.c1<j3> f4292b;
    private final k1 c;
    private final com.google.android.play.core.internal.c1<Executor> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f4293e;
    private final com.google.android.play.core.common.b f;

    d2(a0 a0Var, com.google.android.play.core.internal.c1<j3> c1Var, k1 k1Var, com.google.android.play.core.internal.c1<Executor> c1Var2, w0 w0Var, com.google.android.play.core.common.b bVar) {
        this.a = a0Var;
        this.f4292b = c1Var;
        this.c = k1Var;
        this.d = c1Var2;
        this.f4293e = w0Var;
        this.f = bVar;
    }

    public final void a(final a2 a2Var) {
        Executor executorA;
        Runnable runnableA;
        File fileX = this.a.x(a2Var.f4331b, a2Var.c, a2Var.d);
        File fileD = this.a.D(a2Var.f4331b, a2Var.c, a2Var.d);
        if (!fileX.exists() || !fileD.exists()) {
            throw new s0(String.format("Cannot find pack files to move for pack %s.", a2Var.f4331b), a2Var.a);
        }
        File fileT = this.a.t(a2Var.f4331b, a2Var.c, a2Var.d);
        fileT.mkdirs();
        if (!fileX.renameTo(fileT)) {
            throw new s0("Cannot move merged pack files to final location.", a2Var.a);
        }
        new File(this.a.t(a2Var.f4331b, a2Var.c, a2Var.d), "merge.tmp").delete();
        File fileU = this.a.u(a2Var.f4331b, a2Var.c, a2Var.d);
        fileU.mkdirs();
        if (!fileD.renameTo(fileU)) {
            throw new s0("Cannot move metadata files to final location.", a2Var.a);
        }
        if (this.f.a()) {
            executorA = this.d.a();
            runnableA = new Runnable(this, a2Var) { // from class: com.google.android.play.core.assetpacks.b2
                private final d2 a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a2 f4286b;

                {
                    this.a = this;
                    this.f4286b = a2Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.f4286b);
                }
            };
        } else {
            executorA = this.d.a();
            a0 a0Var = this.a;
            a0Var.getClass();
            runnableA = c2.a(a0Var);
        }
        executorA.execute(runnableA);
        this.c.f(a2Var.f4331b, a2Var.c, a2Var.d);
        this.f4293e.a(a2Var.f4331b);
        this.f4292b.a().d(a2Var.a, a2Var.f4331b);
    }

    final /* synthetic */ void b(a2 a2Var) {
        this.a.E(a2Var.f4331b, a2Var.c, a2Var.d);
    }
}
