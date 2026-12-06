package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import kotlin.q;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6038b;
    public final long c;
    volatile /* synthetic */ long controlState;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f6039e;
    public final c f;
    public final AtomicReferenceArray<b> g;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final e0 k = new e0("NOT_IN_STACK");
    private static final /* synthetic */ AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    private static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            iArr[WorkerState.PARKING.ordinal()] = 1;
            iArr[WorkerState.BLOCKING.ordinal()] = 2;
            iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            iArr[WorkerState.DORMANT.ordinal()] = 4;
            iArr[WorkerState.TERMINATED.ordinal()] = 5;
            a = iArr;
        }
    }

    public CoroutineScheduler(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.f6038b = i3;
        this.c = j2;
        this.d = str;
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + this.a + " should be at least 1").toString());
        }
        if (!(this.f6038b >= this.a)) {
            throw new IllegalArgumentException(("Max pool size " + this.f6038b + " should be greater than or equals to core pool size " + this.a).toString());
        }
        if (!(this.f6038b <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + this.f6038b + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(this.c > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + this.c + " must be positive").toString());
        }
        this.f6039e = new c();
        this.f = new c();
        this.parkedWorkersStack = 0L;
        this.g = new AtomicReferenceArray<>(this.f6038b + 1);
        this.controlState = ((long) this.a) << 42;
        this._isTerminated = 0;
    }

    private final g E(b bVar, g gVar, boolean z) {
        if (bVar == null || bVar.f6040b == WorkerState.TERMINATED) {
            return gVar;
        }
        if (gVar.f6045b.b() == 0 && bVar.f6040b == WorkerState.BLOCKING) {
            return gVar;
        }
        bVar.f = true;
        return bVar.a.a(gVar, z);
    }

    private final boolean F(long j2) {
        if (kotlin.x.i.b(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int iB = b();
            if (iB == 1 && this.a > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean G(CoroutineScheduler coroutineScheduler, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = coroutineScheduler.controlState;
        }
        return coroutineScheduler.F(j2);
    }

    private final boolean H() {
        b bVarP;
        do {
            bVarP = p();
            if (bVarP == null) {
                return false;
            }
        } while (!b.h.compareAndSet(bVarP, -1, 0));
        LockSupport.unpark(bVarP);
        return true;
    }

    private final boolean a(g gVar) {
        return gVar.f6045b.b() == 1 ? this.f.a(gVar) : this.f6039e.a(gVar);
    }

    private final int b() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int iB = kotlin.x.i.b(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (iB >= this.a) {
                return 0;
            }
            if (i2 >= this.f6038b) {
                return 0;
            }
            int i3 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i3 > 0 && this.g.get(i3) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            b bVar = new b(i3);
            this.g.set(i3, bVar);
            if (!(i3 == ((int) (2097151 & i.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            bVar.start();
            return iB + 1;
        }
    }

    private final b f() {
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar != null && kotlin.u.d.l.a(CoroutineScheduler.this, this)) {
            return bVar;
        }
        return null;
    }

    public static /* synthetic */ void l(CoroutineScheduler coroutineScheduler, Runnable runnable, h hVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            hVar = k.f;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        coroutineScheduler.g(runnable, hVar, z);
    }

    private final int m(b bVar) {
        Object objH = bVar.h();
        while (objH != k) {
            if (objH == null) {
                return 0;
            }
            b bVar2 = (b) objH;
            int iG = bVar2.g();
            if (iG != 0) {
                return iG;
            }
            objH = bVar2.h();
        }
        return -1;
    }

    private final b p() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            b bVar = this.g.get((int) (2097151 & j2));
            if (bVar == null) {
                return null;
            }
            long j3 = (2097152 + j2) & (-2097152);
            int iM = m(bVar);
            if (iM >= 0 && h.compareAndSet(this, j2, ((long) iM) | j3)) {
                bVar.p(k);
                return bVar;
            }
        }
    }

    private final void z(boolean z) {
        long jAddAndGet = i.addAndGet(this, 2097152L);
        if (z || H() || F(jAddAndGet)) {
            return;
        }
        H();
    }

    public final void D() {
        if (H() || G(this, 0L, 1, null)) {
            return;
        }
        H();
    }

    public final g c(Runnable runnable, h hVar) {
        long jA = k.f6047e.a();
        if (!(runnable instanceof g)) {
            return new j(runnable, jA, hVar);
        }
        g gVar = (g) runnable;
        gVar.a = jA;
        gVar.f6045b = hVar;
        return gVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        y(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        l(this, runnable, null, false, 6, null);
    }

    public final void g(Runnable runnable, h hVar, boolean z) {
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        if (bVarA != null) {
            bVarA.d();
        }
        g gVarC = c(runnable, hVar);
        b bVarF = f();
        g gVarE = E(bVarF, gVarC, z);
        if (gVarE != null && !a(gVarE)) {
            throw new RejectedExecutionException(kotlin.u.d.l.l(this.d, " was terminated"));
        }
        boolean z2 = z && bVarF != null;
        if (gVarC.f6045b.b() != 0) {
            z(z2);
        } else {
            if (z2) {
                return;
            }
            D();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final boolean s(b bVar) {
        long j2;
        long j3;
        int iG;
        if (bVar.h() != k) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            int i2 = (int) (2097151 & j2);
            j3 = (2097152 + j2) & (-2097152);
            iG = bVar.g();
            if (r0.a()) {
                if (!(iG != 0)) {
                    throw new AssertionError();
                }
            }
            bVar.p(this.g.get(i2));
        } while (!h.compareAndSet(this, j2, ((long) iG) | j3));
        return true;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int length = this.g.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < length) {
            int i8 = i7 + 1;
            b bVar = this.g.get(i7);
            if (bVar != null) {
                int iF = bVar.a.f();
                int i9 = a.a[bVar.f6040b.ordinal()];
                if (i9 == 1) {
                    i4++;
                } else if (i9 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iF);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i9 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iF);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i9 == 4) {
                    i5++;
                    if (iF > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iF);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i9 == 5) {
                    i6++;
                }
            }
            i7 = i8;
        }
        long j2 = this.controlState;
        return this.d + '@' + s0.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.f6038b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f6039e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final void w(b bVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iM = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iM == i2) {
                iM = i3 == 0 ? m(bVar) : i3;
            }
            if (iM >= 0 && h.compareAndSet(this, j2, j3 | ((long) iM))) {
                return;
            }
        }
    }

    public final void x(g gVar) {
        kotlinx.coroutines.b bVarA;
        try {
            gVar.run();
            bVarA = kotlinx.coroutines.c.a();
            if (bVarA == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                bVarA = kotlinx.coroutines.c.a();
                if (bVarA == null) {
                    return;
                }
            } catch (Throwable th2) {
                kotlinx.coroutines.b bVarA2 = kotlinx.coroutines.c.a();
                if (bVarA2 != null) {
                    bVarA2.e();
                }
                throw th2;
            }
        }
        bVarA.e();
    }

    public final void y(long j2) throws InterruptedException {
        int i2;
        if (j.compareAndSet(this, 0, 1)) {
            b bVarF = f();
            synchronized (this.g) {
                i2 = (int) (this.controlState & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    int i4 = i3 + 1;
                    b bVar = this.g.get(i3);
                    kotlin.u.d.l.c(bVar);
                    b bVar2 = bVar;
                    if (bVar2 != bVarF) {
                        while (bVar2.isAlive()) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(j2);
                        }
                        WorkerState workerState = bVar2.f6040b;
                        if (r0.a()) {
                            if (!(workerState == WorkerState.TERMINATED)) {
                                throw new AssertionError();
                            }
                        }
                        bVar2.a.g(this.f);
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            this.f.b();
            this.f6039e.b();
            while (true) {
                g gVarF = bVarF == null ? null : bVarF.f(true);
                if (gVarF == null && (gVarF = this.f6039e.d()) == null && (gVarF = this.f.d()) == null) {
                    break;
                } else {
                    x(gVarF);
                }
            }
            if (bVarF != null) {
                bVarF.s(WorkerState.TERMINATED);
            }
            if (r0.a()) {
                if (!(((int) ((this.controlState & 9223367638808264704L) >> 42)) == this.a)) {
                    throw new AssertionError();
                }
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public final class b extends Thread {
        static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");
        public final m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkerState f6040b;
        private long c;
        private long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6041e;
        public boolean f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private b() {
            setDaemon(true);
            this.a = new m();
            this.f6040b = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.k;
            this.f6041e = kotlin.w.c.a.b();
        }

        private final void b(int i) {
            if (i == 0) {
                return;
            }
            CoroutineScheduler.i.addAndGet(CoroutineScheduler.this, -2097152L);
            WorkerState workerState = this.f6040b;
            if (workerState != WorkerState.TERMINATED) {
                if (r0.a()) {
                    if (!(workerState == WorkerState.BLOCKING)) {
                        throw new AssertionError();
                    }
                }
                this.f6040b = WorkerState.DORMANT;
            }
        }

        private final void c(int i) {
            if (i != 0 && s(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.D();
            }
        }

        private final void d(g gVar) {
            int iB = gVar.f6045b.b();
            i(iB);
            c(iB);
            CoroutineScheduler.this.x(gVar);
            b(iB);
        }

        private final g e(boolean z) {
            g gVarM;
            g gVarM2;
            if (z) {
                boolean z2 = k(CoroutineScheduler.this.a * 2) == 0;
                if (z2 && (gVarM2 = m()) != null) {
                    return gVarM2;
                }
                g gVarH = this.a.h();
                if (gVarH != null) {
                    return gVarH;
                }
                if (!z2 && (gVarM = m()) != null) {
                    return gVarM;
                }
            } else {
                g gVarM3 = m();
                if (gVarM3 != null) {
                    return gVarM3;
                }
            }
            return t(false);
        }

        private final void i(int i) {
            this.c = 0L;
            if (this.f6040b == WorkerState.PARKING) {
                if (r0.a()) {
                    if (!(i == 1)) {
                        throw new AssertionError();
                    }
                }
                this.f6040b = WorkerState.BLOCKING;
            }
        }

        private final boolean j() {
            return this.nextParkedWorker != CoroutineScheduler.k;
        }

        private final void l() {
            if (this.c == 0) {
                this.c = System.nanoTime() + CoroutineScheduler.this.c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.c);
            if (System.nanoTime() - this.c >= 0) {
                this.c = 0L;
                u();
            }
        }

        private final g m() {
            if (k(2) == 0) {
                g gVarD = CoroutineScheduler.this.f6039e.d();
                return gVarD == null ? CoroutineScheduler.this.f.d() : gVarD;
            }
            g gVarD2 = CoroutineScheduler.this.f.d();
            return gVarD2 == null ? CoroutineScheduler.this.f6039e.d() : gVarD2;
        }

        private final void n() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.f6040b == WorkerState.TERMINATED) {
                        break loop0;
                    }
                    g gVarF = f(this.f);
                    if (gVarF != null) {
                        this.d = 0L;
                        d(gVarF);
                        break;
                    }
                    this.f = false;
                    if (this.d == 0) {
                        r();
                    } else {
                        if (z) {
                            s(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.d);
                            this.d = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            s(WorkerState.TERMINATED);
        }

        private final boolean q() {
            boolean z;
            if (this.f6040b != WorkerState.CPU_ACQUIRED) {
                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                while (true) {
                    long j = coroutineScheduler.controlState;
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        z = false;
                        break;
                    }
                    if (CoroutineScheduler.i.compareAndSet(coroutineScheduler, j, j - 4398046511104L)) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    return false;
                }
                this.f6040b = WorkerState.CPU_ACQUIRED;
            }
            return true;
        }

        private final void r() {
            if (!j()) {
                CoroutineScheduler.this.s(this);
                return;
            }
            if (r0.a()) {
                if (!(this.a.f() == 0)) {
                    throw new AssertionError();
                }
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !CoroutineScheduler.this.isTerminated() && this.f6040b != WorkerState.TERMINATED) {
                s(WorkerState.PARKING);
                Thread.interrupted();
                l();
            }
        }

        private final g t(boolean z) {
            if (r0.a()) {
                if (!(this.a.f() == 0)) {
                    throw new AssertionError();
                }
            }
            int i = (int) (CoroutineScheduler.this.controlState & 2097151);
            if (i < 2) {
                return null;
            }
            int iK = k(i);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < i) {
                i2++;
                iK++;
                if (iK > i) {
                    iK = 1;
                }
                b bVar = coroutineScheduler.g.get(iK);
                if (bVar != null && bVar != this) {
                    if (r0.a()) {
                        if (!(this.a.f() == 0)) {
                            throw new AssertionError();
                        }
                    }
                    long jK = z ? this.a.k(bVar.a) : this.a.l(bVar.a);
                    if (jK == -1) {
                        return this.a.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        private final void u() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.g) {
                if (coroutineScheduler.isTerminated()) {
                    return;
                }
                if (((int) (coroutineScheduler.controlState & 2097151)) <= coroutineScheduler.a) {
                    return;
                }
                if (h.compareAndSet(this, -1, 1)) {
                    int iG = g();
                    o(0);
                    coroutineScheduler.w(this, iG, 0);
                    int andDecrement = (int) (CoroutineScheduler.i.getAndDecrement(coroutineScheduler) & 2097151);
                    if (andDecrement != iG) {
                        b bVar = coroutineScheduler.g.get(andDecrement);
                        kotlin.u.d.l.c(bVar);
                        b bVar2 = bVar;
                        coroutineScheduler.g.set(iG, bVar2);
                        bVar2.o(iG);
                        coroutineScheduler.w(bVar2, andDecrement, iG);
                    }
                    coroutineScheduler.g.set(andDecrement, null);
                    q qVar = q.a;
                    this.f6040b = WorkerState.TERMINATED;
                }
            }
        }

        public final g f(boolean z) {
            g gVarD;
            if (q()) {
                return e(z);
            }
            if (!z || (gVarD = this.a.h()) == null) {
                gVarD = CoroutineScheduler.this.f.d();
            }
            return gVarD == null ? t(true) : gVarD;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final int k(int i) {
            int i2 = this.f6041e;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.f6041e = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final void o(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.d);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(WorkerState workerState) {
            WorkerState workerState2 = this.f6040b;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.i.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f6040b = workerState;
            }
            return z;
        }

        public b(int i) {
            this();
            o(i);
        }
    }
}
