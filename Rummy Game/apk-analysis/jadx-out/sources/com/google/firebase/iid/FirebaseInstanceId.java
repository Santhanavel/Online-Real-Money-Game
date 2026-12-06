package com.google.firebase.iid;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FirebaseInstanceId {
    private static u j;
    static ScheduledExecutorService l;
    final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.h f4696b;
    private final n c;
    private final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f4697e;
    private final com.google.firebase.installations.h f;
    private boolean g;
    private final List<com.google.firebase.iid.w.a.InterfaceC0274a> h;
    private static final long i = TimeUnit.HOURS.toSeconds(8);
    private static final Pattern k = Pattern.compile("\\AA[\\w-]{38}\\z");

    FirebaseInstanceId(com.google.firebase.h hVar, n nVar, Executor executor, Executor executor2, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this.g = false;
        this.h = new ArrayList();
        if (n.c(hVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (j == null) {
                j = new u(hVar.j());
            }
        }
        this.f4696b = hVar;
        this.c = nVar;
        this.d = new k(hVar, nVar, bVar, bVar2, hVar2);
        this.a = executor2;
        this.f4697e = new s(executor);
        this.f = hVar2;
    }

    private static String C(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    private void G() {
        if (I(r())) {
            F();
        }
    }

    private <T> T b(Task<T> task) throws IOException {
        try {
            return (T) com.google.android.gms.tasks.h.b(task, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    D();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    private static <T> T c(Task<T> task) throws InterruptedException {
        com.google.android.gms.common.internal.r.l(task, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.c(d.a, new OnCompleteListener(countDownLatch) { // from class: com.google.firebase.iid.e
            private final CountDownLatch a;

            {
                this.a = countDownLatch;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task2) {
                this.a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) n(task);
    }

    private static void e(com.google.firebase.h hVar) {
        com.google.android.gms.common.internal.r.h(hVar.o().g(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        com.google.android.gms.common.internal.r.h(hVar.o().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        com.google.android.gms.common.internal.r.h(hVar.o().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        com.google.android.gms.common.internal.r.b(w(hVar.o().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        com.google.android.gms.common.internal.r.b(v(hVar.o().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Keep
    public static FirebaseInstanceId getInstance(com.google.firebase.h hVar) {
        e(hVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) hVar.h(FirebaseInstanceId.class);
        com.google.android.gms.common.internal.r.l(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public static FirebaseInstanceId k() {
        return getInstance(com.google.firebase.h.l());
    }

    private Task<l> m(final String str, String str2) {
        final String strC = C(str2);
        return com.google.android.gms.tasks.h.f(null).l(this.a, new com.google.android.gms.tasks.a(this, str, strC) { // from class: com.google.firebase.iid.c
            private final FirebaseInstanceId a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f4698b;
            private final String c;

            {
                this.a = this;
                this.f4698b = str;
                this.c = strC;
            }

            @Override // com.google.android.gms.tasks.a
            public Object a(Task task) {
                return this.a.B(this.f4698b, this.c, task);
            }
        });
    }

    private static <T> T n(Task<T> task) {
        if (task.r()) {
            return task.n();
        }
        if (task.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.q()) {
            throw new IllegalStateException(task.m());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    private String o() {
        return "[DEFAULT]".equals(this.f4696b.n()) ? "" : this.f4696b.p();
    }

    static boolean t() {
        return Log.isLoggable("FirebaseInstanceId", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3));
    }

    static boolean v(String str) {
        return k.matcher(str).matches();
    }

    static boolean w(String str) {
        return str.contains(Constants.COLON_SEPARATOR);
    }

    final /* synthetic */ Task A(final String str, final String str2, final String str3, final u.a aVar) {
        Task<TContinuationResult> taskT = this.d.e(str, str2, str3).t(this.a, new com.google.android.gms.tasks.e(this, str2, str3, str) { // from class: com.google.firebase.iid.g
            private final FirebaseInstanceId a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f4701b;
            private final String c;
            private final String d;

            {
                this.a = this;
                this.f4701b = str2;
                this.c = str3;
                this.d = str;
            }

            @Override // com.google.android.gms.tasks.e
            public Task a(Object obj) {
                return this.a.y(this.f4701b, this.c, this.d, (String) obj);
            }
        });
        taskT.i(h.a, new com.google.android.gms.tasks.d(this, aVar) { // from class: com.google.firebase.iid.i
            private final FirebaseInstanceId a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final u.a f4702b;

            {
                this.a = this;
                this.f4702b = aVar;
            }

            @Override // com.google.android.gms.tasks.d
            public void onSuccess(Object obj) {
                this.a.z(this.f4702b, (l) obj);
            }
        });
        return taskT;
    }

    final /* synthetic */ Task B(final String str, final String str2, Task task) throws Exception {
        final String strJ = j();
        final u.a aVarS = s(str, str2);
        return !I(aVarS) ? com.google.android.gms.tasks.h.f(new m(strJ, aVarS.a)) : this.f4697e.a(str, str2, new s.a(this, strJ, str, str2, aVarS) { // from class: com.google.firebase.iid.f
            private final FirebaseInstanceId a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f4699b;
            private final String c;
            private final String d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final u.a f4700e;

            {
                this.a = this;
                this.f4699b = strJ;
                this.c = str;
                this.d = str2;
                this.f4700e = aVarS;
            }

            @Override // com.google.firebase.iid.s.a
            public Task start() {
                return this.a.A(this.f4699b, this.c, this.d, this.f4700e);
            }
        });
    }

    synchronized void D() {
        j.d();
    }

    synchronized void E(boolean z) {
        this.g = z;
    }

    synchronized void F() {
        if (this.g) {
            return;
        }
        H(0L);
    }

    synchronized void H(long j2) {
        g(new v(this, Math.min(Math.max(30L, j2 + j2), i)), j2);
        this.g = true;
    }

    boolean I(u.a aVar) {
        return aVar == null || aVar.c(this.c.a());
    }

    void a(com.google.firebase.iid.w.a.InterfaceC0274a interfaceC0274a) {
        this.h.add(interfaceC0274a);
    }

    String d() throws IOException {
        return q(n.c(this.f4696b), "*");
    }

    @Deprecated
    public void f(String str, String str2) throws IOException {
        e(this.f4696b);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        String strC = C(str2);
        b(this.d.b(j(), str, strC));
        j.e(o(), str, strC);
    }

    void g(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            if (l == null) {
                l = new ScheduledThreadPoolExecutor(1, new com.google.android.gms.common.util.r.b("FirebaseInstanceId"));
            }
            l.schedule(runnable, j2, TimeUnit.SECONDS);
        }
    }

    com.google.firebase.h h() {
        return this.f4696b;
    }

    @Deprecated
    public String i() {
        e(this.f4696b);
        G();
        return j();
    }

    String j() {
        try {
            j.j(this.f4696b.p());
            return (String) c(this.f.a());
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Deprecated
    public Task<l> l() {
        e(this.f4696b);
        return m(n.c(this.f4696b), "*");
    }

    @Deprecated
    public String p() {
        e(this.f4696b);
        u.a aVarR = r();
        if (I(aVarR)) {
            F();
        }
        return u.a.b(aVarR);
    }

    @Deprecated
    public String q(String str, String str2) throws IOException {
        e(this.f4696b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((l) b(m(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    u.a r() {
        return s(n.c(this.f4696b), "*");
    }

    u.a s(String str, String str2) {
        return j.g(o(), str, str2);
    }

    public boolean u() {
        return this.c.g();
    }

    final /* synthetic */ Task y(String str, String str2, String str3, String str4) throws Exception {
        j.i(o(), str, str2, str4, this.c.a());
        return com.google.android.gms.tasks.h.f(new m(str3, str4));
    }

    final /* synthetic */ void z(u.a aVar, l lVar) {
        String strA = lVar.a();
        if (aVar == null || !strA.equals(aVar.a)) {
            Iterator<com.google.firebase.iid.w.a.InterfaceC0274a> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        }
    }

    FirebaseInstanceId(com.google.firebase.h hVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this(hVar, new n(hVar.j()), b.b(), b.b(), bVar, bVar2, hVar2);
    }
}
