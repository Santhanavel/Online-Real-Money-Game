package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<R extends com.google.android.gms.common.api.i, A extends com.google.android.gms.common.api.a.b> extends BasePendingResult<R> implements e<R> {
    private final com.google.android.gms.common.api.a.c<A> r;
    private final com.google.android.gms.common.api.a<?> s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected d(com.google.android.gms.common.api.a<?> aVar, com.google.android.gms.common.api.d dVar) {
        super(dVar);
        com.google.android.gms.common.internal.r.l(dVar, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.r.l(aVar, "Api must not be null");
        this.r = (com.google.android.gms.common.api.a.c<A>) aVar.b();
        this.s = aVar;
    }

    private void v(RemoteException remoteException) {
        w(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    public /* bridge */ /* synthetic */ void a(Object obj) {
        super.i((com.google.android.gms.common.api.i) obj);
    }

    protected abstract void q(A a) throws RemoteException;

    public final com.google.android.gms.common.api.a<?> r() {
        return this.s;
    }

    public final com.google.android.gms.common.api.a.c<A> s() {
        return this.r;
    }

    protected void t(R r) {
    }

    public final void u(A a) throws DeadObjectException {
        try {
            q(a);
        } catch (DeadObjectException e2) {
            v(e2);
            throw e2;
        } catch (RemoteException e3) {
            v(e3);
        }
    }

    public final void w(Status status) {
        com.google.android.gms.common.internal.r.b(!status.a0(), "Failed result must not be success");
        R rE = e(status);
        i(rE);
        t(rE);
    }
}
