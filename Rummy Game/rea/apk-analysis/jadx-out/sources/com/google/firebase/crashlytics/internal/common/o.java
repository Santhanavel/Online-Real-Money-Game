package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import com.google.android.gms.tasks.Task;
import in.juspay.hypersdk.core.PaymentConstants;
import io.sentry.cache.EnvelopeCache;
import io.sentry.protocol.App;
import io.sentry.protocol.OperatingSystem;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes2.dex */
class o {
    static final FilenameFilter r = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.a
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f4522b;
    private final q c;
    private final com.google.firebase.crashlytics.h.j.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f4523e;
    private final y f;
    private final com.google.firebase.crashlytics.h.l.f g;
    private final com.google.firebase.crashlytics.internal.common.h h;
    private final com.google.firebase.crashlytics.h.j.e i;
    private final com.google.firebase.crashlytics.h.c j;
    private final com.google.firebase.crashlytics.h.h.a k;
    private final e0 l;
    private t m;
    final com.google.android.gms.tasks.f<Boolean> n = new com.google.android.gms.tasks.f<>();
    final com.google.android.gms.tasks.f<Boolean> o = new com.google.android.gms.tasks.f<>();
    final com.google.android.gms.tasks.f<Void> p = new com.google.android.gms.tasks.f<>();
    final AtomicBoolean q = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements t.a {
        a() {
        }

        @Override // com.google.firebase.crashlytics.internal.common.t.a
        public void a(com.google.firebase.crashlytics.internal.settings.h hVar, Thread thread, Throwable th) {
            o.this.H(hVar, thread, th);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements Callable<Task<Void>> {
        final /* synthetic */ long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f4524b;
        final /* synthetic */ Thread c;
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.h d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f4525e;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements com.google.android.gms.tasks.e<com.google.firebase.crashlytics.internal.settings.d, Void> {
            final /* synthetic */ Executor a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f4526b;

            a(Executor executor, String str) {
                this.a = executor;
                this.f4526b = str;
            }

            @Override // com.google.android.gms.tasks.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Task<Void> a(com.google.firebase.crashlytics.internal.settings.d dVar) throws Exception {
                if (dVar == null) {
                    com.google.firebase.crashlytics.h.f.f().k("Received null app settings, cannot send reports at crash time.");
                    return com.google.android.gms.tasks.h.f(null);
                }
                Task[] taskArr = new Task[2];
                taskArr[0] = o.this.N();
                taskArr[1] = o.this.l.v(this.a, b.this.f4525e ? this.f4526b : null);
                return com.google.android.gms.tasks.h.h(taskArr);
            }
        }

        b(long j, Throwable th, Thread thread, com.google.firebase.crashlytics.internal.settings.h hVar, boolean z) {
            this.a = j;
            this.f4524b = th;
            this.c = thread;
            this.d = hVar;
            this.f4525e = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> call() throws Exception {
            long jG = o.G(this.a);
            String strD = o.this.D();
            if (strD == null) {
                com.google.firebase.crashlytics.h.f.f().d("Tried to write a fatal exception while no session was open.");
                return com.google.android.gms.tasks.h.f(null);
            }
            o.this.c.a();
            o.this.l.q(this.f4524b, this.c, strD, jG);
            o.this.x(this.a);
            o.this.u(this.d);
            o.this.w(new m(o.this.f).toString());
            if (!o.this.f4522b.d()) {
                return com.google.android.gms.tasks.h.f(null);
            }
            Executor executorC = o.this.f4523e.c();
            return this.d.a().t(executorC, new a(executorC, strD));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements com.google.android.gms.tasks.e<Void, Boolean> {
        c(o oVar) {
        }

        @Override // com.google.android.gms.tasks.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Task<Boolean> a(Void r1) throws Exception {
            return com.google.android.gms.tasks.h.f(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements com.google.android.gms.tasks.e<Boolean, Void> {
        final /* synthetic */ Task a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements Callable<Task<Void>> {
            final /* synthetic */ Boolean a;

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.o$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsController.java */
            class C0246a implements com.google.android.gms.tasks.e<com.google.firebase.crashlytics.internal.settings.d, Void> {
                final /* synthetic */ Executor a;

                C0246a(Executor executor) {
                    this.a = executor;
                }

                @Override // com.google.android.gms.tasks.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Task<Void> a(com.google.firebase.crashlytics.internal.settings.d dVar) throws Exception {
                    if (dVar == null) {
                        com.google.firebase.crashlytics.h.f.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return com.google.android.gms.tasks.h.f(null);
                    }
                    o.this.N();
                    o.this.l.u(this.a);
                    o.this.p.e(null);
                    return com.google.android.gms.tasks.h.f(null);
                }
            }

            a(Boolean bool) {
                this.a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task<Void> call() throws Exception {
                if (this.a.booleanValue()) {
                    com.google.firebase.crashlytics.h.f.f().b("Sending cached crash reports...");
                    o.this.f4522b.c(this.a.booleanValue());
                    Executor executorC = o.this.f4523e.c();
                    return d.this.a.t(executorC, new C0246a(executorC));
                }
                com.google.firebase.crashlytics.h.f.f().i("Deleting cached crash reports...");
                o.r(o.this.L());
                o.this.l.t();
                o.this.p.e(null);
                return com.google.android.gms.tasks.h.f(null);
            }
        }

        d(Task task) {
            this.a = task;
        }

        @Override // com.google.android.gms.tasks.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Task<Void> a(Boolean bool) throws Exception {
            return o.this.f4523e.i(new a(bool));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements Callable<Void> {
        final /* synthetic */ long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4530b;

        e(long j, String str) {
            this.a = j;
            this.f4530b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (o.this.J()) {
                return null;
            }
            o.this.i.g(this.a, this.f4530b);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class f implements Runnable {
        final /* synthetic */ long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f4531b;
        final /* synthetic */ Thread c;

        f(long j, Throwable th, Thread thread) {
            this.a = j;
            this.f4531b = th;
            this.c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.J()) {
                return;
            }
            long jG = o.G(this.a);
            String strD = o.this.D();
            if (strD == null) {
                com.google.firebase.crashlytics.h.f.f().k("Tried to write a non-fatal exception while no session was open.");
            } else {
                o.this.l.r(this.f4531b, this.c, strD, jG);
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class g implements Callable<Void> {
        final /* synthetic */ String a;

        g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            o.this.w(this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class h implements Callable<Void> {
        final /* synthetic */ long a;

        h(long j) {
            this.a = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong(PaymentConstants.TIMESTAMP, this.a);
            o.this.k.a("_ae", bundle);
            return null;
        }
    }

    o(Context context, n nVar, y yVar, v vVar, com.google.firebase.crashlytics.h.l.f fVar, q qVar, com.google.firebase.crashlytics.internal.common.h hVar, com.google.firebase.crashlytics.h.j.i iVar, com.google.firebase.crashlytics.h.j.e eVar, e0 e0Var, com.google.firebase.crashlytics.h.c cVar, com.google.firebase.crashlytics.h.h.a aVar) {
        this.a = context;
        this.f4523e = nVar;
        this.f = yVar;
        this.f4522b = vVar;
        this.g = fVar;
        this.c = qVar;
        this.h = hVar;
        this.d = iVar;
        this.i = eVar;
        this.j = cVar;
        this.k = aVar;
        this.l = e0Var;
    }

    private static boolean B() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private Context C() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String D() {
        SortedSet<String> sortedSetM = this.l.m();
        if (sortedSetM.isEmpty()) {
            return null;
        }
        return sortedSetM.first();
    }

    private static long E() {
        return G(System.currentTimeMillis());
    }

    static List<b0> F(com.google.firebase.crashlytics.h.g gVar, String str, com.google.firebase.crashlytics.h.l.f fVar, byte[] bArr) {
        File fileO = fVar.o(str, "user-data");
        File fileO2 = fVar.o(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l("logs_file", "logs", bArr));
        arrayList.add(new x("crash_meta_file", "metadata", gVar.f()));
        arrayList.add(new x("session_meta_file", EnvelopeCache.PREFIX_CURRENT_SESSION_FILE, gVar.e()));
        arrayList.add(new x("app_meta_file", App.TYPE, gVar.a()));
        arrayList.add(new x("device_meta_file", "device", gVar.c()));
        arrayList.add(new x("os_meta_file", OperatingSystem.TYPE, gVar.b()));
        arrayList.add(new x("minidump_file", "minidump", gVar.d()));
        arrayList.add(new x("user_meta_file", PaymentConstants.SubCategory.Action.USER, fileO));
        arrayList.add(new x("keys_file", "keys", fileO2));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long G(long j) {
        return j / 1000;
    }

    private Task<Void> M(long j) {
        if (B()) {
            com.google.firebase.crashlytics.h.f.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return com.google.android.gms.tasks.h.f(null);
        }
        com.google.firebase.crashlytics.h.f.f().b("Logging app exception event to Firebase Analytics");
        return com.google.android.gms.tasks.h.d(new ScheduledThreadPoolExecutor(1), new h(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> N() {
        ArrayList arrayList = new ArrayList();
        for (File file : L()) {
            try {
                arrayList.add(M(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                com.google.firebase.crashlytics.h.f.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return com.google.android.gms.tasks.h.g(arrayList);
    }

    private Task<Boolean> U() {
        if (this.f4522b.d()) {
            com.google.firebase.crashlytics.h.f.f().b("Automatic data collection is enabled. Allowing upload.");
            this.n.e(Boolean.FALSE);
            return com.google.android.gms.tasks.h.f(Boolean.TRUE);
        }
        com.google.firebase.crashlytics.h.f.f().b("Automatic data collection is disabled.");
        com.google.firebase.crashlytics.h.f.f().i("Notifying that unsent reports are available.");
        this.n.e(Boolean.TRUE);
        Task<TContinuationResult> taskS = this.f4522b.i().s(new c(this));
        com.google.firebase.crashlytics.h.f.f().b("Waiting for send/deleteUnsentReports to be called.");
        return g0.f(taskS, this.o.a());
    }

    private void V(String str) {
        if (Build.VERSION.SDK_INT < 30) {
            com.google.firebase.crashlytics.h.f.f().i("ANR feature enabled, but device is API " + Build.VERSION.SDK_INT);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.l.s(str, historicalProcessExitReasons, new com.google.firebase.crashlytics.h.j.e(this.g, str), com.google.firebase.crashlytics.h.j.i.h(str, this.g, this.f4523e));
        } else {
            com.google.firebase.crashlytics.h.f.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static com.google.firebase.crashlytics.internal.model.b0.a o(y yVar, com.google.firebase.crashlytics.internal.common.h hVar) {
        return com.google.firebase.crashlytics.internal.model.b0.a.b(yVar.f(), hVar.f4516e, hVar.f, yVar.a(), DeliveryMechanism.determineFrom(hVar.c).getId(), hVar.g);
    }

    private static com.google.firebase.crashlytics.internal.model.b0.b p(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return com.google.firebase.crashlytics.internal.model.b0.b.c(CommonUtils.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.s(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), CommonUtils.y(context), CommonUtils.m(context), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static com.google.firebase.crashlytics.internal.model.b0.c q(Context context) {
        return com.google.firebase.crashlytics.internal.model.b0.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.z(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(boolean z, com.google.firebase.crashlytics.internal.settings.h hVar) {
        ArrayList arrayList = new ArrayList(this.l.m());
        if (arrayList.size() <= z) {
            com.google.firebase.crashlytics.h.f.f().i("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z ? 1 : 0);
        if (hVar.b().f4649b.f4651b) {
            V(str);
        } else {
            com.google.firebase.crashlytics.h.f.f().i("ANR feature disabled.");
        }
        if (this.j.d(str)) {
            z(str);
        }
        this.l.g(E(), z != 0 ? (String) arrayList.get(0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(String str) {
        long jE = E();
        com.google.firebase.crashlytics.h.f.f().b("Opening a new session with ID " + str);
        this.j.c(str, String.format(Locale.US, "Crashlytics Android SDK/%s", p.l()), jE, com.google.firebase.crashlytics.internal.model.b0.b(o(this.f, this.h), q(C()), p(C())));
        this.i.e(str);
        this.l.n(str, jE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(long j) {
        try {
            if (this.g.e(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().l("Could not create app exception marker file.", e2);
        }
    }

    private void z(String str) {
        com.google.firebase.crashlytics.h.f.f().i("Finalizing native report for session " + str);
        com.google.firebase.crashlytics.h.g gVarA = this.j.a(str);
        File fileD = gVarA.d();
        if (fileD == null || !fileD.exists()) {
            com.google.firebase.crashlytics.h.f.f().k("No minidump data found for session " + str);
            return;
        }
        long jLastModified = fileD.lastModified();
        com.google.firebase.crashlytics.h.j.e eVar = new com.google.firebase.crashlytics.h.j.e(this.g, str);
        File fileI = this.g.i(str);
        if (!fileI.isDirectory()) {
            com.google.firebase.crashlytics.h.f.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        x(jLastModified);
        List<b0> listF = F(gVarA, str, this.g, eVar.b());
        c0.b(fileI, listF);
        com.google.firebase.crashlytics.h.f.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.l.f(str, listF);
        eVar.a();
    }

    boolean A(com.google.firebase.crashlytics.internal.settings.h hVar) {
        this.f4523e.b();
        if (J()) {
            com.google.firebase.crashlytics.h.f.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        com.google.firebase.crashlytics.h.f.f().i("Finalizing previously open sessions.");
        try {
            v(true, hVar);
            com.google.firebase.crashlytics.h.f.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            com.google.firebase.crashlytics.h.f.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }

    void H(com.google.firebase.crashlytics.internal.settings.h hVar, Thread thread, Throwable th) {
        I(hVar, thread, th, false);
    }

    synchronized void I(com.google.firebase.crashlytics.internal.settings.h hVar, Thread thread, Throwable th, boolean z) {
        com.google.firebase.crashlytics.h.f.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        try {
            g0.a(this.f4523e.i(new b(System.currentTimeMillis(), th, thread, hVar, z)));
        } catch (TimeoutException unused) {
            com.google.firebase.crashlytics.h.f.f().d("Cannot send reports. Timed out while fetching settings.");
        } catch (Exception e2) {
            com.google.firebase.crashlytics.h.f.f().e("Error handling uncaught exception", e2);
        }
    }

    boolean J() {
        t tVar = this.m;
        return tVar != null && tVar.a();
    }

    List<File> L() {
        return this.g.f(r);
    }

    void O(String str) {
        this.f4523e.h(new g(str));
    }

    Task<Void> P() {
        this.o.e(Boolean.TRUE);
        return this.p.a();
    }

    void Q(String str, String str2) {
        try {
            this.d.k(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && CommonUtils.w(context)) {
                throw e2;
            }
            com.google.firebase.crashlytics.h.f.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void R(Map<String, String> map) {
        this.d.l(map);
    }

    void S(String str) {
        this.d.m(str);
    }

    Task<Void> T(Task<com.google.firebase.crashlytics.internal.settings.d> task) {
        if (this.l.j()) {
            com.google.firebase.crashlytics.h.f.f().i("Crash reports are available to be sent.");
            return U().s(new d(task));
        }
        com.google.firebase.crashlytics.h.f.f().i("No crash reports are available to be sent.");
        this.n.e(Boolean.FALSE);
        return com.google.android.gms.tasks.h.f(null);
    }

    void W(Thread thread, Throwable th) {
        this.f4523e.g(new f(System.currentTimeMillis(), th, thread));
    }

    void X(long j, String str) {
        this.f4523e.h(new e(j, str));
    }

    Task<Boolean> n() {
        if (this.q.compareAndSet(false, true)) {
            return this.n.a();
        }
        com.google.firebase.crashlytics.h.f.f().k("checkForUnsentReports should only be called once per execution.");
        return com.google.android.gms.tasks.h.f(Boolean.FALSE);
    }

    Task<Void> s() {
        this.o.e(Boolean.FALSE);
        return this.p.a();
    }

    boolean t() {
        if (!this.c.c()) {
            String strD = D();
            return strD != null && this.j.d(strD);
        }
        com.google.firebase.crashlytics.h.f.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    void u(com.google.firebase.crashlytics.internal.settings.h hVar) {
        v(false, hVar);
    }

    void y(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.internal.settings.h hVar) {
        O(str);
        t tVar = new t(new a(), hVar, uncaughtExceptionHandler, this.j);
        this.m = tVar;
        Thread.setDefaultUncaughtExceptionHandler(tVar);
    }
}
