package org.webrtc;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: ThreadUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class w1 {

    /* JADX INFO: compiled from: ThreadUtils.java */
    class a {
        Exception a;

        a() {
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    class b {
        public V a;

        b() {
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    class c implements f {
        final /* synthetic */ CountDownLatch a;

        c(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // org.webrtc.w1.f
        public void run() throws InterruptedException {
            this.a.await();
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    class d implements Runnable {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f6898b;
        final /* synthetic */ a c;
        final /* synthetic */ CountDownLatch d;

        d(b bVar, Callable callable, a aVar, CountDownLatch countDownLatch) {
            this.a = bVar;
            this.f6898b = callable;
            this.c = aVar;
            this.d = countDownLatch;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [V, java.lang.Object] */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.a = this.f6898b.call();
            } catch (Exception e2) {
                this.c.a = e2;
            }
            this.d.countDown();
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    class e implements Callable<Void> {
        final /* synthetic */ Runnable a;

        e(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.a.run();
            return null;
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    public interface f {
        void run() throws InterruptedException;
    }

    /* JADX INFO: compiled from: ThreadUtils.java */
    public static class g {
        private Thread a = Thread.currentThread();

        public void a() {
            if (this.a == null) {
                this.a = Thread.currentThread();
            }
            if (Thread.currentThread() != this.a) {
                throw new IllegalStateException("Wrong thread");
            }
        }

        public void b() {
            this.a = null;
        }
    }

    public static void a(CountDownLatch countDownLatch) {
        d(new c(countDownLatch));
    }

    public static void b() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new IllegalStateException("Not on main thread!");
        }
    }

    static StackTraceElement[] c(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length + stackTraceElementArr2.length];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr3, 0, stackTraceElementArr.length);
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, stackTraceElementArr.length, stackTraceElementArr2.length);
        return stackTraceElementArr3;
    }

    public static void d(f fVar) {
        boolean z = false;
        while (true) {
            try {
                fVar.run();
                break;
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static <V> V e(Handler handler, Callable<V> callable) {
        if (handler.getLooper().getThread() == Thread.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
        b bVar = new b();
        a aVar = new a();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        handler.post(new d(bVar, callable, aVar, countDownLatch));
        a(countDownLatch);
        if (aVar.a == null) {
            return bVar.a;
        }
        RuntimeException runtimeException = new RuntimeException(aVar.a);
        runtimeException.setStackTrace(c(aVar.a.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }

    public static void f(Handler handler, Runnable runnable) {
        e(handler, new e(runnable));
    }
}
