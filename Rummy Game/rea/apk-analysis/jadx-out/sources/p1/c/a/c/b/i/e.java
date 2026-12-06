package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends t implements f {
    public e() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // p1.c.a.c.b.i.t
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            F1((b) a0.b(parcel, b.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            E();
        }
        return true;
    }
}
