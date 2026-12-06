package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: classes2.dex */
class e1 {
    private static final long i = TimeUnit.HOURS.toSeconds(8);
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0 f4756b;
    private final n0 c;
    private final FirebaseMessaging d;
    private final ScheduledExecutorService f;
    private final d1 h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<com.google.android.gms.tasks.f<Void>>> f4757e = new u.b.a();
    private boolean g = false;

    private e1(FirebaseMessaging firebaseMessaging, q0 q0Var, d1 d1Var, n0 n0Var, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = firebaseMessaging;
        this.f4756b = q0Var;
        this.h = d1Var;
        this.c = n0Var;
        this.a = context;
        this.f = scheduledExecutorService;
    }

    private void a(c1 c1Var, com.google.android.gms.tasks.f<Void> fVar) {
        ArrayDeque<com.google.android.gms.tasks.f<Void>> arrayDeque;
        synchronized (this.f4757e) {
            String strE = c1Var.e();
            if (this.f4757e.containsKey(strE)) {
                arrayDeque = this.f4757e.get(strE);
            } else {
                ArrayDeque<com.google.android.gms.tasks.f<Void>> arrayDeque2 = new ArrayDeque<>();
                this.f4757e.put(strE, arrayDeque2);
                arrayDeque = arrayDeque2;
            }
            arrayDeque.add(fVar);
        }
    }

    private static <T> void b(Task<T> task) throws IOException {
        try {
            com.google.android.gms.tasks.h.b(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e3);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void c(String str) throws IOException {
        b(this.c.k(this.d.c(), str));
    }

    private void d(String str) throws IOException {
        b(this.c.l(this.d.c(), str));
    }

    static Task<e1> e(final FirebaseMessaging firebaseMessaging, final q0 q0Var, final n0 n0Var, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.h.d(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.i(context, scheduledExecutorService, firebaseMessaging, q0Var, n0Var);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    static /* synthetic */ e1 i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, q0 q0Var, n0 n0Var) throws Exception {
        return new e1(firebaseMessaging, q0Var, d1.b(context, scheduledExecutorService), n0Var, context, scheduledExecutorService);
    }

    private void j(c1 c1Var) {
        synchronized (this.f4757e) {
            String strE = c1Var.e();
            if (this.f4757e.containsKey(strE)) {
                ArrayDeque<com.google.android.gms.tasks.f<Void>> arrayDeque = this.f4757e.get(strE);
                com.google.android.gms.tasks.f<Void> fVarPoll = arrayDeque.poll();
                if (fVarPoll != null) {
                    fVarPoll.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f4757e.remove(strE);
                }
            }
        }
    }

    private void o() {
        if (h()) {
            return;
        }
        s(0L);
    }

    boolean f() {
        return this.h.c() != null;
    }

    synchronized boolean h() {
        return this.g;
    }

    boolean k(c1 c1Var) throws IOException {
        try {
            String strB = c1Var.b();
            byte b2 = -1;
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b2 = 1;
                }
            } else if (strB.equals("S")) {
                b2 = 0;
            }
            if (b2 == 0) {
                c(c1Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + c1Var.c() + " succeeded.");
                }
            } else if (b2 == 1) {
                d(c1Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + c1Var.c() + " succeeded.");
                }
            } else if (g()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + c1Var + ".");
            }
            return true;
        } catch (IOException e2) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e2.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e2.getMessage())) {
                if (e2.getMessage() != null) {
                    throw e2;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e2.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j) {
        this.f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    Task<Void> m(c1 c1Var) {
        this.h.a(c1Var);
        com.google.android.gms.tasks.f<Void> fVar = new com.google.android.gms.tasks.f<>();
        a(c1Var, fVar);
        return fVar.a();
    }

    synchronized void n(boolean z) {
        this.g = z;
    }

    void p() {
        if (f()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> q(String str) {
        Task<Void> taskM = m(c1.f(str));
        p();
        return taskM;
    }

    boolean r() throws IOException {
        while (true) {
            synchronized (this) {
                c1 c1VarC = this.h.c();
                if (c1VarC == null) {
                    if (g()) {
                        Log.d("FirebaseMessaging", "topic sync succeeded");
                    }
                    return true;
                }
                if (!k(c1VarC)) {
                    return false;
                }
                this.h.e(c1VarC);
                j(c1VarC);
            }
        }
    }

    void s(long j) {
        l(new f1(this, this.a, this.f4756b, Math.min(Math.max(30L, 2 * j), i)), j);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> t(String str) {
        Task<Void> taskM = m(c1.g(str));
        p();
        return taskM;
    }
}
