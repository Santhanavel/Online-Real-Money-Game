package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import in.juspay.hypersdk.core.Labels;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q implements ServiceConnection {
    r c;
    final /* synthetic */ v f;
    int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f3444b = new Messenger(new p1.c.a.c.b.e.f(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.j
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            q qVar = this.a;
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Received response to request: ");
                sb.append(i);
                Log.d("MessengerIpcClient", sb.toString());
            }
            synchronized (qVar) {
                t<?> tVar = qVar.f3445e.get(i);
                if (tVar == null) {
                    StringBuilder sb2 = new StringBuilder(50);
                    sb2.append("Received response for unknown request: ");
                    sb2.append(i);
                    Log.w("MessengerIpcClient", sb2.toString());
                    return true;
                }
                qVar.f3445e.remove(i);
                qVar.f();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    tVar.c(new zzq(4, "Not supported by GmsCore", null));
                    return true;
                }
                tVar.a(data);
                return true;
            }
        }
    }));
    final Queue<t<?>> d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final SparseArray<t<?>> f3445e = new SparseArray<>();

    /* synthetic */ q(v vVar, p pVar) {
        this.f = vVar;
    }

    final synchronized void a(int i, String str) {
        b(i, str, null);
    }

    final synchronized void b(int i, String str, Throwable th) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
        }
        int i2 = this.a;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return;
            }
            this.a = 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = 4;
        com.google.android.gms.common.k.a.b().c(this.f.a, this);
        zzq zzqVar = new zzq(i, str, th);
        Iterator<t<?>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(zzqVar);
        }
        this.d.clear();
        for (int i3 = 0; i3 < this.f3445e.size(); i3++) {
            this.f3445e.valueAt(i3).c(zzqVar);
        }
        this.f3445e.clear();
    }

    final void c() {
        this.f.f3449b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.l
            @Override // java.lang.Runnable
            public final void run() {
                final t<?> tVarPoll;
                final q qVar = this.a;
                while (true) {
                    synchronized (qVar) {
                        if (qVar.a != 2) {
                            return;
                        }
                        if (qVar.d.isEmpty()) {
                            qVar.f();
                            return;
                        } else {
                            tVarPoll = qVar.d.poll();
                            qVar.f3445e.put(tVarPoll.a, tVarPoll);
                            qVar.f.f3449b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qVar.e(tVarPoll.a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(tVarPoll);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = qVar.f.a;
                    Messenger messenger = qVar.f3444b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = tVarPoll.c;
                    messageObtain.arg1 = tVarPoll.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", tVarPoll.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle(Labels.Device.DATA, tVarPoll.d);
                    messageObtain.setData(bundle);
                    try {
                        qVar.c.a(messageObtain);
                    } catch (RemoteException e2) {
                        qVar.a(2, e2.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i) {
        t<?> tVar = this.f3445e.get(i);
        if (tVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.f3445e.remove(i);
            tVar.c(new zzq(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        if (this.a == 2 && this.d.isEmpty() && this.f3445e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = 3;
            com.google.android.gms.common.k.a.b().c(this.f.a, this);
        }
    }

    final synchronized boolean g(t<?> tVar) {
        try {
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    this.d.add(tVar);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                this.d.add(tVar);
                c();
                return true;
            }
            this.d.add(tVar);
            com.google.android.gms.common.internal.r.n(this.a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            try {
                if (com.google.android.gms.common.k.a.b().a(this.f.a, intent, this, 1)) {
                    this.f.f3449b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.d();
                        }
                    }, 30L, TimeUnit.SECONDS);
                } else {
                    a(0, "Unable to bind to service");
                }
            } catch (SecurityException e2) {
                b(0, "Unable to bind to service", e2);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.f3449b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.n
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = this.a;
                IBinder iBinder2 = iBinder;
                synchronized (qVar) {
                    try {
                        if (iBinder2 == null) {
                            qVar.a(0, "Null service connection");
                            return;
                        }
                        try {
                            qVar.c = new r(iBinder2);
                            qVar.a = 2;
                            qVar.c();
                        } catch (RemoteException e2) {
                            qVar.a(0, e2.getMessage());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f.f3449b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(2, "Service disconnected");
            }
        });
    }
}
