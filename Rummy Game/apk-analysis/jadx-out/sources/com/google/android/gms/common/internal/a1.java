package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a1 extends p1.c.a.c.b.f.b implements m {
    public a1() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p1.c.a.c.b.f.b
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            E0(parcel.readInt(), parcel.readStrongBinder(), (Bundle) p1.c.a.c.b.f.c.a(parcel, Bundle.CREATOR));
        } else if (i == 2) {
            e0(parcel.readInt(), (Bundle) p1.c.a.c.b.f.c.a(parcel, Bundle.CREATOR));
        } else {
            if (i != 3) {
                return false;
            }
            O0(parcel.readInt(), parcel.readStrongBinder(), (o1) p1.c.a.c.b.f.c.a(parcel, o1.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
