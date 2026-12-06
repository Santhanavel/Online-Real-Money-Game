package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z0<T> extends kotlinx.coroutines.internal.c0<T> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(z0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public z0(kotlin.t.g gVar, kotlin.t.d<? super T> dVar) {
        super(gVar, dVar);
        this._decision = 0;
    }

    private final boolean S0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!d.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean T0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!d.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // kotlinx.coroutines.internal.c0, kotlinx.coroutines.g2
    protected void K(Object obj) {
        M0(obj);
    }

    @Override // kotlinx.coroutines.internal.c0, kotlinx.coroutines.a
    protected void M0(Object obj) {
        if (S0()) {
            return;
        }
        kotlinx.coroutines.internal.j.c(kotlin.coroutines.intrinsics.b.c(this.c), e0.a(obj, this.c), null, 2, null);
    }

    public final Object R0() {
        if (T0()) {
            return kotlin.coroutines.intrinsics.c.d();
        }
        Object objH = h2.h(g0());
        if (objH instanceof b0) {
            throw ((b0) objH).a;
        }
        return objH;
    }
}
