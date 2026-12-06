package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class r2<R extends com.google.android.gms.common.api.i> extends com.google.android.gms.common.api.m<R> implements com.google.android.gms.common.api.j<R> {
    private com.google.android.gms.common.api.l<? super R, ? extends com.google.android.gms.common.api.i> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r2<? extends com.google.android.gms.common.api.i> f3519b;
    private volatile com.google.android.gms.common.api.k<? super R> c;
    private final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Status f3520e;
    private final WeakReference<com.google.android.gms.common.api.d> f;
    private final p2 g;

    private final void g(Status status) {
        synchronized (this.d) {
            this.f3520e = status;
            h(status);
        }
    }

    private final void h(Status status) {
        synchronized (this.d) {
            com.google.android.gms.common.api.l<? super R, ? extends com.google.android.gms.common.api.i> lVar = this.a;
            if (lVar != null) {
                lVar.a(status);
                com.google.android.gms.common.internal.r.l(status, "onFailure must not return null");
                r2<? extends com.google.android.gms.common.api.i> r2Var = this.f3519b;
                com.google.android.gms.common.internal.r.k(r2Var);
                r2Var.g(status);
            } else if (i()) {
                com.google.android.gms.common.api.k<? super R> kVar = this.c;
                com.google.android.gms.common.internal.r.k(kVar);
                kVar.b(status);
            }
        }
    }

    private final boolean i() {
        return (this.c == null || this.f.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(com.google.android.gms.common.api.i iVar) {
        if (iVar instanceof com.google.android.gms.common.api.g) {
            try {
                ((com.google.android.gms.common.api.g) iVar).release();
            } catch (RuntimeException e2) {
                String strValueOf = String.valueOf(iVar);
                String.valueOf(strValueOf).length();
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(strValueOf)), e2);
            }
        }
    }

    @Override // com.google.android.gms.common.api.j
    public final void a(R r) {
        synchronized (this.d) {
            if (!r.getStatus().a0()) {
                g(r.getStatus());
                j(r);
            } else if (this.a != null) {
                g2.a().submit(new o2(this, r));
            } else if (i()) {
                com.google.android.gms.common.api.k<? super R> kVar = this.c;
                com.google.android.gms.common.internal.r.k(kVar);
                kVar.c(r);
            }
        }
    }

    final void f() {
        this.c = null;
    }
}
