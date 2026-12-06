package com.google.firebase.dynamiclinks.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: IDynamicLinksService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface i extends IInterface {

    /* JADX INFO: compiled from: IDynamicLinksService.java */
    public static abstract class a extends Binder implements i {

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.internal.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDynamicLinksService.java */
        private static class C0272a implements i {
            private IBinder a;

            C0272a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.google.firebase.dynamiclinks.internal.i
            public void Z0(h hVar, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    parcelObtain.writeStrongBinder(hVar != null ? hVar.asBinder() : null);
                    parcelObtain.writeString(str);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.google.firebase.dynamiclinks.internal.i
            public void v(h hVar, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    parcelObtain.writeStrongBinder(hVar != null ? hVar.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static i j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) ? new C0272a(iBinder) : (i) iInterfaceQueryLocalInterface;
        }
    }

    void Z0(h hVar, String str) throws RemoteException;

    void v(h hVar, Bundle bundle) throws RemoteException;
}
