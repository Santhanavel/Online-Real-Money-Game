package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class u2<A extends d<? extends com.google.android.gms.common.api.i, com.google.android.gms.common.api.a.b>> extends y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final A f3532b;

    public u2(int i, A a) {
        super(i);
        com.google.android.gms.common.internal.r.l(a, "Null methods are not runnable.");
        this.f3532b = a;
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void a(Status status) {
        try {
            this.f3532b.w(status);
        } catch (IllegalStateException e2) {
            Log.w("ApiCallRunner", "Exception reporting failure", e2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        try {
            this.f3532b.w(new Status(10, sb.toString()));
        } catch (IllegalStateException e2) {
            Log.w("ApiCallRunner", "Exception reporting failure", e2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void c(j1<?> j1Var) throws DeadObjectException {
        try {
            this.f3532b.u(j1Var.v());
        } catch (RuntimeException e2) {
            b(e2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void d(z zVar, boolean z) {
        zVar.c(this.f3532b, z);
    }
}
