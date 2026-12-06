package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends n0 implements s0 {
    q0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final Bundle g(Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        Parcel parcelK = k(1, parcelJ);
        Bundle bundle2 = (Bundle) p0.a(parcelK, Bundle.CREATOR);
        parcelK.recycle();
        return bundle2;
    }
}
