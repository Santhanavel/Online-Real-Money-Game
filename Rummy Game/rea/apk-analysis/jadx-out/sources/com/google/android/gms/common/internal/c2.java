package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c2 extends p1.c.a.c.b.f.b implements d2 {
    public c2() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static d2 k(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof d2 ? (d2) iInterfaceQueryLocalInterface : new b2(iBinder);
    }

    @Override // p1.c.a.c.b.f.b
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            com.google.android.gms.dynamic.a aVarF = F();
            parcel2.writeNoException();
            p1.c.a.c.b.f.c.d(parcel2, aVarF);
        } else {
            if (i != 2) {
                return false;
            }
            int iE = E();
            parcel2.writeNoException();
            parcel2.writeInt(iE);
        }
        return true;
    }
}
