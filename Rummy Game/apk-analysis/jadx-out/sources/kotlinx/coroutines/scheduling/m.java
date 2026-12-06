package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6049b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask");
    private static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex");
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f6050e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer");
    private final AtomicReferenceArray<g> a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ g b(m mVar, g gVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mVar.a(gVar, z);
    }

    private final g c(g gVar) {
        if (gVar.f6045b.b() == 1) {
            f6050e.incrementAndGet(this);
        }
        if (e() == 127) {
            return gVar;
        }
        int i = this.producerIndex & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, gVar);
        c.incrementAndGet(this);
        return null;
    }

    private final void d(g gVar) {
        if (gVar != null) {
            if (gVar.f6045b.b() == 1) {
                int iDecrementAndGet = f6050e.decrementAndGet(this);
                if (r0.a()) {
                    if (!(iDecrementAndGet >= 0)) {
                        throw new AssertionError();
                    }
                }
            }
        }
    }

    private final g i() {
        g andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (andSet = this.a.getAndSet(i2, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(c cVar) {
        g gVarI = i();
        if (gVarI == null) {
            return false;
        }
        cVar.a(gVarI);
        return true;
    }

    private final long m(m mVar, boolean z) {
        g gVar;
        do {
            gVar = (g) mVar.lastScheduledTask;
            if (gVar == null) {
                return -2L;
            }
            if (z) {
                if (!(gVar.f6045b.b() == 1)) {
                    return -2L;
                }
            }
            long jA = k.f6047e.a() - gVar.a;
            long j = k.a;
            if (jA < j) {
                return j - jA;
            }
        } while (!f6049b.compareAndSet(mVar, gVar, null));
        b(this, gVar, false, 2, null);
        return -1L;
    }

    public final g a(g gVar, boolean z) {
        if (z) {
            return c(gVar);
        }
        g gVar2 = (g) f6049b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return c(gVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(c cVar) {
        g gVar = (g) f6049b.getAndSet(this, null);
        if (gVar != null) {
            cVar.a(gVar);
        }
        while (j(cVar)) {
        }
    }

    public final g h() {
        g gVar = (g) f6049b.getAndSet(this, null);
        return gVar == null ? i() : gVar;
    }

    public final long k(m mVar) {
        if (r0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        int i = mVar.producerIndex;
        AtomicReferenceArray<g> atomicReferenceArray = mVar.a;
        for (int i2 = mVar.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (mVar.blockingTasksInBuffer == 0) {
                break;
            }
            g gVar = atomicReferenceArray.get(i3);
            if (gVar != null) {
                if ((gVar.f6045b.b() == 1) && atomicReferenceArray.compareAndSet(i3, gVar, null)) {
                    f6050e.decrementAndGet(mVar);
                    b(this, gVar, false, 2, null);
                    return -1L;
                }
            }
        }
        return m(mVar, true);
    }

    public final long l(m mVar) {
        if (r0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        g gVarI = mVar.i();
        if (gVarI == null) {
            return m(mVar, false);
        }
        g gVarB = b(this, gVarI, false, 2, null);
        if (!r0.a()) {
            return -1L;
        }
        if (gVarB == null) {
            return -1L;
        }
        throw new AssertionError();
    }
}
