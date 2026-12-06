package p1.c.a.c.b.i;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r extends i {
    private com.google.android.gms.common.api.internal.e<com.google.android.gms.location.g> a;

    public r(com.google.android.gms.common.api.internal.e<com.google.android.gms.location.g> eVar) {
        com.google.android.gms.common.internal.r.b(eVar != null, "listener can't be null.");
        this.a = eVar;
    }

    @Override // p1.c.a.c.b.i.j
    public final void W(com.google.android.gms.location.g gVar) throws RemoteException {
        this.a.a(gVar);
        this.a = null;
    }
}
