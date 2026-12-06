package f2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SegmentPool.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class y {
    private static final int a = 65536;
    private static final int c;
    private static final AtomicReference<x>[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f5627e = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x f5626b = new x(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        c = iHighestOneBit;
        AtomicReference<x>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        d = atomicReferenceArr;
    }

    private y() {
    }

    private final AtomicReference<x> a() {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
        return d[(int) (threadCurrentThread.getId() & (((long) c) - 1))];
    }

    public static final void b(x xVar) {
        AtomicReference<x> atomicReferenceA;
        x xVar2;
        kotlin.u.d.l.e(xVar, "segment");
        if (!(xVar.f == null && xVar.g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (xVar.d || (xVar2 = (atomicReferenceA = f5627e.a()).get()) == f5626b) {
            return;
        }
        int i = xVar2 != null ? xVar2.c : 0;
        if (i >= a) {
            return;
        }
        xVar.f = xVar2;
        xVar.f5624b = 0;
        xVar.c = i + 8192;
        if (atomicReferenceA.compareAndSet(xVar2, xVar)) {
            return;
        }
        xVar.f = null;
    }

    public static final x c() {
        AtomicReference<x> atomicReferenceA = f5627e.a();
        x andSet = atomicReferenceA.getAndSet(f5626b);
        if (andSet == f5626b) {
            return new x();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new x();
        }
        atomicReferenceA.set(andSet.f);
        andSet.f = null;
        andSet.c = 0;
        return andSet;
    }
}
