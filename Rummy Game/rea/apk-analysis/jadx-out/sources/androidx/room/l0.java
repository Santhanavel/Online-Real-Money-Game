package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
/* JADX INFO: loaded from: classes.dex */
class l0 {
    final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1595b;
    int c;
    final k0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final k0.c f1596e;
    i0 f;
    final Executor g;
    final h0 h = new a();
    final AtomicBoolean i = new AtomicBoolean(false);
    final ServiceConnection j = new b();
    final Runnable k = new c();
    final Runnable l = new d();

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
    class a extends h0.a {

        /* JADX INFO: renamed from: androidx.room.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
        class RunnableC0074a implements Runnable {
            final /* synthetic */ String[] a;

            RunnableC0074a(String[] strArr) {
                this.a = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                l0.this.d.f(this.a);
            }
        }

        a() {
        }

        @Override // androidx.room.h0
        public void O(String[] strArr) {
            l0.this.g.execute(new RunnableC0074a(strArr));
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            l0.this.f = i0.a.j(iBinder);
            l0 l0Var = l0.this;
            l0Var.g.execute(l0Var.k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            l0 l0Var = l0.this;
            l0Var.g.execute(l0Var.l);
            l0.this.f = null;
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i0 i0Var = l0.this.f;
                if (i0Var != null) {
                    l0.this.c = i0Var.c0(l0.this.h, l0.this.f1595b);
                    l0.this.d.a(l0.this.f1596e);
                }
            } catch (RemoteException e2) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e2);
            }
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0 l0Var = l0.this;
            l0Var.d.i(l0Var.f1596e);
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.java */
    class e extends k0.c {
        e(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.k0.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.k0.c
        public void b(Set<String> set) {
            if (l0.this.i.get()) {
                return;
            }
            try {
                i0 i0Var = l0.this.f;
                if (i0Var != null) {
                    i0Var.D1(l0.this.c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e2) {
                Log.w("ROOM", "Cannot broadcast invalidation", e2);
            }
        }
    }

    l0(Context context, String str, k0 k0Var, Executor executor) {
        this.a = context.getApplicationContext();
        this.f1595b = str;
        this.d = k0Var;
        this.g = executor;
        this.f1596e = new e((String[]) k0Var.a.keySet().toArray(new String[0]));
        this.a.bindService(new Intent(this.a, (Class<?>) MultiInstanceInvalidationService.class), this.j, 1);
    }
}
