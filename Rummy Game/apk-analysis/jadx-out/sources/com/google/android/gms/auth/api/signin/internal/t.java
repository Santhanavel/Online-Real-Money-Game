package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends p1.c.a.c.b.c.a implements IInterface {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void m(s sVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.c.e.d(parcelJ, sVar);
        p1.c.a.c.b.c.e.c(parcelJ, googleSignInOptions);
        k(103, parcelJ);
    }

    public final void x(s sVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.c.e.d(parcelJ, sVar);
        p1.c.a.c.b.c.e.c(parcelJ, googleSignInOptions);
        k(102, parcelJ);
    }
}
