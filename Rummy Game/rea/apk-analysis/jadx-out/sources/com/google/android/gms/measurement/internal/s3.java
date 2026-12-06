package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s3 extends com.google.android.gms.internal.measurement.n0 implements u3 {
    s3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List A(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(null);
        parcelJ.writeString(str2);
        parcelJ.writeString(str3);
        com.google.android.gms.internal.measurement.p0.d(parcelJ, z);
        Parcel parcelK = k(15, parcelJ);
        ArrayList arrayListCreateTypedArrayList = parcelK.createTypedArrayList(xa.CREATOR);
        parcelK.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void A0(hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(4, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List C0(String str, String str2, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        Parcel parcelK = k(16, parcelJ);
        ArrayList arrayListCreateTypedArrayList = parcelK.createTypedArrayList(d.CREATOR);
        parcelK.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void I(d dVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List L(hb hbVar, boolean z) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        com.google.android.gms.internal.measurement.p0.d(parcelJ, z);
        Parcel parcelK = k(7, parcelJ);
        ArrayList arrayListCreateTypedArrayList = parcelK.createTypedArrayList(xa.CREATOR);
        parcelK.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void M0(long j, String str, String str2, String str3) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeLong(j);
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        parcelJ.writeString(str3);
        m(10, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final byte[] N(w wVar, String str) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, wVar);
        parcelJ.writeString(str);
        Parcel parcelK = k(9, parcelJ);
        byte[] bArrCreateByteArray = parcelK.createByteArray();
        parcelK.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void P0(w wVar, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final String R(hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        Parcel parcelK = k(11, parcelJ);
        String string = parcelK.readString();
        parcelK.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List Y(String str, String str2, String str3) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(null);
        parcelJ.writeString(str2);
        parcelJ.writeString(str3);
        Parcel parcelK = k(17, parcelJ);
        ArrayList arrayListCreateTypedArrayList = parcelK.createTypedArrayList(d.CREATOR);
        parcelK.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void e1(hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(20, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List i1(String str, String str2, boolean z, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        com.google.android.gms.internal.measurement.p0.d(parcelJ, z);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        Parcel parcelK = k(14, parcelJ);
        ArrayList arrayListCreateTypedArrayList = parcelK.createTypedArrayList(xa.CREATOR);
        parcelK.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void r(hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(6, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void r1(hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(18, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void t0(xa xaVar, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, xaVar);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(2, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void u0(w wVar, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, wVar);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(1, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void y(Bundle bundle, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, bundle);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(19, parcelJ);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void z1(d dVar, hb hbVar) throws RemoteException {
        Parcel parcelJ = j();
        com.google.android.gms.internal.measurement.p0.e(parcelJ, dVar);
        com.google.android.gms.internal.measurement.p0.e(parcelJ, hbVar);
        m(12, parcelJ);
    }
}
