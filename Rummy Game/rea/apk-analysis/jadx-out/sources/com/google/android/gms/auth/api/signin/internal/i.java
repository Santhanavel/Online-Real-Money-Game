package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i extends e {
    final /* synthetic */ j a;

    i(j jVar) {
        this.a = jVar;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.e, com.google.android.gms.auth.api.signin.internal.s
    public final void V0(Status status) throws RemoteException {
        this.a.i(status);
    }
}
