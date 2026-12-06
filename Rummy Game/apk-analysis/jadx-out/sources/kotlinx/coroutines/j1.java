package kotlinx.coroutines;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j1 extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6023b;
    private boolean c;
    private kotlinx.coroutines.internal.a<a1<?>> d;

    public static /* synthetic */ void i0(j1 j1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        j1Var.a0(z);
    }

    private final long j0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void y0(j1 j1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        j1Var.x0(z);
    }

    public final boolean A0() {
        kotlinx.coroutines.internal.a<a1<?>> aVar = this.d;
        if (aVar == null) {
            return true;
        }
        return aVar.c();
    }

    public long F0() {
        return !J0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean J0() {
        a1<?> a1VarD;
        kotlinx.coroutines.internal.a<a1<?>> aVar = this.d;
        if (aVar == null || (a1VarD = aVar.d()) == null) {
            return false;
        }
        a1VarD.run();
        return true;
    }

    public boolean K0() {
        return false;
    }

    @Override // kotlinx.coroutines.i0
    public final i0 Y(int i) {
        kotlinx.coroutines.internal.p.a(i);
        return this;
    }

    public final void a0(boolean z) {
        long jJ0 = this.f6023b - j0(z);
        this.f6023b = jJ0;
        if (jJ0 > 0) {
            return;
        }
        if (r0.a()) {
            if (!(this.f6023b == 0)) {
                throw new AssertionError();
            }
        }
        if (this.c) {
            shutdown();
        }
    }

    public final void m0(a1<?> a1Var) {
        kotlinx.coroutines.internal.a<a1<?>> aVar = this.d;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a<>();
            this.d = aVar;
        }
        aVar.a(a1Var);
    }

    protected long r0() {
        kotlinx.coroutines.internal.a<a1<?>> aVar = this.d;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public void shutdown() {
    }

    public final void x0(boolean z) {
        this.f6023b += j0(z);
        if (z) {
            return;
        }
        this.c = true;
    }

    public final boolean z0() {
        return this.f6023b >= j0(true);
    }
}
