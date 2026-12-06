package p1.c.a.c.e.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends p1.c.a.c.b.d.a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void J(com.google.android.gms.common.internal.k kVar, int i, boolean z) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.d.c.d(parcelJ, kVar);
        parcelJ.writeInt(i);
        p1.c.a.c.b.d.c.b(parcelJ, z);
        k(9, parcelJ);
    }

    public final void x(int i) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeInt(i);
        k(7, parcelJ);
    }

    public final void x0(j jVar, f fVar) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.d.c.c(parcelJ, jVar);
        p1.c.a.c.b.d.c.d(parcelJ, fVar);
        k(12, parcelJ);
    }
}
