package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends p1.c.a.c.b.f.a implements IInterface {
    l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int J(com.google.android.gms.dynamic.a aVar, String str, boolean z) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        p1.c.a.c.b.f.c.b(parcelK, z);
        Parcel parcelJ = j(5, parcelK);
        int i = parcelJ.readInt();
        parcelJ.recycle();
        return i;
    }

    public final com.google.android.gms.dynamic.a Y0(com.google.android.gms.dynamic.a aVar, String str, int i, com.google.android.gms.dynamic.a aVar2) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        parcelK.writeInt(i);
        p1.c.a.c.b.f.c.d(parcelK, aVar2);
        Parcel parcelJ = j(8, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }

    public final com.google.android.gms.dynamic.a c1(com.google.android.gms.dynamic.a aVar, String str, int i) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        parcelK.writeInt(i);
        Parcel parcelJ = j(4, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }

    public final com.google.android.gms.dynamic.a f1(com.google.android.gms.dynamic.a aVar, String str, boolean z, long j) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        p1.c.a.c.b.f.c.b(parcelK, z);
        parcelK.writeLong(j);
        Parcel parcelJ = j(7, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }

    public final int m() throws RemoteException {
        Parcel parcelJ = j(6, k());
        int i = parcelJ.readInt();
        parcelJ.recycle();
        return i;
    }

    public final int x(com.google.android.gms.dynamic.a aVar, String str, boolean z) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        p1.c.a.c.b.f.c.b(parcelK, z);
        Parcel parcelJ = j(3, parcelK);
        int i = parcelJ.readInt();
        parcelJ.recycle();
        return i;
    }

    public final com.google.android.gms.dynamic.a x0(com.google.android.gms.dynamic.a aVar, String str, int i) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        parcelK.writeString(str);
        parcelK.writeInt(i);
        Parcel parcelJ = j(2, parcelK);
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }
}
