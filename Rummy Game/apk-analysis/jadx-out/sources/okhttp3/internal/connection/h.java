package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import kotlin.u.d.l;
import okhttp3.h0;

/* JADX INFO: compiled from: RealConnectionPool.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.k0.f.d f6620b;
    private final a c;
    private final ConcurrentLinkedQueue<g> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6621e;

    /* JADX INFO: compiled from: RealConnectionPool.kt */
    public static final class a extends okhttp3.k0.f.a {
        a(String str) {
            super(str, false, 2, null);
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            return h.this.b(System.nanoTime());
        }
    }

    public h(okhttp3.k0.f.e eVar, int i, long j, TimeUnit timeUnit) {
        l.e(eVar, "taskRunner");
        l.e(timeUnit, "timeUnit");
        this.f6621e = i;
        this.a = timeUnit.toNanos(j);
        this.f6620b = eVar.i();
        this.c = new a(okhttp3.k0.c.h + " ConnectionPool");
        this.d = new ConcurrentLinkedQueue<>();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
    }

    private final int d(g gVar, long j) {
        if (okhttp3.k0.c.g && !Thread.holdsLock(gVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(gVar);
            throw new AssertionError(sb.toString());
        }
        List<Reference<e>> listN = gVar.n();
        int i = 0;
        while (i < listN.size()) {
            Reference<e> reference = listN.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                if (reference == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                }
                okhttp3.k0.j.h.c.g().m("A connection to " + gVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                listN.remove(i);
                gVar.D(true);
                if (listN.isEmpty()) {
                    gVar.C(j - this.a);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    public final boolean a(okhttp3.a aVar, e eVar, List<h0> list, boolean z) {
        l.e(aVar, "address");
        l.e(eVar, "call");
        for (g gVar : this.d) {
            l.d(gVar, "connection");
            synchronized (gVar) {
                if (z) {
                    if (!gVar.v()) {
                    }
                    q qVar = q.a;
                }
                if (gVar.t(aVar, list)) {
                    eVar.c(gVar);
                    return true;
                }
                q qVar2 = q.a;
            }
        }
        return false;
    }

    public final long b(long j) {
        int i = 0;
        long j2 = Long.MIN_VALUE;
        g gVar = null;
        int i2 = 0;
        for (g gVar2 : this.d) {
            l.d(gVar2, "connection");
            synchronized (gVar2) {
                if (d(gVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long jO = j - gVar2.o();
                    if (jO > j2) {
                        q qVar = q.a;
                        gVar = gVar2;
                        j2 = jO;
                    } else {
                        q qVar2 = q.a;
                    }
                }
            }
        }
        long j3 = this.a;
        if (j2 < j3 && i <= this.f6621e) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        l.c(gVar);
        synchronized (gVar) {
            if (!gVar.n().isEmpty()) {
                return 0L;
            }
            if (gVar.o() + j2 != j) {
                return 0L;
            }
            gVar.D(true);
            this.d.remove(gVar);
            okhttp3.k0.c.k(gVar.E());
            if (this.d.isEmpty()) {
                this.f6620b.a();
            }
            return 0L;
        }
    }

    public final boolean c(g gVar) {
        l.e(gVar, "connection");
        if (okhttp3.k0.c.g && !Thread.holdsLock(gVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(gVar);
            throw new AssertionError(sb.toString());
        }
        if (!gVar.p() && this.f6621e != 0) {
            okhttp3.k0.f.d.j(this.f6620b, this.c, 0L, 2, null);
            return false;
        }
        gVar.D(true);
        this.d.remove(gVar);
        if (!this.d.isEmpty()) {
            return true;
        }
        this.f6620b.a();
        return true;
    }

    public final void e(g gVar) {
        l.e(gVar, "connection");
        if (!okhttp3.k0.c.g || Thread.holdsLock(gVar)) {
            this.d.add(gVar);
            okhttp3.k0.f.d.j(this.f6620b, this.c, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(gVar);
        throw new AssertionError(sb.toString());
    }
}
