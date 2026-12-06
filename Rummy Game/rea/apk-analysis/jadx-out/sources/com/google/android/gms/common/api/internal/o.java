package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class o<A extends com.google.android.gms.common.api.a.b, L> {
    public final n<A, L> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v<A, L> f3513b;
    public final Runnable c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<A extends com.google.android.gms.common.api.a.b, L> {
        private p<A, com.google.android.gms.tasks.f<Void>> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p<A, com.google.android.gms.tasks.f<Boolean>> f3514b;
        private j<L> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.gms.common.d[] f3515e;
        private int g;
        private Runnable c = new Runnable() { // from class: com.google.android.gms.common.api.internal.b2
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        private boolean f = true;

        /* synthetic */ a(e2 e2Var) {
        }

        public o<A, L> a() {
            com.google.android.gms.common.internal.r.b(this.a != null, "Must set register function");
            com.google.android.gms.common.internal.r.b(this.f3514b != null, "Must set unregister function");
            com.google.android.gms.common.internal.r.b(this.d != null, "Must set holder");
            j.a<L> aVarB = this.d.b();
            com.google.android.gms.common.internal.r.l(aVarB, "Key must not be null");
            return new o<>(new c2(this, this.d, this.f3515e, this.f, this.g), new d2(this, aVarB), this.c, null);
        }

        public a<A, L> b(p<A, com.google.android.gms.tasks.f<Void>> pVar) {
            this.a = pVar;
            return this;
        }

        public a<A, L> c(int i) {
            this.g = i;
            return this;
        }

        public a<A, L> d(p<A, com.google.android.gms.tasks.f<Boolean>> pVar) {
            this.f3514b = pVar;
            return this;
        }

        public a<A, L> e(j<L> jVar) {
            this.d = jVar;
            return this;
        }
    }

    /* synthetic */ o(n nVar, v vVar, Runnable runnable, f2 f2Var) {
        this.a = nVar;
        this.f3513b = vVar;
        this.c = runnable;
    }

    public static <A extends com.google.android.gms.common.api.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
