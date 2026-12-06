package com.google.android.gms.common.internal.z;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p1.c.a.c.b.d.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void x(v vVar) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.d.c.c(parcelJ, vVar);
        m(1, parcelJ);
    }
}
