package com.appsflyer.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class z {
    public final ExecutorService AFInAppEventParameterName;
    public final bd AFInAppEventType;

    static final class a implements IInterface {
        private final IBinder AFInAppEventParameterName;

        a(IBinder iBinder) {
            this.AFInAppEventParameterName = iBinder;
        }

        public final String AFInAppEventType() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.AFInAppEventParameterName.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        final boolean AFKeystoreWrapper() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.AFInAppEventParameterName.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.AFInAppEventParameterName;
        }
    }

    static final class b {
        final String AFInAppEventParameterName;
        private final boolean AFKeystoreWrapper;

        b(String str, boolean z) {
            this.AFInAppEventParameterName = str;
            this.AFKeystoreWrapper = z;
        }

        final boolean AFInAppEventParameterName() {
            return this.AFKeystoreWrapper;
        }
    }

    z() {
    }

    static b AFInAppEventParameterName(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        d dVar = new d((byte) 0);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, dVar, 1)) {
                if (context != null) {
                    context.unbindService(dVar);
                }
                throw new IOException("Google Play connection failed");
            }
            if (dVar.AFInAppEventParameterName) {
                throw new IllegalStateException("Cannot call get on this connection more than once");
            }
            dVar.AFInAppEventParameterName = true;
            IBinder iBinderPoll = dVar.AFInAppEventType.poll(10L, TimeUnit.SECONDS);
            if (iBinderPoll == null) {
                throw new TimeoutException("Timed out waiting for the service connection");
            }
            a aVar = new a(iBinderPoll);
            b bVar = new b(aVar.AFInAppEventType(), aVar.AFKeystoreWrapper());
            if (context != null) {
                context.unbindService(dVar);
            }
            return bVar;
        } catch (Throwable th) {
            if (context != null) {
                context.unbindService(dVar);
            }
            throw th;
        }
    }

    public z(bd bdVar, ExecutorService executorService) {
        this.AFInAppEventType = bdVar;
        this.AFInAppEventParameterName = executorService;
    }

    static final class d implements ServiceConnection {
        boolean AFInAppEventParameterName;
        final LinkedBlockingQueue<IBinder> AFInAppEventType;

        private d() {
            this.AFInAppEventType = new LinkedBlockingQueue<>(1);
            this.AFInAppEventParameterName = false;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.AFInAppEventType.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        /* synthetic */ d(byte b2) {
            this();
        }
    }
}
