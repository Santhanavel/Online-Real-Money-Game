package p1.c.a.c.b.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void m(i iVar) throws RemoteException {
        Parcel parcelJ = j();
        f.b(parcelJ, iVar);
        k(1, parcelJ);
    }

    public final void x(String str, i iVar) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        f.b(parcelJ, iVar);
        k(2, parcelJ);
    }
}
