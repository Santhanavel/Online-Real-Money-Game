package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends t implements j {
    public i() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // p1.c.a.c.b.i.t
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        W((com.google.android.gms.location.g) a0.b(parcel, com.google.android.gms.location.g.CREATOR));
        return true;
    }
}
