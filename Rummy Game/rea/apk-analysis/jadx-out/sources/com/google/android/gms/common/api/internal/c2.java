package com.google.android.gms.common.api.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class c2 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o.a f3477e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c2(o.a aVar, j jVar, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        super(jVar, dVarArr, z, i);
        this.f3477e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.n
    protected final void d(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.f<Void> fVar) throws RemoteException {
        this.f3477e.a.a(bVar, fVar);
    }
}
