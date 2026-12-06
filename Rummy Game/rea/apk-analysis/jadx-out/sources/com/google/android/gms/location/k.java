package com.google.android.gms.location;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.internal.j f3830b;
    final /* synthetic */ a c;

    k(a aVar, com.google.android.gms.common.api.internal.j jVar) {
        this.c = aVar;
        this.f3830b = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final /* bridge */ /* synthetic */ void a(p1.c.a.c.b.i.s sVar, com.google.android.gms.tasks.f<Boolean> fVar) throws RemoteException {
        p1.c.a.c.b.i.s sVar2 = sVar;
        com.google.android.gms.tasks.f<Boolean> fVar2 = fVar;
        if (b()) {
            l lVar = new l(this.c, fVar2);
            try {
                com.google.android.gms.common.api.internal.j.a<b> aVarB = this.f3830b.b();
                if (aVarB != null) {
                    sVar2.s0(aVarB, lVar);
                }
            } catch (RuntimeException e2) {
                fVar2.d(e2);
            }
        }
    }
}
