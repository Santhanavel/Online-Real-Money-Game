package p1.c.a.c.b.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // p1.c.a.c.b.a.f
    public final String E() throws RemoteException {
        Parcel parcelK = k(1, j());
        String string = parcelK.readString();
        parcelK.recycle();
        return string;
    }

    @Override // p1.c.a.c.b.a.f
    public final boolean F() throws RemoteException {
        Parcel parcelK = k(6, j());
        boolean zB = c.b(parcelK);
        parcelK.recycle();
        return zB;
    }

    @Override // p1.c.a.c.b.a.f
    public final boolean P(boolean z) throws RemoteException {
        Parcel parcelJ = j();
        c.a(parcelJ, true);
        Parcel parcelK = k(2, parcelJ);
        boolean zB = c.b(parcelK);
        parcelK.recycle();
        return zB;
    }
}
