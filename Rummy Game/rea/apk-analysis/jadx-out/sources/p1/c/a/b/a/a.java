package p1.c.a.b.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p1.c.a.a.b;
import p1.c.a.a.c;

/* JADX INFO: compiled from: IGetInstallReferrerService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: p1.c.a.b.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IGetInstallReferrerService.java */
    public static abstract class AbstractBinderC0419a extends b implements a {

        /* JADX INFO: renamed from: p1.c.a.b.a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IGetInstallReferrerService.java */
        public static class C0420a extends p1.c.a.a.a implements a {
            C0420a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // p1.c.a.b.a.a
            public final Bundle h0(Bundle bundle) throws RemoteException {
                Parcel parcelJ = j();
                c.b(parcelJ, bundle);
                Parcel parcelK = k(parcelJ);
                Bundle bundle2 = (Bundle) c.a(parcelK, Bundle.CREATOR);
                parcelK.recycle();
                return bundle2;
            }
        }

        public static a j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0420a(iBinder);
        }
    }

    Bundle h0(Bundle bundle) throws RemoteException;
}
