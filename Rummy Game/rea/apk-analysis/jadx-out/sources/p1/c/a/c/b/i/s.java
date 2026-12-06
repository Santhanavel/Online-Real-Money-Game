package p1.c.a.c.b.i;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.location.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends c0 {
    private final q I;

    public s(Context context, Looper looper, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar, String str, com.google.android.gms.common.internal.e eVar) {
        super(context, looper, bVar, cVar, str, eVar);
        this.I = new q(context, this.H);
    }

    @Override // com.google.android.gms.common.internal.c
    public final boolean W() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final void b() {
        synchronized (this.I) {
            if (isConnected()) {
                try {
                    this.I.f();
                    this.I.g();
                } catch (Exception e2) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e2);
                }
                super.b();
            } else {
                super.b();
            }
            throw th;
        }
    }

    public final void r0(u uVar, com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> jVar, f fVar) throws RemoteException {
        synchronized (this.I) {
            this.I.c(uVar, jVar, fVar);
        }
    }

    public final void s0(com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.b> aVar, f fVar) throws RemoteException {
        this.I.d(aVar, fVar);
    }

    public final void t0(com.google.android.gms.location.e eVar, com.google.android.gms.common.api.internal.e<com.google.android.gms.location.g> eVar2, String str) throws RemoteException {
        v();
        com.google.android.gms.common.internal.r.b(eVar != null, "locationSettingsRequest can't be null nor empty.");
        com.google.android.gms.common.internal.r.b(eVar2 != null, "listener can't be null.");
        ((h) H()).n(eVar, new r(eVar2), null);
    }

    public final Location u0(String str) throws RemoteException {
        return com.google.android.gms.common.util.b.c(n(), o0.c) ? this.I.a(str) : this.I.b();
    }
}
