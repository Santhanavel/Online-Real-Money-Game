package com.google.firebase.crash;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.crash.k;
import com.google.android.gms.internal.crash.n;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@UsedByReflection("FirebaseApp")
@Deprecated
public class FirebaseCrash {
    private static volatile FirebaseCrash i;
    private final AtomicReference<zzd> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4465b;
    private final ExecutorService c;
    private final com.google.firebase.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f4466e;
    private final CountDownLatch f;
    private n g;
    private String h;

    public interface a {
        k g();
    }

    class c implements Thread.UncaughtExceptionHandler {
        private final Thread.UncaughtExceptionHandler a;

        public c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            Log.e("UncaughtException", "", th);
            if (!FirebaseCrash.this.j()) {
                try {
                    FirebaseCrash.this.n();
                    Future<?> futureB = FirebaseCrash.this.b(th);
                    if (futureB != null) {
                        futureB.get(10000L, TimeUnit.MILLISECONDS);
                    }
                } catch (Exception e2) {
                    Log.e("UncaughtException", "Ouch! My own exception handler threw an exception.", e2);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    private enum zzd {
        UNSPECIFIED,
        ENABLED,
        DISABLED
    }

    @Keep
    public FirebaseCrash(com.google.firebase.h hVar) {
        this.a = new AtomicReference<>(zzd.UNSPECIFIED);
        this.f4466e = new b(null);
        this.f = new CountDownLatch(1);
        throw new IllegalStateException("This method shouldn't be invoked");
    }

    public static FirebaseCrash a() {
        if (i == null) {
            i = getInstance(com.google.firebase.h.l());
        }
        return i;
    }

    private final synchronized void g(final boolean z, final boolean z2) {
        if (j()) {
            return;
        }
        if (z2 || this.a.get() == zzd.UNSPECIFIED) {
            com.google.android.gms.internal.crash.g gVar = new com.google.android.gms.internal.crash.g(this.f4465b, this.f4466e, z);
            gVar.b().h(new com.google.android.gms.tasks.d(this, z2, z) { // from class: com.google.firebase.crash.c
                private final FirebaseCrash a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final boolean f4469b;
                private final boolean c;

                {
                    this.a = this;
                    this.f4469b = z2;
                    this.c = z;
                }

                @Override // com.google.android.gms.tasks.d
                public final void onSuccess(Object obj) {
                    this.a.h(this.f4469b, this.c, (Void) obj);
                }
            });
            this.c.execute(gVar);
        }
    }

    @UsedByReflection("FirebaseApp")
    @Keep
    public static FirebaseCrash getInstance(com.google.firebase.h hVar) {
        return (FirebaseCrash) hVar.h(FirebaseCrash.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        try {
            this.f.await(20000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            Log.e("FirebaseCrash", "Failed waiting for crash api to load.", e2);
        }
    }

    private final boolean k() {
        if (j()) {
            return false;
        }
        i();
        zzd zzdVar = this.a.get();
        if (this.f4466e.g() != null) {
            if (zzdVar != zzd.UNSPECIFIED) {
                if (zzdVar == zzd.ENABLED) {
                    return true;
                }
            } else if (com.google.firebase.h.l().u()) {
                return true;
            }
        }
        return false;
    }

    private final zzd l() {
        SharedPreferences sharedPreferences = this.f4465b.getSharedPreferences("FirebaseCrashSharedPrefs", 0);
        try {
            if (sharedPreferences.contains("firebase_crash_collection_enabled")) {
                return sharedPreferences.getBoolean("firebase_crash_collection_enabled", false) ? zzd.ENABLED : zzd.DISABLED;
            }
        } catch (ClassCastException e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            Log.d("FirebaseCrash", strValueOf.length() != 0 ? "Unable to access enable value: ".concat(strValueOf) : new String("Unable to access enable value: "));
        }
        Boolean boolM = m();
        if (boolM == null) {
            return zzd.UNSPECIFIED;
        }
        return boolM.booleanValue() ? zzd.ENABLED : zzd.DISABLED;
    }

    private final Boolean m() {
        try {
            Bundle bundle = this.f4465b.getPackageManager().getApplicationInfo(this.f4465b.getPackageName(), 128).metaData;
            if (bundle.containsKey("firebase_crash_collection_enabled")) {
                return Boolean.valueOf(bundle.getBoolean("firebase_crash_collection_enabled", false));
            }
            return null;
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            Log.e("FirebaseCrash", strValueOf.length() != 0 ? "No crash enable meta data found: ".concat(strValueOf) : new String("No crash enable meta data found: "));
            return null;
        }
    }

    final Future<?> b(Throwable th) {
        if (th == null || j()) {
            return null;
        }
        return this.c.submit(new com.google.android.gms.internal.crash.e(this.f4465b, this.f4466e, th, this.g));
    }

    final void c(k kVar) {
        n nVar;
        if (kVar == null) {
            this.c.shutdownNow();
        } else {
            com.google.firebase.analytics.a.a aVar = (com.google.firebase.analytics.a.a) this.d.h(com.google.firebase.analytics.a.a.class);
            if (aVar == null) {
                Log.w("FirebaseCrashAnalytics", "Unable to log event, missing Google Analytics for Firebase library");
                nVar = null;
            } else {
                nVar = new n(aVar);
            }
            this.g = nVar;
            this.f4466e.b(kVar);
            if (this.g != null && !j()) {
                this.g.a(this.f4465b, this.c, this.f4466e);
                Log.d("FirebaseCrash", "Firebase Analytics Listener for Firebase Crash is initialized");
            }
        }
        this.f.countDown();
        if (com.google.firebase.h.l().u()) {
            return;
        }
        g(false, false);
    }

    final /* synthetic */ void e(com.google.firebase.l.a aVar) {
        g(((com.google.firebase.g) aVar.a()).a, false);
    }

    final void f(boolean z) {
        if (j()) {
            return;
        }
        this.c.submit(new com.google.android.gms.internal.crash.f(this.f4465b, this.f4466e, z));
    }

    final /* synthetic */ void h(boolean z, boolean z2, Void r4) {
        if (z) {
            this.a.set(z2 ? zzd.ENABLED : zzd.DISABLED);
            this.f4465b.getSharedPreferences("FirebaseCrashSharedPrefs", 0).edit().putBoolean("firebase_crash_collection_enabled", z2).apply();
        }
    }

    public final boolean j() {
        return this.c.isShutdown();
    }

    final void n() {
        if (this.h == null && !j() && k()) {
            String strI = FirebaseInstanceId.k().i();
            this.h = strI;
            this.c.execute(new com.google.android.gms.internal.crash.h(this.f4465b, this.f4466e, strI));
        }
    }

    private static final class b implements a {
        private final Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f4467b;

        private b() {
            this.a = new Object();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(k kVar) {
            synchronized (this.a) {
                this.f4467b = kVar;
            }
        }

        @Override // com.google.firebase.crash.FirebaseCrash.a
        public final k g() {
            k kVar;
            synchronized (this.a) {
                kVar = this.f4467b;
            }
            return kVar;
        }

        /* synthetic */ b(d dVar) {
            this();
        }
    }

    public FirebaseCrash(com.google.firebase.h hVar, com.google.firebase.l.d dVar) {
        this(hVar, dVar, null);
        f fVar = new f(hVar);
        Thread.setDefaultUncaughtExceptionHandler(new c(Thread.getDefaultUncaughtExceptionHandler()));
        e eVar = new e(this);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        executorServiceNewFixedThreadPool.submit(new h(fVar, executorServiceNewFixedThreadPool.submit(new g(fVar)), 10000L, eVar));
        executorServiceNewFixedThreadPool.shutdown();
        this.c.execute(new d(this));
    }

    private FirebaseCrash(com.google.firebase.h hVar, com.google.firebase.l.d dVar, ExecutorService executorService) {
        this.a = new AtomicReference<>(zzd.UNSPECIFIED);
        this.f4466e = new b(null);
        this.f = new CountDownLatch(1);
        this.d = hVar;
        this.f4465b = hVar.j();
        this.a.set(l());
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = threadPoolExecutor;
        dVar.b(com.google.firebase.g.class, com.google.firebase.crash.a.a, new com.google.firebase.l.b(this) { // from class: com.google.firebase.crash.b
            private final FirebaseCrash a;

            {
                this.a = this;
            }

            @Override // com.google.firebase.l.b
            public final void a(com.google.firebase.l.a aVar) {
                this.a.e(aVar);
            }
        });
    }
}
