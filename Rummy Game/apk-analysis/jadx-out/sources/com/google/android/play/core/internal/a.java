package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends l1 implements c {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // com.google.android.play.core.internal.c
    public final void h1(String str, Bundle bundle, e eVar) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.c(parcelJ, eVar);
        k(2, parcelJ);
    }
}
