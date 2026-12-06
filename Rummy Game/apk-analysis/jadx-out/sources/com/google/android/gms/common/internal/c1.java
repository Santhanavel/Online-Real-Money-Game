package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.z;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 extends p1.c.a.c.b.f.a implements e1 {
    c1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.e1
    public final boolean b() throws RemoteException {
        Parcel parcelJ = j(7, k());
        boolean zE = p1.c.a.c.b.f.c.e(parcelJ);
        parcelJ.recycle();
        return zE;
    }

    @Override // com.google.android.gms.common.internal.e1
    public final boolean q0(com.google.android.gms.common.e0 e0Var, com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.c(parcelK, e0Var);
        p1.c.a.c.b.f.c.d(parcelK, aVar);
        Parcel parcelJ = j(5, parcelK);
        boolean zE = p1.c.a.c.b.f.c.e(parcelJ);
        parcelJ.recycle();
        return zE;
    }

    @Override // com.google.android.gms.common.internal.e1
    public final com.google.android.gms.common.c0 w0(z zVar) throws RemoteException {
        Parcel parcelK = k();
        p1.c.a.c.b.f.c.c(parcelK, zVar);
        Parcel parcelJ = j(6, parcelK);
        com.google.android.gms.common.c0 c0Var = (com.google.android.gms.common.c0) p1.c.a.c.b.f.c.a(parcelJ, com.google.android.gms.common.c0.CREATOR);
        parcelJ.recycle();
        return c0Var;
    }
}
