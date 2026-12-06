package com.google.android.gms.internal.crash;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends a implements k {
    l(IBinder iBinder) {
        super(iBinder, "com.google.firebase.crash.internal.IFirebaseCrashApi");
    }

    @Override // com.google.android.gms.internal.crash.k
    public final boolean F() throws RemoteException {
        Parcel parcelK = k(9, j());
        boolean zD = b.d(parcelK);
        parcelK.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void J0(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelJ = j();
        b.b(parcelJ, aVar);
        m(5, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void O1(com.google.android.gms.dynamic.a aVar, i iVar) throws RemoteException {
        Parcel parcelJ = j();
        b.b(parcelJ, aVar);
        b.c(parcelJ, iVar);
        m(1, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void d(String str) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        m(6, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void i0(boolean z) throws RemoteException {
        Parcel parcelJ = j();
        b.a(parcelJ, z);
        m(8, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void l1(boolean z) throws RemoteException {
        Parcel parcelJ = j();
        b.a(parcelJ, z);
        m(10, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void m0(List<String> list) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeStringList(list);
        m(11, parcelJ);
    }

    @Override // com.google.android.gms.internal.crash.k
    public final void o1(String str, long j, Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeLong(j);
        b.c(parcelJ, bundle);
        m(7, parcelJ);
    }
}
