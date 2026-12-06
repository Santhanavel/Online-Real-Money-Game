package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends p1.c.a.c.b.i.t implements v {
    public u() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static v k(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof v ? (v) iInterfaceQueryLocalInterface : new t(iBinder);
    }

    @Override // p1.c.a.c.b.i.t
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            H((LocationResult) p1.c.a.c.b.i.a0.b(parcel, LocationResult.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            f0((LocationAvailability) p1.c.a.c.b.i.a0.b(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
