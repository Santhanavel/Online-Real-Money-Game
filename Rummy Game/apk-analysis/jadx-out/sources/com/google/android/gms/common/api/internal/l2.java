package com.google.android.gms.common.api.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class l2 extends t {
    final /* synthetic */ t.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l2(t.a aVar, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        super(dVarArr, z, i);
        this.d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.t
    protected final void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.f fVar) throws RemoteException {
        this.d.a.a(bVar, fVar);
    }
}
