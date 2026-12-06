package kotlinx.coroutines.internal;

import kotlinx.coroutines.f1;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends kotlinx.coroutines.i0 implements Runnable, x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.i0 f6014b;
    private final int c;
    private final /* synthetic */ x0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t<Runnable> f6015e;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public o(kotlinx.coroutines.i0 i0Var, int i) {
        this.f6014b = i0Var;
        this.c = i;
        x0 x0Var = i0Var instanceof x0 ? (x0) i0Var : null;
        this.d = x0Var == null ? u0.a() : x0Var;
        this.f6015e = new t<>(false);
    }

    private final boolean a0(Runnable runnable) {
        this.f6015e.a(runnable);
        return this.runningWorkers >= this.c;
    }

    private final boolean i0() {
        synchronized (this) {
            if (this.runningWorkers >= this.c) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        if (!a0(runnable) && i0()) {
            this.f6014b.N(this, this);
        }
    }

    @Override // kotlinx.coroutines.i0
    public void T(kotlin.t.g gVar, Runnable runnable) {
        if (!a0(runnable) && i0()) {
            this.f6014b.T(this, this);
        }
    }

    @Override // kotlinx.coroutines.i0
    public kotlinx.coroutines.i0 Y(int i) {
        p.a(i);
        return i >= this.c ? this : super.Y(i);
    }

    @Override // kotlinx.coroutines.x0
    public void g(long j, kotlinx.coroutines.n<? super kotlin.q> nVar) {
        this.d.g(j, nVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            int i = 0;
            while (true) {
                Runnable runnableD = this.f6015e.d();
                if (runnableD != null) {
                    try {
                        runnableD.run();
                    } catch (Throwable th) {
                        kotlinx.coroutines.l0.a(kotlin.t.h.a, th);
                    }
                    i++;
                    if (i >= 16 && this.f6014b.W(this)) {
                        this.f6014b.N(this, this);
                        return;
                    }
                }
            }
            synchronized (this) {
                this.runningWorkers--;
                if (this.f6015e.c() == 0) {
                    return;
                }
                this.runningWorkers++;
                kotlin.q qVar = kotlin.q.a;
            }
        }
    }

    @Override // kotlinx.coroutines.x0
    public f1 y(long j, Runnable runnable, kotlin.t.g gVar) {
        return this.d.y(j, runnable, gVar);
    }
}
