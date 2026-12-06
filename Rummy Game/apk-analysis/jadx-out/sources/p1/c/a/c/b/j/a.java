package p1.c.a.c.b.j;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {
    private final IBinder a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6969b;

    protected a(IBinder iBinder, String str) {
        this.a = iBinder;
        this.f6969b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    protected final Parcel j() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6969b);
        return parcelObtain;
    }

    protected final void k(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.a.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
