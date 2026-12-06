package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final Map<String, j> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f4886e = new Executor() { // from class: com.google.firebase.remoteconfig.internal.h
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private final ExecutorService a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f4887b;
    private Task<k> c = null;

    /* JADX INFO: compiled from: ConfigCacheClient.java */
    private static class b<TResult> implements com.google.android.gms.tasks.d<TResult>, com.google.android.gms.tasks.c, com.google.android.gms.tasks.b {
        private final CountDownLatch a;

        private b() {
            this.a = new CountDownLatch(1);
        }

        public boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.await(j, timeUnit);
        }

        @Override // com.google.android.gms.tasks.b
        public void b() {
            this.a.countDown();
        }

        @Override // com.google.android.gms.tasks.c
        public void onFailure(Exception exc) {
            this.a.countDown();
        }

        @Override // com.google.android.gms.tasks.d
        public void onSuccess(TResult tresult) {
            this.a.countDown();
        }
    }

    private j(ExecutorService executorService, o oVar) {
        this.a = executorService;
        this.f4887b = oVar;
    }

    private static <TResult> TResult a(Task<TResult> task, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        b bVar = new b();
        task.i(f4886e, bVar);
        task.f(f4886e, bVar);
        task.a(f4886e, bVar);
        if (!bVar.a(j, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.r()) {
            return task.n();
        }
        throw new ExecutionException(task.m());
    }

    public static synchronized j f(ExecutorService executorService, o oVar) {
        String strB;
        strB = oVar.b();
        if (!d.containsKey(strB)) {
            d.put(strB, new j(executorService, oVar));
        }
        return d.get(strB);
    }

    private synchronized void k(k kVar) {
        this.c = com.google.android.gms.tasks.h.f(kVar);
    }

    public void b() {
        synchronized (this) {
            this.c = com.google.android.gms.tasks.h.f(null);
        }
        this.f4887b.a();
    }

    public synchronized Task<k> c() {
        if (this.c == null || (this.c.q() && !this.c.r())) {
            ExecutorService executorService = this.a;
            final o oVar = this.f4887b;
            Objects.requireNonNull(oVar);
            this.c = com.google.android.gms.tasks.h.d(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.internal.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return oVar.d();
                }
            });
        }
        return this.c;
    }

    public k d() {
        return e(5L);
    }

    k e(long j) {
        synchronized (this) {
            if (this.c != null && this.c.r()) {
                return this.c.n();
            }
            try {
                return (k) a(c(), j, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                return null;
            }
        }
    }

    public /* synthetic */ Void g(k kVar) throws Exception {
        return this.f4887b.e(kVar);
    }

    public /* synthetic */ Task h(boolean z, k kVar, Void r3) throws Exception {
        if (z) {
            k(kVar);
        }
        return com.google.android.gms.tasks.h.f(kVar);
    }

    public Task<k> i(k kVar) {
        return j(kVar, true);
    }

    public Task<k> j(final k kVar, final boolean z) {
        return com.google.android.gms.tasks.h.d(this.a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.g(kVar);
            }
        }).t(this.a, new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.internal.a
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return this.a.h(z, kVar, (Void) obj);
            }
        });
    }
}
