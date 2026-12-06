package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
interface b extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
    public static class a implements b {
        private final IBinder a;

        a(IBinder iBinder) {
            this.a = iBinder;
        }

        @Override // com.google.android.gms.cloudmessaging.b
        public void M(Message message) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
            parcelObtain.writeInt(1);
            message.writeToParcel(parcelObtain, 0);
            try {
                this.a.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }
    }

    void M(Message message) throws RemoteException;
}
