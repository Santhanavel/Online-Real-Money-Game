package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class q2<T> extends r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.tasks.f<T> f3517b;

    public q2(int i, com.google.android.gms.tasks.f<T> fVar) {
        super(i);
        this.f3517b = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void a(Status status) {
        this.f3517b.d(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void b(Exception exc) {
        this.f3517b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void c(j1<?> j1Var) throws DeadObjectException {
        try {
            h(j1Var);
        } catch (DeadObjectException e2) {
            a(y2.e(e2));
            throw e2;
        } catch (RemoteException e3) {
            a(y2.e(e3));
        } catch (RuntimeException e4) {
            this.f3517b.d(e4);
        }
    }

    protected abstract void h(j1<?> j1Var) throws RemoteException;
}
