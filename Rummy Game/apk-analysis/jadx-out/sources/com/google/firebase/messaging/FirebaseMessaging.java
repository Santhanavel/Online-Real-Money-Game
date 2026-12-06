package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.Task;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import io.sentry.protocol.App;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {
    private static final long m = TimeUnit.HOURS.toSeconds(8);
    private static a1 n;

    @SuppressLint({"FirebaseUnknownNullness"})
    static com.google.android.datatransport.f o;
    static ScheduledExecutorService p;
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.iid.w.a f4745b;
    private final Context c;
    private final n0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0 f4746e;
    private final a f;
    private final Executor g;
    private final Executor h;
    private final Task<e1> i;
    private final q0 j;
    private boolean k;
    private final Application.ActivityLifecycleCallbacks l;

    /* JADX INFO: Access modifiers changed from: private */
    class a {
        private final com.google.firebase.l.d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4747b;
        private com.google.firebase.l.b<com.google.firebase.g> c;
        private Boolean d;

        a(com.google.firebase.l.d dVar) {
            this.a = dVar;
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Context contextJ = FirebaseMessaging.this.a.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences(BuildConfig.APPLICATION_ID, 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void a() {
            if (this.f4747b) {
                return;
            }
            Boolean boolD = d();
            this.d = boolD;
            if (boolD == null) {
                com.google.firebase.l.b<com.google.firebase.g> bVar = new com.google.firebase.l.b() { // from class: com.google.firebase.messaging.i
                    @Override // com.google.firebase.l.b
                    public final void a(com.google.firebase.l.a aVar) {
                        this.a.c(aVar);
                    }
                };
                this.c = bVar;
                this.a.a(com.google.firebase.g.class, bVar);
            }
            this.f4747b = true;
        }

        synchronized boolean b() {
            a();
            return this.d != null ? this.d.booleanValue() : FirebaseMessaging.this.a.u();
        }

        public /* synthetic */ void c(com.google.firebase.l.a aVar) {
            if (b()) {
                FirebaseMessaging.this.E();
            }
        }

        synchronized void e(boolean z) {
            a();
            if (this.c != null) {
                this.a.d(com.google.firebase.g.class, this.c);
                this.c = null;
            }
            SharedPreferences.Editor editorEdit = FirebaseMessaging.this.a.j().getSharedPreferences(BuildConfig.APPLICATION_ID, 0).edit();
            editorEdit.putBoolean("auto_init", z);
            editorEdit.apply();
            if (z) {
                FirebaseMessaging.this.E();
            }
            this.d = Boolean.valueOf(z);
        }
    }

    FirebaseMessaging(com.google.firebase.h hVar, com.google.firebase.iid.w.a aVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2, com.google.android.datatransport.f fVar, com.google.firebase.l.d dVar) {
        this(hVar, aVar, bVar, bVar2, hVar2, fVar, dVar, new q0(hVar.j()));
    }

    private synchronized void D() {
        if (!this.k) {
            G(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        com.google.firebase.iid.w.a aVar = this.f4745b;
        if (aVar != null) {
            aVar.a();
        } else if (H(k())) {
            D();
        }
    }

    public static synchronized FirebaseMessaging g() {
        return getInstance(com.google.firebase.h.l());
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.h hVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) hVar.h(FirebaseMessaging.class);
        com.google.android.gms.common.internal.r.l(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    private static synchronized a1 h(Context context) {
        if (n == null) {
            n = new a1(context);
        }
        return n;
    }

    private String i() {
        return "[DEFAULT]".equals(this.a.n()) ? "" : this.a.p();
    }

    public static com.google.android.datatransport.f l() {
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void u(String str) {
        if ("[DEFAULT]".equals(this.a.n())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.a.n());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new k0(this.c).g(intent);
        }
    }

    public void A(v0 v0Var) {
        if (TextUtils.isEmpty(v0Var.m0())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(App.TYPE, PendingIntent.getBroadcast(this.c, 0, intent2, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0));
        intent.setPackage("com.google.android.gms");
        v0Var.J0(intent);
        this.c.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void B(boolean z) {
        this.f.e(z);
    }

    synchronized void C(boolean z) {
        this.k = z;
    }

    public Task<Void> F(final String str) {
        return this.i.s(new com.google.android.gms.tasks.e() { // from class: com.google.firebase.messaging.o
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return ((e1) obj).q(str);
            }
        });
    }

    synchronized void G(long j) {
        e(new b1(this, Math.min(Math.max(30L, 2 * j), m)), j);
        this.k = true;
    }

    boolean H(a1.a aVar) {
        return aVar == null || aVar.b(this.j.a());
    }

    public Task<Void> I(final String str) {
        return this.i.s(new com.google.android.gms.tasks.e() { // from class: com.google.firebase.messaging.n
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return ((e1) obj).t(str);
            }
        });
    }

    String c() throws IOException {
        com.google.firebase.iid.w.a aVar = this.f4745b;
        if (aVar != null) {
            try {
                return (String) com.google.android.gms.tasks.h.a(aVar.c());
            } catch (InterruptedException | ExecutionException e2) {
                throw new IOException(e2);
            }
        }
        final a1.a aVarK = k();
        if (!H(aVarK)) {
            return aVarK.a;
        }
        final String strC = q0.c(this.a);
        try {
            return (String) com.google.android.gms.tasks.h.a(this.f4746e.a(strC, new x0.a() { // from class: com.google.firebase.messaging.h
                @Override // com.google.firebase.messaging.x0.a
                public final Task start() {
                    return this.a.p(strC, aVarK);
                }
            }));
        } catch (InterruptedException | ExecutionException e3) {
            throw new IOException(e3);
        }
    }

    public Task<Void> d() {
        if (this.f4745b != null) {
            final com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
            this.g.execute(new Runnable() { // from class: com.google.firebase.messaging.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r(fVar);
                }
            });
            return fVar.a();
        }
        if (k() == null) {
            return com.google.android.gms.tasks.h.f(null);
        }
        final com.google.android.gms.tasks.f fVar2 = new com.google.android.gms.tasks.f();
        l0.e().execute(new Runnable() { // from class: com.google.firebase.messaging.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s(fVar2);
            }
        });
        return fVar2.a();
    }

    void e(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            if (p == null) {
                p = new ScheduledThreadPoolExecutor(1, new com.google.android.gms.common.util.r.b("TAG"));
            }
            p.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    Context f() {
        return this.c;
    }

    public Task<String> j() {
        com.google.firebase.iid.w.a aVar = this.f4745b;
        if (aVar != null) {
            return aVar.c();
        }
        final com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        this.g.execute(new Runnable() { // from class: com.google.firebase.messaging.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(fVar);
            }
        });
        return fVar.a();
    }

    a1.a k() {
        return h(this.c).e(i(), q0.c(this.a));
    }

    public boolean n() {
        return this.f.b();
    }

    boolean o() {
        return this.j.g();
    }

    public /* synthetic */ Task p(final String str, final a1.a aVar) {
        return this.d.e().t(this.h, new com.google.android.gms.tasks.e() { // from class: com.google.firebase.messaging.j
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return this.a.q(str, aVar, (String) obj);
            }
        });
    }

    public /* synthetic */ Task q(String str, a1.a aVar, String str2) throws Exception {
        h(this.c).g(i(), str, str2, this.j.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            u(str2);
        }
        return com.google.android.gms.tasks.h.f(str2);
    }

    public /* synthetic */ void r(com.google.android.gms.tasks.f fVar) {
        try {
            this.f4745b.b(q0.c(this.a), "FCM");
            fVar.c(null);
        } catch (Exception e2) {
            fVar.b(e2);
        }
    }

    public /* synthetic */ void s(com.google.android.gms.tasks.f fVar) {
        try {
            com.google.android.gms.tasks.h.a(this.d.b());
            h(this.c).d(i(), q0.c(this.a));
            fVar.c(null);
        } catch (Exception e2) {
            fVar.b(e2);
        }
    }

    public /* synthetic */ void t(com.google.android.gms.tasks.f fVar) {
        try {
            fVar.c(c());
        } catch (Exception e2) {
            fVar.b(e2);
        }
    }

    public /* synthetic */ void v() {
        if (n()) {
            E();
        }
    }

    public /* synthetic */ void w(e1 e1Var) {
        if (n()) {
            e1Var.p();
        }
    }

    public /* synthetic */ void x() {
        t0.b(this.c);
    }

    FirebaseMessaging(com.google.firebase.h hVar, com.google.firebase.iid.w.a aVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2, com.google.android.datatransport.f fVar, com.google.firebase.l.d dVar, q0 q0Var) {
        this(hVar, aVar, hVar2, fVar, dVar, q0Var, new n0(hVar, q0Var, bVar, bVar2, hVar2), l0.f(), l0.c(), l0.b());
    }

    FirebaseMessaging(com.google.firebase.h hVar, com.google.firebase.iid.w.a aVar, com.google.firebase.installations.h hVar2, com.google.android.datatransport.f fVar, com.google.firebase.l.d dVar, q0 q0Var, n0 n0Var, Executor executor, Executor executor2, Executor executor3) {
        this.k = false;
        o = fVar;
        this.a = hVar;
        this.f4745b = aVar;
        this.f = new a(dVar);
        this.c = hVar.j();
        this.l = new m0();
        this.j = q0Var;
        this.d = n0Var;
        this.f4746e = new x0(executor);
        this.g = executor2;
        this.h = executor3;
        Context contextJ = hVar.j();
        if (contextJ instanceof Application) {
            ((Application) contextJ).registerActivityLifecycleCallbacks(this.l);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextJ + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.d(new com.google.firebase.iid.w.a.InterfaceC0274a() { // from class: com.google.firebase.messaging.r
                @Override // com.google.firebase.iid.w.a.InterfaceC0274a
                public final void a(String str) {
                    this.a.u(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
        Task<e1> taskE = e1.e(this, q0Var, n0Var, this.c, l0.g());
        this.i = taskE;
        taskE.i(executor2, new com.google.android.gms.tasks.d() { // from class: com.google.firebase.messaging.s
            @Override // com.google.android.gms.tasks.d
            public final void onSuccess(Object obj) {
                this.a.w((e1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x();
            }
        });
    }
}
