package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class l1 implements IInterface {
    private final IBinder a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4387b;

    protected l1(IBinder iBinder, String str) {
        this.a = iBinder;
        this.f4387b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    protected final Parcel j() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f4387b);
        return parcelObtain;
    }

    protected final void k(int i, Parcel parcel) throws RemoteException {
        try {
            this.a.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
