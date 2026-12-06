package bolts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Task.java */
/* JADX INFO: loaded from: classes.dex */
public class e<TResult> {
    private static final Executor i;
    private static volatile d j;
    private static e<?> k;
    private static e<Boolean> l;
    private static e<Boolean> m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1916b;
    private boolean c;
    private TResult d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f1917e;
    private boolean f;
    private g g;
    private final Object a = new Object();
    private List<bolts.d<TResult, Void>> h = new ArrayList();

    /* JADX INFO: compiled from: Task.java */
    class a implements bolts.d<TResult, Void> {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ bolts.d f1918b;
        final /* synthetic */ Executor c;
        final /* synthetic */ bolts.c d;

        a(e eVar, f fVar, bolts.d dVar, Executor executor, bolts.c cVar) {
            this.a = fVar;
            this.f1918b = dVar;
            this.c = executor;
            this.d = cVar;
        }

        @Override // bolts.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(e<TResult> eVar) {
            e.d(this.a, this.f1918b, eVar, this.c, this.d);
            return null;
        }
    }

    /* JADX INFO: compiled from: Task.java */
    static class b implements Runnable {
        final /* synthetic */ bolts.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f1919b;
        final /* synthetic */ bolts.d c;
        final /* synthetic */ e d;

        b(bolts.c cVar, f fVar, bolts.d dVar, e eVar) {
            this.a = cVar;
            this.f1919b = fVar;
            this.c = dVar;
            this.d = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            bolts.c cVar = this.a;
            if (cVar != null && cVar.a()) {
                this.f1919b.b();
                return;
            }
            try {
                this.f1919b.d(this.c.a(this.d));
            } catch (CancellationException unused) {
                this.f1919b.b();
            } catch (Exception e2) {
                this.f1919b.c(e2);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    static class c implements Runnable {
        final /* synthetic */ bolts.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f1920b;
        final /* synthetic */ Callable c;

        c(bolts.c cVar, f fVar, Callable callable) {
            this.a = cVar;
            this.f1920b = fVar;
            this.c = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            bolts.c cVar = this.a;
            if (cVar != null && cVar.a()) {
                this.f1920b.b();
                return;
            }
            try {
                this.f1920b.d(this.c.call());
            } catch (CancellationException unused) {
                this.f1920b.b();
            } catch (Exception e2) {
                this.f1920b.c(e2);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    public interface d {
        void a(e<?> eVar, UnobservedTaskException unobservedTaskException);
    }

    static {
        bolts.b.a();
        i = bolts.b.b();
        bolts.a.c();
        k = new e<>((Object) null);
        l = new e<>(Boolean.TRUE);
        m = new e<>(Boolean.FALSE);
        new e(true);
    }

    e() {
    }

    public static <TResult> e<TResult> b(Callable<TResult> callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static <TResult> e<TResult> c(Callable<TResult> callable, Executor executor, bolts.c cVar) {
        f fVar = new f();
        try {
            executor.execute(new c(cVar, fVar, callable));
        } catch (Exception e2) {
            fVar.c(new ExecutorException(e2));
        }
        return fVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void d(f<TContinuationResult> fVar, bolts.d<TResult, TContinuationResult> dVar, e<TResult> eVar, Executor executor, bolts.c cVar) {
        try {
            executor.execute(new b(cVar, fVar, dVar, eVar));
        } catch (Exception e2) {
            fVar.c(new ExecutorException(e2));
        }
    }

    public static <TResult> e<TResult> g(Exception exc) {
        f fVar = new f();
        fVar.c(exc);
        return fVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> e<TResult> h(TResult tresult) {
        if (tresult == 0) {
            return (e<TResult>) k;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (e<TResult>) l : (e<TResult>) m;
        }
        f fVar = new f();
        fVar.d(tresult);
        return fVar.a();
    }

    public static d k() {
        return j;
    }

    private void o() {
        synchronized (this.a) {
            Iterator<bolts.d<TResult, Void>> it = this.h.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
            this.h = null;
        }
    }

    public <TContinuationResult> e<TContinuationResult> e(bolts.d<TResult, TContinuationResult> dVar) {
        return f(dVar, i, null);
    }

    public <TContinuationResult> e<TContinuationResult> f(bolts.d<TResult, TContinuationResult> dVar, Executor executor, bolts.c cVar) {
        boolean zM;
        f fVar = new f();
        synchronized (this.a) {
            zM = m();
            if (!zM) {
                this.h.add(new a(this, fVar, dVar, executor, cVar));
            }
        }
        if (zM) {
            d(fVar, dVar, this, executor, cVar);
        }
        return fVar.a();
    }

    public Exception i() {
        Exception exc;
        synchronized (this.a) {
            if (this.f1917e != null) {
                this.f = true;
                if (this.g != null) {
                    this.g.a();
                    this.g = null;
                }
            }
            exc = this.f1917e;
        }
        return exc;
    }

    public TResult j() {
        TResult tresult;
        synchronized (this.a) {
            tresult = this.d;
        }
        return tresult;
    }

    public boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public boolean m() {
        boolean z;
        synchronized (this.a) {
            z = this.f1916b;
        }
        return z;
    }

    public boolean n() {
        boolean z;
        synchronized (this.a) {
            z = i() != null;
        }
        return z;
    }

    boolean p() {
        synchronized (this.a) {
            if (this.f1916b) {
                return false;
            }
            this.f1916b = true;
            this.c = true;
            this.a.notifyAll();
            o();
            return true;
        }
    }

    boolean q(Exception exc) {
        synchronized (this.a) {
            if (this.f1916b) {
                return false;
            }
            this.f1916b = true;
            this.f1917e = exc;
            this.f = false;
            this.a.notifyAll();
            o();
            if (!this.f && k() != null) {
                this.g = new g(this);
            }
            return true;
        }
    }

    boolean r(TResult tresult) {
        synchronized (this.a) {
            if (this.f1916b) {
                return false;
            }
            this.f1916b = true;
            this.d = tresult;
            this.a.notifyAll();
            o();
            return true;
        }
    }

    private e(TResult tresult) {
        r(tresult);
    }

    private e(boolean z) {
        if (z) {
            p();
        } else {
            r(null);
        }
    }
}
