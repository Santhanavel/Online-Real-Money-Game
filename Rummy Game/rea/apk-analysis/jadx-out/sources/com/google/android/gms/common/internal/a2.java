package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends p1.c.a.c.b.f.a implements k {
    a2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.k
    public final Account D() throws RemoteException {
        Parcel parcelJ = j(2, k());
        Account account = (Account) p1.c.a.c.b.f.c.a(parcelJ, Account.CREATOR);
        parcelJ.recycle();
        return account;
    }
}
