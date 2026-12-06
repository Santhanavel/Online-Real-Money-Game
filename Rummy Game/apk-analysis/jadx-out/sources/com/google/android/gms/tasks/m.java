package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class m implements l {
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4065b;
    private final g0<Void> c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4066e;
    private int f;
    private Exception g;
    private boolean h;

    public m(int i, g0<Void> g0Var) {
        this.f4065b = i;
        this.c = g0Var;
    }

    private final void a() {
        if (this.d + this.f4066e + this.f == this.f4065b) {
            if (this.g == null) {
                if (this.h) {
                    this.c.w();
                    return;
                } else {
                    this.c.v(null);
                    return;
                }
            }
            g0<Void> g0Var = this.c;
            int i = this.f4066e;
            int i2 = this.f4065b;
            StringBuilder sb = new StringBuilder(54);
            sb.append(i);
            sb.append(" out of ");
            sb.append(i2);
            sb.append(" underlying tasks failed");
            g0Var.u(new ExecutionException(sb.toString(), this.g));
        }
    }

    @Override // com.google.android.gms.tasks.b
    public final void b() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.c
    public final void onFailure(Exception exc) {
        synchronized (this.a) {
            this.f4066e++;
            this.g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.d
    public final void onSuccess(Object obj) {
        synchronized (this.a) {
            this.d++;
            a();
        }
    }
}
