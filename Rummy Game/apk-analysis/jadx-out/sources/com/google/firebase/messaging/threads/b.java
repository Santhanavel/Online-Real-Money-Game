package com.google.firebase.messaging.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PoolableExecutors.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final com.google.firebase.messaging.threads.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.firebase.messaging.threads.a f4789b;

    /* JADX INFO: renamed from: com.google.firebase.messaging.threads.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoolableExecutors.java */
    private static class C0280b implements com.google.firebase.messaging.threads.a {
        private C0280b() {
        }

        @Override // com.google.firebase.messaging.threads.a
        public ExecutorService a(ThreadFactory threadFactory, ThreadPriority threadPriority) {
            return b(1, threadFactory, threadPriority);
        }

        public ExecutorService b(int i, ThreadFactory threadFactory, ThreadPriority threadPriority) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0280b c0280b = new C0280b();
        a = c0280b;
        f4789b = c0280b;
    }

    public static com.google.firebase.messaging.threads.a a() {
        return f4789b;
    }
}
