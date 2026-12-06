package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.x2;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i<T> extends a1<T> implements kotlin.t.j.a.e, kotlin.t.d<T> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final kotlinx.coroutines.i0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.t.d<T> f6008e;
    public Object f;
    public final Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public i(kotlinx.coroutines.i0 i0Var, kotlin.t.d<? super T> dVar) {
        super(-1);
        this.d = i0Var;
        this.f6008e = dVar;
        this.f = j.a;
        this.g = i0.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final kotlinx.coroutines.o<?> m() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof kotlinx.coroutines.o) {
            return (kotlinx.coroutines.o) obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.a1
    public void a(Object obj, Throwable th) {
        if (obj instanceof kotlinx.coroutines.c0) {
            ((kotlinx.coroutines.c0) obj).f5878b.invoke(th);
        }
    }

    @Override // kotlinx.coroutines.a1
    public kotlin.t.d<T> b() {
        return this;
    }

    @Override // kotlinx.coroutines.a1
    public Object g() {
        Object obj = this.f;
        if (r0.a()) {
            if (!(obj != j.a)) {
                throw new AssertionError();
            }
        }
        this.f = j.a;
        return obj;
    }

    @Override // kotlin.t.j.a.e
    public kotlin.t.j.a.e getCallerFrame() {
        kotlin.t.d<T> dVar = this.f6008e;
        if (dVar instanceof kotlin.t.j.a.e) {
            return (kotlin.t.j.a.e) dVar;
        }
        return null;
    }

    @Override // kotlin.t.d
    public kotlin.t.g getContext() {
        return this.f6008e.getContext();
    }

    @Override // kotlin.t.j.a.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final void h() {
        while (this._reusableCancellableContinuation == j.f6010b) {
        }
    }

    public final kotlinx.coroutines.o<T> j() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = j.f6010b;
                return null;
            }
            if (obj instanceof kotlinx.coroutines.o) {
                if (h.compareAndSet(this, obj, j.f6010b)) {
                    return (kotlinx.coroutines.o) obj;
                }
            } else if (obj != j.f6010b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(kotlin.u.d.l.l("Inconsistent state ", obj).toString());
            }
        }
    }

    public final void l(kotlin.t.g gVar, T t2) {
        this.f = t2;
        this.c = 1;
        this.d.T(gVar, this);
    }

    public final boolean p() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean r(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (kotlin.u.d.l.a(obj, j.f6010b)) {
                if (h.compareAndSet(this, j.f6010b, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (h.compareAndSet(this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // kotlin.t.d
    public void resumeWith(Object obj) {
        kotlin.t.g context = this.f6008e.getContext();
        Object objD = kotlinx.coroutines.e0.d(obj, null, 1, null);
        if (this.d.W(context)) {
            this.f = objD;
            this.c = 0;
            this.d.N(context, this);
            return;
        }
        r0.a();
        j1 j1VarB = x2.a.b();
        if (j1VarB.z0()) {
            this.f = objD;
            this.c = 0;
            j1VarB.m0(this);
            return;
        }
        j1VarB.x0(true);
        try {
            kotlin.t.g context2 = getContext();
            Object objC = i0.c(context2, this.g);
            try {
                this.f6008e.resumeWith(obj);
                kotlin.q qVar = kotlin.q.a;
                i0.a(context2, objC);
                while (j1VarB.J0()) {
                }
            } catch (Throwable th) {
                i0.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2, null);
            } finally {
                j1VarB.a0(true);
            }
        }
    }

    public final void s() {
        h();
        kotlinx.coroutines.o<?> oVarM = m();
        if (oVarM == null) {
            return;
        }
        oVarM.r();
    }

    public final Throwable t(kotlinx.coroutines.n<?> nVar) {
        e0 e0Var;
        do {
            Object obj = this._reusableCancellableContinuation;
            e0Var = j.f6010b;
            if (obj != e0Var) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Inconsistent state ", obj).toString());
                }
                if (h.compareAndSet(this, obj, null)) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } while (!h.compareAndSet(this, e0Var, nVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + s0.c(this.f6008e) + ']';
    }
}
