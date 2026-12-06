package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 extends n0 implements h1 {
    f1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void g(Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        m(1, parcelJ);
    }
}
