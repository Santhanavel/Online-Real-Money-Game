package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends p1.c.a.c.b.c.b implements q {
    public p() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // p1.c.a.c.b.c.b
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            T();
        } else {
            if (i != 2) {
                return false;
            }
            w();
        }
        return true;
    }
}
