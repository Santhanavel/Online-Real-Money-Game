package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends p1.c.a.c.b.c.b implements s {
    public r() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // p1.c.a.c.b.c.b
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) p1.c.a.c.b.c.e.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) p1.c.a.c.b.c.e.a(parcel, Status.CREATOR);
                p1.c.a.c.b.c.e.b(parcel);
                B0(googleSignInAccount, status);
                throw null;
            case 102:
                Status status2 = (Status) p1.c.a.c.b.c.e.a(parcel, Status.CREATOR);
                p1.c.a.c.b.c.e.b(parcel);
                V0(status2);
                break;
            case 103:
                Status status3 = (Status) p1.c.a.c.b.c.e.a(parcel, Status.CREATOR);
                p1.c.a.c.b.c.e.b(parcel);
                z0(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
