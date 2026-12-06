package com.google.android.gms.common.api.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class d2 extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o.a f3480b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d2(o.a aVar, j.a aVar2) {
        super(aVar2);
        this.f3480b = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.v
    protected final void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.f<Boolean> fVar) throws RemoteException {
        this.f3480b.f3514b.a(bVar, fVar);
    }
}
