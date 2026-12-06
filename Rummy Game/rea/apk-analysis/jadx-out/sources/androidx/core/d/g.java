package androidx.core.d;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1221b;

        /* JADX INFO: renamed from: androidx.core.d.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0036a extends Thread {
            private final int a;

            C0036a(Runnable runnable, String str, int i) {
                super(runnable, str);
                this.a = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.a);
                super.run();
            }
        }

        a(String str, int i) {
            this.a = str;
            this.f1221b = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0036a(runnable, this.a, this.f1221b);
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class b<T> implements Runnable {
        private Callable<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.core.util.a<T> f1222b;
        private Handler c;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {
            final /* synthetic */ androidx.core.util.a a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f1223b;

            a(b bVar, androidx.core.util.a aVar, Object obj) {
                this.a = aVar;
                this.f1223b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.a.accept(this.f1223b);
            }
        }

        b(Handler handler, Callable<T> callable, androidx.core.util.a<T> aVar) {
            this.a = callable;
            this.f1222b = aVar;
            this.c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.c.post(new a(this, this.f1222b, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i, int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i2, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static <T> void b(Executor executor, Callable<T> callable, androidx.core.util.a<T> aVar) {
        executor.execute(new b(androidx.core.d.b.a(), callable, aVar));
    }

    static <T> T c(ExecutorService executorService, Callable<T> callable, int i) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw e2;
        } catch (ExecutionException e3) {
            throw new RuntimeException(e3);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
