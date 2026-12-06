package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends l1 implements w1 {
    v1(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
    }

    @Override // com.google.android.play.core.internal.w1
    public final void T0(Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelJ = j();
        n1.b(parcelJ, bundle);
        n1.b(parcelJ, bundle2);
        k(2, parcelJ);
    }

    @Override // com.google.android.play.core.internal.w1
    public final void X0(Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        n1.b(parcelJ, bundle);
        k(4, parcelJ);
    }

    @Override // com.google.android.play.core.internal.w1
    public final void n1(Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        n1.b(parcelJ, bundle);
        k(3, parcelJ);
    }
}
