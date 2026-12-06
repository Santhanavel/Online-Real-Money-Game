package p1.c.a.c.b.j;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends b implements f {
    public g() {
        super("com.google.android.gms.safetynet.internal.ISafetyNetCallbacks");
    }

    @Override // p1.c.a.c.b.j.b
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            B((Status) c.a(parcel, Status.CREATOR), (p1.c.a.c.c.f) c.a(parcel, p1.c.a.c.c.f.CREATOR));
        } else {
            if (i == 2) {
                a(parcel.readString());
                throw null;
            }
            if (i == 3) {
                j0((Status) c.a(parcel, Status.CREATOR), (p1.c.a.c.c.b) c.a(parcel, p1.c.a.c.c.b.CREATOR));
                throw null;
            }
            if (i == 4) {
                E1((Status) c.a(parcel, Status.CREATOR), c.c(parcel));
                throw null;
            }
            if (i == 6) {
                H0((Status) c.a(parcel, Status.CREATOR), (p1.c.a.c.c.k) c.a(parcel, p1.c.a.c.c.k.CREATOR));
                throw null;
            }
            if (i == 8) {
                p1((Status) c.a(parcel, Status.CREATOR), (p1.c.a.c.c.i) c.a(parcel, p1.c.a.c.c.i.CREATOR));
                throw null;
            }
            if (i == 15) {
                t1((Status) c.a(parcel, Status.CREATOR), (p1.c.a.c.c.m) c.a(parcel, p1.c.a.c.c.m.CREATOR));
                throw null;
            }
            if (i == 10) {
                s1((Status) c.a(parcel, Status.CREATOR), c.c(parcel));
                throw null;
            }
            if (i != 11) {
                return false;
            }
            g1((Status) c.a(parcel, Status.CREATOR));
        }
        return true;
    }
}
