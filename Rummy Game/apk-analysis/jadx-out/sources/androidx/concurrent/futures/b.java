package androidx.concurrent.futures;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f1128b;
        private androidx.concurrent.futures.c<Void> c = androidx.concurrent.futures.c.s();
        private boolean d;

        a() {
        }

        private void c() {
            this.a = null;
            this.f1128b = null;
            this.c = null;
        }

        void a() {
            this.a = null;
            this.f1128b = null;
            this.c.p(null);
        }

        public boolean b(T t2) {
            this.d = true;
            d<T> dVar = this.f1128b;
            boolean z = dVar != null && dVar.a(t2);
            if (z) {
                c();
            }
            return z;
        }

        protected void finalize() {
            androidx.concurrent.futures.c<Void> cVar;
            d<T> dVar = this.f1128b;
            if (dVar != null && !dVar.isDone()) {
                dVar.b(new C0025b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
            if (this.d || (cVar = this.c) == null) {
                return;
            }
            cVar.p(null);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    static final class C0025b extends Throwable {
        C0025b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface c<T> {
        Object a(a<T> aVar) throws Exception;
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class d<T> implements p1.c.b.a.a.a<T> {
        final WeakReference<a<T>> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f1129b = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String m() {
                a<T> aVar = d.this.a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.a + "]";
            }
        }

        d(a<T> aVar) {
            this.a = new WeakReference<>(aVar);
        }

        boolean a(T t2) {
            return this.f1129b.p(t2);
        }

        boolean b(Throwable th) {
            return this.f1129b.q(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            a<T> aVar = this.a.get();
            boolean zCancel = this.f1129b.cancel(z);
            if (zCancel && aVar != null) {
                aVar.a();
            }
            return zCancel;
        }

        @Override // p1.c.b.a.a.a
        public void e(Runnable runnable, Executor executor) {
            this.f1129b.e(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f1129b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f1129b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f1129b.isDone();
        }

        public String toString() {
            return this.f1129b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f1129b.get(j, timeUnit);
        }
    }

    public static <T> p1.c.b.a.a.a<T> a(c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f1128b = dVar;
        aVar.a = cVar.getClass();
        try {
            Object objA = cVar.a(aVar);
            if (objA != null) {
                aVar.a = objA;
            }
        } catch (Exception e2) {
            dVar.b(e2);
        }
        return dVar;
    }
}
