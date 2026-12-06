package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 extends n0 implements k1 {
    i1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.k1
    public final int F() throws RemoteException {
        Parcel parcelK = k(2, j());
        int i = parcelK.readInt();
        parcelK.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.k1
    public final void o(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.e(parcelJ, bundle);
        parcelJ.writeLong(j);
        m(1, parcelJ);
    }
}
