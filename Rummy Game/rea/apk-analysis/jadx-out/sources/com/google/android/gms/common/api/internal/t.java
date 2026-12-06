package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t<A extends com.google.android.gms.common.api.a.b, ResultT> {
    private final com.google.android.gms.common.d[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3527b;
    private final int c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<A extends com.google.android.gms.common.api.a.b, ResultT> {
        private p<A, com.google.android.gms.tasks.f<ResultT>> a;
        private com.google.android.gms.common.d[] c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3528b = true;
        private int d = 0;

        /* synthetic */ a(m2 m2Var) {
        }

        public t<A, ResultT> a() {
            com.google.android.gms.common.internal.r.b(this.a != null, "execute parameter required");
            return new l2(this, this.c, this.f3528b, this.d);
        }

        public a<A, ResultT> b(p<A, com.google.android.gms.tasks.f<ResultT>> pVar) {
            this.a = pVar;
            return this;
        }

        public a<A, ResultT> c(boolean z) {
            this.f3528b = z;
            return this;
        }

        public a<A, ResultT> d(com.google.android.gms.common.d... dVarArr) {
            this.c = dVarArr;
            return this;
        }

        public a<A, ResultT> e(int i) {
            this.d = i;
            return this;
        }
    }

    @Deprecated
    public t() {
        this.a = null;
        this.f3527b = false;
        this.c = 0;
    }

    protected t(com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        this.a = dVarArr;
        boolean z2 = false;
        if (dVarArr != null && z) {
            z2 = true;
        }
        this.f3527b = z2;
        this.c = i;
    }

    public static <A extends com.google.android.gms.common.api.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a2, com.google.android.gms.tasks.f<ResultT> fVar) throws RemoteException;

    public boolean c() {
        return this.f3527b;
    }

    public final int d() {
        return this.c;
    }

    public final com.google.android.gms.common.d[] e() {
        return this.a;
    }
}
