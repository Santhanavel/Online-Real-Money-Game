package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Task;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {
    private static final ExecutorService a = w.c("awaitEvenIfOnMainThread task continuation executor");

    /* JADX INFO: compiled from: Utils.java */
    class a implements Runnable {
        final /* synthetic */ Callable a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.f f4514b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Utils.java */
        class C0245a<T> implements com.google.android.gms.tasks.a<T, Void> {
            C0245a() {
            }

            @Override // com.google.android.gms.tasks.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(Task<T> task) throws Exception {
                if (task.r()) {
                    a.this.f4514b.c(task.n());
                    return null;
                }
                a.this.f4514b.b(task.m());
                return null;
            }
        }

        a(Callable callable, com.google.android.gms.tasks.f fVar) {
            this.a = callable;
            this.f4514b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((Task) this.a.call()).j(new C0245a());
            } catch (Exception e2) {
                this.f4514b.b(e2);
            }
        }
    }

    public static <T> T a(Task<T> task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.k(a, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.crashlytics.internal.common.g
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
                return g0.c(countDownLatch, task2);
            }
        });
        countDownLatch.await(4L, TimeUnit.SECONDS);
        if (task.r()) {
            return task.n();
        }
        if (task.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.q()) {
            throw new IllegalStateException(task.m());
        }
        throw new TimeoutException();
    }

    public static <T> Task<T> b(Executor executor, Callable<Task<T>> callable) {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        executor.execute(new a(callable, fVar));
        return fVar.a();
    }

    static /* synthetic */ Object c(CountDownLatch countDownLatch, Task task) throws Exception {
        countDownLatch.countDown();
        return null;
    }

    static /* synthetic */ Void d(com.google.android.gms.tasks.f fVar, Task task) throws Exception {
        if (task.r()) {
            fVar.e(task.n());
            return null;
        }
        fVar.d((Exception) Objects.requireNonNull(task.m()));
        return null;
    }

    static /* synthetic */ Void e(com.google.android.gms.tasks.f fVar, Task task) throws Exception {
        if (task.r()) {
            fVar.e(task.n());
            return null;
        }
        fVar.d((Exception) Objects.requireNonNull(task.m()));
        return null;
    }

    public static <T> Task<T> f(Task<T> task, Task<T> task2) {
        final com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        com.google.android.gms.tasks.a<T, TContinuationResult> aVar = new com.google.android.gms.tasks.a() { // from class: com.google.firebase.crashlytics.internal.common.e
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task3) {
                return g0.d(fVar, task3);
            }
        };
        task.j(aVar);
        task2.j(aVar);
        return fVar.a();
    }

    public static <T> Task<T> g(Executor executor, Task<T> task, Task<T> task2) {
        final com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        com.google.android.gms.tasks.a<T, TContinuationResult> aVar = new com.google.android.gms.tasks.a() { // from class: com.google.firebase.crashlytics.internal.common.f
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task3) {
                return g0.e(fVar, task3);
            }
        };
        task.k(executor, aVar);
        task2.k(executor, aVar);
        return fVar.a();
    }
}
