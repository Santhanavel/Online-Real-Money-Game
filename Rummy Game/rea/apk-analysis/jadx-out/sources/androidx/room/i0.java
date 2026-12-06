package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
/* JADX INFO: loaded from: classes.dex */
public interface i0 extends IInterface {

    /* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
    public static abstract class a extends Binder implements i0 {

        /* JADX INFO: renamed from: androidx.room.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
        private static class C0073a implements i0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static i0 f1586b;
            private IBinder a;

            C0073a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // androidx.room.i0
            public void D1(int i, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStringArray(strArr);
                    if (this.a.transact(3, parcelObtain, null, 1) || a.k() == null) {
                        return;
                    }
                    a.k().D1(i, strArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.i0
            public void M1(h0 h0Var, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeStrongBinder(h0Var != null ? h0Var.asBinder() : null);
                    parcelObtain.writeInt(i);
                    if (this.a.transact(2, parcelObtain, parcelObtain2, 0) || a.k() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.k().M1(h0Var, i);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // androidx.room.i0
            public int c0(h0 h0Var, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeStrongBinder(h0Var != null ? h0Var.asBinder() : null);
                    parcelObtain.writeString(str);
                    if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && a.k() != null) {
                        return a.k().c0(h0Var, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
        }

        public static i0 j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i0)) ? new C0073a(iBinder) : (i0) iInterfaceQueryLocalInterface;
        }

        public static i0 k() {
            return C0073a.f1586b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                int iC0 = c0(h0.a.j(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iC0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                M1(h0.a.j(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                D1(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
    }

    void D1(int i, String[] strArr) throws RemoteException;

    void M1(h0 h0Var, int i) throws RemoteException;

    int c0(h0 h0Var, String str) throws RemoteException;
}
