package p1.c.a.c.b.i;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends a implements h {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // p1.c.a.c.b.i.h
    public final void C(w wVar) throws RemoteException {
        Parcel parcelJ = j();
        a0.c(parcelJ, wVar);
        m(59, parcelJ);
    }

    @Override // p1.c.a.c.b.i.h
    public final void Q1(boolean z) throws RemoteException {
        Parcel parcelJ = j();
        a0.a(parcelJ, z);
        m(12, parcelJ);
    }

    @Override // p1.c.a.c.b.i.h
    public final Location c() throws RemoteException {
        Parcel parcelK = k(7, j());
        Location location = (Location) a0.b(parcelK, Location.CREATOR);
        parcelK.recycle();
        return location;
    }

    @Override // p1.c.a.c.b.i.h
    public final Location k0(String str) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        Parcel parcelK = k(80, parcelJ);
        Location location = (Location) a0.b(parcelK, Location.CREATOR);
        parcelK.recycle();
        return location;
    }

    @Override // p1.c.a.c.b.i.h
    public final void n(com.google.android.gms.location.e eVar, j jVar, String str) throws RemoteException {
        Parcel parcelJ = j();
        a0.c(parcelJ, eVar);
        a0.d(parcelJ, jVar);
        parcelJ.writeString(null);
        m(63, parcelJ);
    }

    @Override // p1.c.a.c.b.i.h
    public final void y0(f0 f0Var) throws RemoteException {
        Parcel parcelJ = j();
        a0.c(parcelJ, f0Var);
        m(75, parcelJ);
    }
}
