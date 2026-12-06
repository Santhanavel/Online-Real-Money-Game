package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends p1.c.a.c.b.f.a implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final com.google.android.gms.dynamic.a m(com.google.android.gms.dynamic.a aVar, String str, int i, com.google.android.gms.dynamic.a aVar2) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        parcelK.writeInt(i);
        p1.c.a.c.b.f.c.d(parcelK, aVar2);
        Parcel parcelJ = j(2, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }

    public final com.google.android.gms.dynamic.a x(com.google.android.gms.dynamic.a aVar, String str, int i, com.google.android.gms.dynamic.a aVar2) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        parcelK.writeInt(i);
        p1.c.a.c.b.f.c.d(parcelK, aVar2);
        Parcel parcelJ = j(3, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }
}
