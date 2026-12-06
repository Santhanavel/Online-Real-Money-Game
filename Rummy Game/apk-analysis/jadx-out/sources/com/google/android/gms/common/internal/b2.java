package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends p1.c.a.c.b.f.a implements d2 {
    b2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.d2
    public final int E() throws RemoteException {
        Parcel parcelJ = j(2, k());
        int i = parcelJ.readInt();
        parcelJ.recycle();
        return i;
    }

    @Override // com.google.android.gms.common.internal.d2
    public final com.google.android.gms.dynamic.a F() throws RemoteException {
        Parcel parcelJ = j(1, k());
        com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcelJ.readStrongBinder());
        parcelJ.recycle();
        return aVarK;
    }
}
