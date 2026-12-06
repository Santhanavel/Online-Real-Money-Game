package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    private Runnable c;
    private ExecutorService d;
    private int a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6762b = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<okhttp3.internal.connection.e.a> f6763e = new ArrayDeque<>();
    private final ArrayDeque<okhttp3.internal.connection.e.a> f = new ArrayDeque<>();
    private final ArrayDeque<okhttp3.internal.connection.e> g = new ArrayDeque<>();

    private final okhttp3.internal.connection.e.a e(String str) {
        for (okhttp3.internal.connection.e.a aVar : this.f) {
            if (kotlin.u.d.l.a(aVar.d(), str)) {
                return aVar;
            }
        }
        for (okhttp3.internal.connection.e.a aVar2 : this.f6763e) {
            if (kotlin.u.d.l.a(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final <T> void f(Deque<T> deque, T t2) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t2)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.c;
            kotlin.q qVar = kotlin.q.a;
        }
        if (i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean i() {
        int i;
        boolean z;
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<okhttp3.internal.connection.e.a> it = this.f6763e.iterator();
            kotlin.u.d.l.d(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                okhttp3.internal.connection.e.a next = it.next();
                if (this.f.size() >= this.a) {
                    break;
                }
                if (next.c().get() < this.f6762b) {
                    it.remove();
                    next.c().incrementAndGet();
                    kotlin.u.d.l.d(next, "asyncCall");
                    arrayList.add(next);
                    this.f.add(next);
                }
            }
            z = l() > 0;
            kotlin.q qVar = kotlin.q.a;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((okhttp3.internal.connection.e.a) arrayList.get(i)).a(d());
        }
        return z;
    }

    public final synchronized void a() {
        Iterator<okhttp3.internal.connection.e.a> it = this.f6763e.iterator();
        while (it.hasNext()) {
            it.next().b().cancel();
        }
        Iterator<okhttp3.internal.connection.e.a> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().b().cancel();
        }
        Iterator<okhttp3.internal.connection.e> it3 = this.g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    public final void b(okhttp3.internal.connection.e.a aVar) {
        okhttp3.internal.connection.e.a aVarE;
        kotlin.u.d.l.e(aVar, "call");
        synchronized (this) {
            this.f6763e.add(aVar);
            if (!aVar.b().m() && (aVarE = e(aVar.d())) != null) {
                aVar.e(aVarE);
            }
            kotlin.q qVar = kotlin.q.a;
        }
        i();
    }

    public final synchronized void c(okhttp3.internal.connection.e eVar) {
        kotlin.u.d.l.e(eVar, "call");
        this.g.add(eVar);
    }

    public final synchronized ExecutorService d() {
        ExecutorService executorService;
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.k0.c.J(okhttp3.k0.c.h + " Dispatcher", false));
        }
        executorService = this.d;
        kotlin.u.d.l.c(executorService);
        return executorService;
    }

    public final void g(okhttp3.internal.connection.e.a aVar) {
        kotlin.u.d.l.e(aVar, "call");
        aVar.c().decrementAndGet();
        f(this.f, aVar);
    }

    public final void h(okhttp3.internal.connection.e eVar) {
        kotlin.u.d.l.e(eVar, "call");
        f(this.g, eVar);
    }

    public final synchronized List<f> j() {
        List<f> listUnmodifiableList;
        ArrayDeque<okhttp3.internal.connection.e.a> arrayDeque = this.f6763e;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(arrayDeque, 10));
        Iterator<T> it = arrayDeque.iterator();
        while (it.hasNext()) {
            arrayList.add(((okhttp3.internal.connection.e.a) it.next()).b());
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiable…yncCalls.map { it.call })");
        return listUnmodifiableList;
    }

    public final synchronized List<f> k() {
        List<f> listUnmodifiableList;
        ArrayDeque<okhttp3.internal.connection.e> arrayDeque = this.g;
        ArrayDeque<okhttp3.internal.connection.e.a> arrayDeque2 = this.f;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(arrayDeque2, 10));
        Iterator<T> it = arrayDeque2.iterator();
        while (it.hasNext()) {
            arrayList.add(((okhttp3.internal.connection.e.a) it.next()).b());
        }
        listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.w.R(arrayDeque, arrayList));
        kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiable…yncCalls.map { it.call })");
        return listUnmodifiableList;
    }

    public final synchronized int l() {
        return this.f.size() + this.g.size();
    }
}
