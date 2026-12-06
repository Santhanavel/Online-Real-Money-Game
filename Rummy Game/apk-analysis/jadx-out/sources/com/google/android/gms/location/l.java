package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l extends p1.c.a.c.b.i.e {
    final /* synthetic */ com.google.android.gms.tasks.f a;

    l(a aVar, com.google.android.gms.tasks.f fVar) {
        this.a = fVar;
    }

    @Override // p1.c.a.c.b.i.f
    public final void E() {
    }

    @Override // p1.c.a.c.b.i.f
    public final void F1(p1.c.a.c.b.i.b bVar) throws RemoteException {
        Status status = bVar.getStatus();
        if (status == null) {
            this.a.d(new ApiException(new Status(8, "Got null status from location service")));
        } else if (status.H() == 0) {
            this.a.c(Boolean.TRUE);
        } else {
            this.a.d(com.google.android.gms.common.internal.b.a(status));
        }
    }
}
