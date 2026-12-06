package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface a2 extends IInterface {

    public static abstract class a extends Binder implements a2 {

        /* JADX INFO: renamed from: a2$a$a, reason: collision with other inner class name */
        static class C0000a implements a2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static a2 f816b;
            private IBinder a;

            C0000a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // defpackage.a2
            public Bundle K(Bundle bundle, String str, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("k");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.a.transact(2, parcelObtain, parcelObtain2, 0) && a.j() != null) {
                        return a.j().K(bundle, str, strArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.a2
            public Bundle d0(Bundle bundle, String str, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("k");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && a.j() != null) {
                        return a.j().d0(bundle, str, strArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static a2 j() {
            return C0000a.f816b;
        }

        public static a2 k(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("k");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a2)) ? new C0000a(iBinder) : (a2) iInterfaceQueryLocalInterface;
        }
    }

    Bundle K(Bundle bundle, String str, String[] strArr) throws RemoteException;

    Bundle d0(Bundle bundle, String str, String[] strArr) throws RemoteException;
}
