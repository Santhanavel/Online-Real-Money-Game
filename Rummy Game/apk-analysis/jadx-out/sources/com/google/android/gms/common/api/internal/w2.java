package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class w2<ResultT> extends r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<com.google.android.gms.common.api.a.b, ResultT> f3538b;
    private final com.google.android.gms.tasks.f<ResultT> c;
    private final r d;

    public w2(int i, t<com.google.android.gms.common.api.a.b, ResultT> tVar, com.google.android.gms.tasks.f<ResultT> fVar, r rVar) {
        super(i);
        this.c = fVar;
        this.f3538b = tVar;
        this.d = rVar;
        if (i == 2 && tVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void c(j1<?> j1Var) throws DeadObjectException {
        try {
            this.f3538b.b(j1Var.v(), this.c);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e3) {
            a(y2.e(e3));
        } catch (RuntimeException e4) {
            this.c.d(e4);
        }
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void d(z zVar, boolean z) {
        zVar.d(this.c, z);
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final boolean f(j1<?> j1Var) {
        return this.f3538b.c();
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final com.google.android.gms.common.d[] g(j1<?> j1Var) {
        return this.f3538b.e();
    }
}
