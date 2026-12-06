package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k1 extends l1 implements x0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6024e = AtomicReferenceFieldUpdater.newUpdater(k1.class, Object.class, "_queue");
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(k1.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    private final class a extends c {
        private final n<kotlin.q> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j, n<? super kotlin.q> nVar) {
            super(j);
            this.d = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.n(k1.this, kotlin.q.a);
        }

        @Override // kotlinx.coroutines.k1.c
        public String toString() {
            return kotlin.u.d.l.l(super.toString(), this.d);
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    private static final class b extends c {
        private final Runnable d;

        public b(long j, Runnable runnable) {
            super(j);
            this.d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.run();
        }

        @Override // kotlinx.coroutines.k1.c
        public String toString() {
            return kotlin.u.d.l.l(super.toString(), this.d);
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static abstract class c implements Runnable, Comparable<c>, f1, kotlinx.coroutines.internal.k0 {
        public long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f6026b;
        private int c = -1;

        public c(long j) {
            this.a = j;
        }

        @Override // kotlinx.coroutines.internal.k0
        public void a(kotlinx.coroutines.internal.j0<?> j0Var) {
            if (!(this.f6026b != n1.a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.f6026b = j0Var;
        }

        @Override // kotlinx.coroutines.internal.k0
        public kotlinx.coroutines.internal.j0<?> b() {
            Object obj = this.f6026b;
            if (obj instanceof kotlinx.coroutines.internal.j0) {
                return (kotlinx.coroutines.internal.j0) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.k0
        public void c(int i) {
            this.c = i;
        }

        @Override // kotlinx.coroutines.f1
        public final synchronized void dispose() {
            Object obj = this.f6026b;
            if (obj == n1.a) {
                return;
            }
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                dVar.g(this);
            }
            this.f6026b = n1.a;
        }

        @Override // kotlinx.coroutines.internal.k0
        public int e() {
            return this.c;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j = this.a - cVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final synchronized int g(long j, d dVar, k1 k1Var) {
            if (this.f6026b == n1.a) {
                return 2;
            }
            synchronized (dVar) {
                c cVarB = dVar.b();
                if (k1Var.H()) {
                    return 1;
                }
                if (cVarB == null) {
                    dVar.f6027b = j;
                } else {
                    long j2 = cVarB.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - dVar.f6027b > 0) {
                        dVar.f6027b = j;
                    }
                }
                if (this.a - dVar.f6027b < 0) {
                    this.a = dVar.f6027b;
                }
                dVar.a(this);
                return 0;
            }
        }

        public final boolean h(long j) {
            return j - this.a >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static final class d extends kotlinx.coroutines.internal.j0<c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f6027b;

        public d(long j) {
            this.f6027b = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean H() {
        return this._isCompleted;
    }

    private final void P0() {
        if (r0.a() && !H()) {
            throw new AssertionError();
        }
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (f6024e.compareAndSet(this, null, n1.f6030b)) {
                    return;
                }
            } else {
                if (obj instanceof kotlinx.coroutines.internal.u) {
                    ((kotlinx.coroutines.internal.u) obj).d();
                    return;
                }
                if (obj == n1.f6030b) {
                    return;
                }
                kotlinx.coroutines.internal.u uVar = new kotlinx.coroutines.internal.u(8, true);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                }
                uVar.a((Runnable) obj);
                if (f6024e.compareAndSet(this, obj, uVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable Q0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.u) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                }
                kotlinx.coroutines.internal.u uVar = (kotlinx.coroutines.internal.u) obj;
                Object objJ = uVar.j();
                if (objJ != kotlinx.coroutines.internal.u.h) {
                    return (Runnable) objJ;
                }
                f6024e.compareAndSet(this, obj, uVar.i());
            } else {
                if (obj == n1.f6030b) {
                    return null;
                }
                if (f6024e.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) obj;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                }
            }
        }
    }

    private final boolean S0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (H()) {
                return false;
            }
            if (obj == null) {
                if (f6024e.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.u) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                }
                kotlinx.coroutines.internal.u uVar = (kotlinx.coroutines.internal.u) obj;
                int iA = uVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    f6024e.compareAndSet(this, obj, uVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == n1.f6030b) {
                    return false;
                }
                kotlinx.coroutines.internal.u uVar2 = new kotlinx.coroutines.internal.u(8, true);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                }
                uVar2.a((Runnable) obj);
                uVar2.a(runnable);
                if (f6024e.compareAndSet(this, obj, uVar2)) {
                    return true;
                }
            }
        }
    }

    private final void U0() {
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        Long lValueOf = bVarA == null ? null : Long.valueOf(bVarA.a());
        long jNanoTime = lValueOf == null ? System.nanoTime() : lValueOf.longValue();
        while (true) {
            d dVar = (d) this._delayed;
            c cVarI = dVar == null ? null : dVar.i();
            if (cVarI == null) {
                return;
            } else {
                M0(jNanoTime, cVarI);
            }
        }
    }

    private final int X0(long j, c cVar) {
        if (H()) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            f.compareAndSet(this, null, new d(j));
            Object obj = this._delayed;
            kotlin.u.d.l.c(obj);
            dVar = (d) obj;
        }
        return cVar.g(j, dVar, this);
    }

    private final void Z0(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    private final boolean a1(c cVar) {
        d dVar = (d) this._delayed;
        return (dVar == null ? null : dVar.e()) == cVar;
    }

    @Override // kotlinx.coroutines.j1
    public long F0() {
        c cVarH;
        if (J0()) {
            return 0L;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
            Long lValueOf = bVarA == null ? null : Long.valueOf(bVarA.a());
            long jNanoTime = lValueOf == null ? System.nanoTime() : lValueOf.longValue();
            do {
                synchronized (dVar) {
                    c cVarB = dVar.b();
                    if (cVarB == null) {
                        cVarH = null;
                    } else {
                        c cVar = cVarB;
                        cVarH = cVar.h(jNanoTime) ? S0(cVar) : false ? dVar.h(0) : null;
                    }
                }
            } while (cVarH != null);
        }
        Runnable runnableQ0 = Q0();
        if (runnableQ0 == null) {
            return r0();
        }
        runnableQ0.run();
        return 0L;
    }

    @Override // kotlinx.coroutines.i0
    public final void N(kotlin.t.g gVar, Runnable runnable) {
        R0(runnable);
    }

    public void R0(Runnable runnable) {
        if (S0(runnable)) {
            N0();
        } else {
            t0.g.R0(runnable);
        }
    }

    protected boolean T0() {
        if (!A0()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.u) {
                return ((kotlinx.coroutines.internal.u) obj).g();
            }
            if (obj != n1.f6030b) {
                return false;
            }
        }
        return true;
    }

    protected final void V0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void W0(long j, c cVar) {
        int iX0 = X0(j, cVar);
        if (iX0 == 0) {
            if (a1(cVar)) {
                N0();
            }
        } else if (iX0 == 1) {
            M0(j, cVar);
        } else if (iX0 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    protected final f1 Y0(long j, Runnable runnable) {
        long jC = n1.c(j);
        if (jC >= 4611686018427387903L) {
            return m2.a;
        }
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        Long lValueOf = bVarA == null ? null : Long.valueOf(bVarA.a());
        long jNanoTime = lValueOf == null ? System.nanoTime() : lValueOf.longValue();
        b bVar = new b(jC + jNanoTime, runnable);
        W0(jNanoTime, bVar);
        return bVar;
    }

    @Override // kotlinx.coroutines.x0
    public void g(long j, n<? super kotlin.q> nVar) {
        long jC = n1.c(j);
        if (jC < 4611686018427387903L) {
            kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
            Long lValueOf = bVarA == null ? null : Long.valueOf(bVarA.a());
            long jNanoTime = lValueOf == null ? System.nanoTime() : lValueOf.longValue();
            a aVar = new a(jC + jNanoTime, nVar);
            q.a(nVar, aVar);
            W0(jNanoTime, aVar);
        }
    }

    @Override // kotlinx.coroutines.j1
    protected long r0() {
        if (super.r0() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.u)) {
                return obj == n1.f6030b ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.u) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        c cVarE = dVar == null ? null : dVar.e();
        if (cVarE == null) {
            return Long.MAX_VALUE;
        }
        long j = cVarE.a;
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        Long lValueOf = bVarA != null ? Long.valueOf(bVarA.a()) : null;
        return kotlin.x.i.c(j - (lValueOf == null ? System.nanoTime() : lValueOf.longValue()), 0L);
    }

    @Override // kotlinx.coroutines.j1
    public void shutdown() {
        x2.a.c();
        Z0(true);
        P0();
        while (F0() <= 0) {
        }
        U0();
    }

    @Override // kotlinx.coroutines.x0
    public f1 y(long j, Runnable runnable, kotlin.t.g gVar) {
        return x0.a.a(this, j, runnable, gVar);
    }
}
