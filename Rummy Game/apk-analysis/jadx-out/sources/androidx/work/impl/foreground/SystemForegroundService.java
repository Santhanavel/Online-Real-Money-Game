package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleService;
import androidx.work.m;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService implements androidx.work.impl.foreground.b.InterfaceC0090b {
    private static final String f = m.f("SystemFgService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f1784b;
    private boolean c;
    androidx.work.impl.foreground.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    NotificationManager f1785e;

    class a implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f1786b;
        final /* synthetic */ int c;

        a(int i, Notification notification, int i2) {
            this.a = i;
            this.f1786b = notification;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.a, this.f1786b, this.c);
            } else {
                SystemForegroundService.this.startForeground(this.a, this.f1786b);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f1787b;

        b(int i, Notification notification) {
            this.a = i;
            this.f1787b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f1785e.notify(this.a, this.f1787b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;

        c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f1785e.cancel(this.a);
        }
    }

    private void e() {
        this.f1784b = new Handler(Looper.getMainLooper());
        this.f1785e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.b bVar = new androidx.work.impl.foreground.b(getApplicationContext());
        this.d = bVar;
        bVar.m(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0090b
    public void b(int i, int i2, Notification notification) {
        this.f1784b.post(new a(i, notification, i2));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0090b
    public void c(int i, Notification notification) {
        this.f1784b.post(new b(i, notification));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0090b
    public void d(int i) {
        this.f1784b.post(new c(i));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.d.k();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.c) {
            m.c().d(f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.d.k();
            e();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.d.l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0090b
    public void stop() {
        this.c = true;
        m.c().a(f, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        stopSelf();
    }
}
