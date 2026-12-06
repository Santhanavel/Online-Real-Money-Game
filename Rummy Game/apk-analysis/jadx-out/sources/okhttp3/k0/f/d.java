package okhttp3.k0.f;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: TaskQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6699b;
    private final List<a> c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f6700e;
    private final String f;

    public d(e eVar, String str) {
        l.e(eVar, "taskRunner");
        l.e(str, "name");
        this.f6700e = eVar;
        this.f = str;
        this.c = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        dVar.i(aVar, j);
    }

    public final void a() {
        if (!okhttp3.k0.c.g || !Thread.holdsLock(this)) {
            synchronized (this.f6700e) {
                if (b()) {
                    this.f6700e.h(this);
                }
                q qVar = q.a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final boolean b() {
        a aVar = this.f6699b;
        if (aVar != null) {
            l.c(aVar);
            if (aVar.a()) {
                this.d = true;
            }
        }
        boolean z = false;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            if (this.c.get(size).a()) {
                a aVar2 = this.c.get(size);
                if (e.j.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.c.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final a c() {
        return this.f6699b;
    }

    public final boolean d() {
        return this.d;
    }

    public final List<a> e() {
        return this.c;
    }

    public final String f() {
        return this.f;
    }

    public final boolean g() {
        return this.a;
    }

    public final e h() {
        return this.f6700e;
    }

    public final void i(a aVar, long j) {
        l.e(aVar, "task");
        synchronized (this.f6700e) {
            if (!this.a) {
                if (k(aVar, j, false)) {
                    this.f6700e.h(this);
                }
                q qVar = q.a;
            } else if (aVar.a()) {
                if (e.j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a aVar, long j, boolean z) {
        String str;
        l.e(aVar, "task");
        aVar.e(this);
        long jB = this.f6700e.g().b();
        long j2 = jB + j;
        int iIndexOf = this.c.indexOf(aVar);
        if (iIndexOf != -1) {
            if (aVar.c() <= j2) {
                if (e.j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "already scheduled");
                }
                return false;
            }
            this.c.remove(iIndexOf);
        }
        aVar.g(j2);
        if (e.j.a().isLoggable(Level.FINE)) {
            if (z) {
                str = "run again after " + b.b(j2 - jB);
            } else {
                str = "scheduled after " + b.b(j2 - jB);
            }
            b.c(aVar, this, str);
        }
        Iterator<a> it = this.c.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (it.next().c() - jB > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.c.size();
        }
        this.c.add(size, aVar);
        return size == 0;
    }

    public final void l(a aVar) {
        this.f6699b = aVar;
    }

    public final void m(boolean z) {
        this.d = z;
    }

    public final void n() {
        if (!okhttp3.k0.c.g || !Thread.holdsLock(this)) {
            synchronized (this.f6700e) {
                this.a = true;
                if (b()) {
                    this.f6700e.h(this);
                }
                q qVar = q.a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public String toString() {
        return this.f;
    }
}
