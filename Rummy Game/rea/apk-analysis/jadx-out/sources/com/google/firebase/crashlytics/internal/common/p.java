package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: classes2.dex */
public class p {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f4534b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f4535e;
    private q f;
    private boolean g;
    private o h;
    private final y i;
    private final com.google.firebase.crashlytics.h.l.f j;
    public final com.google.firebase.crashlytics.h.i.b k;
    private final com.google.firebase.crashlytics.h.h.a l;
    private final ExecutorService m;
    private final n n;
    private final com.google.firebase.crashlytics.h.c o;
    private final long d = System.currentTimeMillis();
    private final d0 c = new d0();

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class a implements Callable<Task<Void>> {
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.h a;

        a(com.google.firebase.crashlytics.internal.settings.h hVar) {
            this.a = hVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> call() throws Exception {
            return p.this.i(this.a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class b implements Runnable {
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.h a;

        b(com.google.firebase.crashlytics.internal.settings.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.i(this.a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            try {
                boolean zD = p.this.f4535e.d();
                if (!zD) {
                    com.google.firebase.crashlytics.h.f.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e2) {
                com.google.firebase.crashlytics.h.f.f().e("Problem encountered deleting Crashlytics initialization marker.", e2);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class d implements Callable<Boolean> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(p.this.h.t());
        }
    }

    public p(com.google.firebase.h hVar, y yVar, com.google.firebase.crashlytics.h.c cVar, v vVar, com.google.firebase.crashlytics.h.i.b bVar, com.google.firebase.crashlytics.h.h.a aVar, com.google.firebase.crashlytics.h.l.f fVar, ExecutorService executorService) {
        this.f4534b = vVar;
        this.a = hVar.j();
        this.i = yVar;
        this.o = cVar;
        this.k = bVar;
        this.l = aVar;
        this.m = executorService;
        this.j = fVar;
        this.n = new n(executorService);
    }

    private void d() {
        try {
            this.g = Boolean.TRUE.equals((Boolean) g0.a(this.n.h(new d())));
        } catch (Exception unused) {
            this.g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> i(com.google.firebase.crashlytics.internal.settings.h hVar) {
        q();
        try {
            this.k.a(new com.google.firebase.crashlytics.h.i.a() { // from class: com.google.firebase.crashlytics.internal.common.b
                @Override // com.google.firebase.crashlytics.h.i.a
                public final void a(String str) {
                    this.a.n(str);
                }
            });
            if (!hVar.b().f4649b.a) {
                com.google.firebase.crashlytics.h.f.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return com.google.android.gms.tasks.h.e(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.h.A(hVar)) {
                com.google.firebase.crashlytics.h.f.f().k("Previous sessions could not be finalized.");
            }
            return this.h.T(hVar.a());
        } catch (Exception e2) {
            com.google.firebase.crashlytics.h.f.f().e("Crashlytics encountered a problem during asynchronous initialization.", e2);
            return com.google.android.gms.tasks.h.e(e2);
        } finally {
            p();
        }
    }

    private void k(com.google.firebase.crashlytics.internal.settings.h hVar) {
        Future<?> futureSubmit = this.m.submit(new b(hVar));
        com.google.firebase.crashlytics.h.f.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            com.google.firebase.crashlytics.h.f.f().e("Crashlytics was interrupted during initialization.", e2);
        } catch (ExecutionException e3) {
            com.google.firebase.crashlytics.h.f.f().e("Crashlytics encountered a problem during initialization.", e3);
        } catch (TimeoutException e4) {
            com.google.firebase.crashlytics.h.f.f().e("Crashlytics timed out during initialization.", e4);
        }
    }

    public static String l() {
        return "18.2.11";
    }

    static boolean m(String str, boolean z) {
        if (!z) {
            com.google.firebase.crashlytics.h.f.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    public Task<Boolean> e() {
        return this.h.n();
    }

    public Task<Void> f() {
        return this.h.s();
    }

    public boolean g() {
        return this.g;
    }

    boolean h() {
        return this.f4535e.c();
    }

    public Task<Void> j(com.google.firebase.crashlytics.internal.settings.h hVar) {
        return g0.b(this.m, new a(hVar));
    }

    public void n(String str) {
        this.h.X(System.currentTimeMillis() - this.d, str);
    }

    public void o(Throwable th) {
        this.h.W(Thread.currentThread(), th);
    }

    void p() {
        this.n.h(new c());
    }

    void q() {
        this.n.b();
        this.f4535e.a();
        com.google.firebase.crashlytics.h.f.f().i("Initialization marker file was created.");
    }

    public boolean r(h hVar, com.google.firebase.crashlytics.internal.settings.h hVar2) {
        if (!m(hVar.f4515b, CommonUtils.k(this.a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
        String string = new m(this.i).toString();
        try {
            this.f = new q("crash_marker", this.j);
            this.f4535e = new q("initialization_marker", this.j);
            com.google.firebase.crashlytics.h.j.i iVar = new com.google.firebase.crashlytics.h.j.i(string, this.j, this.n);
            com.google.firebase.crashlytics.h.j.e eVar = new com.google.firebase.crashlytics.h.j.e(this.j);
            this.h = new o(this.a, this.n, this.i, this.f4534b, this.j, this.f, hVar, iVar, eVar, e0.e(this.a, this.i, this.j, hVar, eVar, iVar, new com.google.firebase.crashlytics.h.n.a(1024, new com.google.firebase.crashlytics.h.n.c(10)), hVar2, this.c), this.o, this.l);
            boolean zH = h();
            d();
            this.h.y(string, Thread.getDefaultUncaughtExceptionHandler(), hVar2);
            if (!zH || !CommonUtils.c(this.a)) {
                com.google.firebase.crashlytics.h.f.f().b("Successfully configured exception handler.");
                return true;
            }
            com.google.firebase.crashlytics.h.f.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            k(hVar2);
            return false;
        } catch (Exception e2) {
            com.google.firebase.crashlytics.h.f.f().e("Crashlytics was not started due to an exception during initialization", e2);
            this.h = null;
            return false;
        }
    }

    public Task<Void> s() {
        return this.h.P();
    }

    public void t(Boolean bool) {
        this.f4534b.g(bool);
    }

    public void u(String str, String str2) {
        this.h.Q(str, str2);
    }

    public void v(Map<String, String> map) {
        this.h.R(map);
    }

    public void w(String str) {
        this.h.S(str);
    }
}
