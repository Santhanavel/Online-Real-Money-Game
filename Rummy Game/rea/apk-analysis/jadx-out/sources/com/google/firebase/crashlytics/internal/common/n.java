package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Task<Void> f4521b = com.google.android.gms.tasks.h.f(null);
    private final Object c = new Object();
    private final ThreadLocal<Boolean> d = new ThreadLocal<>();

    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class b implements Callable<Void> {
        final /* synthetic */ Runnable a;

        b(n nVar, Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            this.a.run();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class c<T> implements com.google.android.gms.tasks.a<Void, T> {
        final /* synthetic */ Callable a;

        c(n nVar, Callable callable) {
            this.a = callable;
        }

        @Override // com.google.android.gms.tasks.a
        public T a(Task<Void> task) throws Exception {
            return (T) this.a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class d<T> implements com.google.android.gms.tasks.a<T, Void> {
        d(n nVar) {
        }

        @Override // com.google.android.gms.tasks.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(Task<T> task) throws Exception {
            return null;
        }
    }

    public n(Executor executor) {
        this.a = executor;
        executor.execute(new a());
    }

    private <T> Task<Void> d(Task<T> task) {
        return task.k(this.a, new d(this));
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.d.get());
    }

    private <T> com.google.android.gms.tasks.a<Void, T> f(Callable<T> callable) {
        return new c(this, callable);
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.a;
    }

    Task<Void> g(Runnable runnable) {
        return h(new b(this, runnable));
    }

    public <T> Task<T> h(Callable<T> callable) {
        Task<T> taskK;
        synchronized (this.c) {
            taskK = this.f4521b.k(this.a, f(callable));
            this.f4521b = d(taskK);
        }
        return taskK;
    }

    public <T> Task<T> i(Callable<Task<T>> callable) {
        Task<T> taskL;
        synchronized (this.c) {
            taskL = this.f4521b.l(this.a, f(callable));
            this.f4521b = d(taskL);
        }
        return taskL;
    }
}
