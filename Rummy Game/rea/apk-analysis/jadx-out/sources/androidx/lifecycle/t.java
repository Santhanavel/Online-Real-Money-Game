package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: ProcessLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements l {
    private static final t i = new t();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f1422e;
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1421b = 0;
    private boolean c = true;
    private boolean d = true;
    private final m f = new m(this);
    private Runnable g = new a();
    u.a h = new b();

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.f();
            t.this.g();
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class b implements u.a {
        b() {
        }

        @Override // androidx.lifecycle.u.a
        public void a() {
        }

        @Override // androidx.lifecycle.u.a
        public void b() {
            t.this.b();
        }

        @Override // androidx.lifecycle.u.a
        public void onStart() {
            t.this.c();
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class c extends e {

        /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
        class a extends e {
            a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                t.this.b();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                t.this.c();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (Build.VERSION.SDK_INT < 29) {
                u.f(activity).h(t.this.h);
            }
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            t.this.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            t.this.d();
        }
    }

    private t() {
    }

    public static l h() {
        return i;
    }

    static void i(Context context) {
        i.e(context);
    }

    void a() {
        int i2 = this.f1421b - 1;
        this.f1421b = i2;
        if (i2 == 0) {
            this.f1422e.postDelayed(this.g, 700L);
        }
    }

    void b() {
        int i2 = this.f1421b + 1;
        this.f1421b = i2;
        if (i2 == 1) {
            if (!this.c) {
                this.f1422e.removeCallbacks(this.g);
            } else {
                this.f.h(Lifecycle.Event.ON_RESUME);
                this.c = false;
            }
        }
    }

    void c() {
        int i2 = this.a + 1;
        this.a = i2;
        if (i2 == 1 && this.d) {
            this.f.h(Lifecycle.Event.ON_START);
            this.d = false;
        }
    }

    void d() {
        this.a--;
        g();
    }

    void e(Context context) {
        this.f1422e = new Handler();
        this.f.h(Lifecycle.Event.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c());
    }

    void f() {
        if (this.f1421b == 0) {
            this.c = true;
            this.f.h(Lifecycle.Event.ON_PAUSE);
        }
    }

    void g() {
        if (this.a == 0 && this.c) {
            this.f.h(Lifecycle.Event.ON_STOP);
            this.d = true;
        }
    }

    @Override // androidx.lifecycle.l
    public Lifecycle getLifecycle() {
        return this.f;
    }
}
