package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k extends e {
    final /* synthetic */ l a;

    k(l lVar) {
        this.a = lVar;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.e, com.google.android.gms.auth.api.signin.internal.s
    public final void z0(Status status) throws RemoteException {
        this.a.i(status);
    }
}
