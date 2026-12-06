package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class o<T> extends a1<T> implements n<T>, kotlin.t.j.a.e {
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(o.class, "_decision");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    private final kotlin.t.d<T> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.t.g f6031e;
    private f1 f;

    /* JADX WARN: Multi-variable type inference failed */
    public o(kotlin.t.d<? super T> dVar, int i) {
        super(i);
        this.d = dVar;
        if (r0.a()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        this.f6031e = this.d.getContext();
        this._decision = 0;
        this._state = d.a;
    }

    private final f1 A() {
        z1 z1Var = (z1) getContext().get(z1.Q);
        if (z1Var == null) {
            return null;
        }
        f1 f1VarD = z1.a.d(z1Var, true, false, new s(this), 2, null);
        this.f = f1VarD;
        return f1VarD;
    }

    private final boolean C() {
        return b1.c(this.c) && ((kotlinx.coroutines.internal.i) this.d).p();
    }

    private final l D(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        return lVar instanceof l ? (l) lVar : new w1(lVar);
    }

    private final void E(kotlin.u.c.l<? super Throwable, kotlin.q> lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    private final void H() {
        kotlin.t.d<T> dVar = this.d;
        kotlinx.coroutines.internal.i iVar = dVar instanceof kotlinx.coroutines.internal.i ? (kotlinx.coroutines.internal.i) dVar : null;
        Throwable thT = iVar != null ? iVar.t(this) : null;
        if (thT == null) {
            return;
        }
        r();
        q(thT);
    }

    private final void J(Object obj, int i, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof n2)) {
                if (obj2 instanceof r) {
                    r rVar = (r) obj2;
                    if (rVar.c()) {
                        if (lVar == null) {
                            return;
                        }
                        m(lVar, rVar.a);
                        return;
                    }
                }
                h(obj);
                throw null;
            }
        } while (!h.compareAndSet(this, obj2, L((n2) obj2, obj, i, lVar, null)));
        s();
        t(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void K(o oVar, Object obj, int i, kotlin.u.c.l lVar, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        oVar.J(obj, i, lVar);
    }

    private final Object L(n2 n2Var, Object obj, int i, kotlin.u.c.l<? super Throwable, kotlin.q> lVar, Object obj2) {
        if (obj instanceof b0) {
            if (r0.a()) {
                if (!(obj2 == null)) {
                    throw new AssertionError();
                }
            }
            if (!r0.a()) {
                return obj;
            }
            if (lVar == null) {
                return obj;
            }
            throw new AssertionError();
        }
        if (!b1.b(i) && obj2 == null) {
            return obj;
        }
        if (lVar != null || (((n2Var instanceof l) && !(n2Var instanceof e)) || obj2 != null)) {
            return new a0(obj, n2Var instanceof l ? (l) n2Var : null, lVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean M() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!g.compareAndSet(this, 0, 2));
        return true;
    }

    private final kotlinx.coroutines.internal.e0 N(Object obj, Object obj2, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof n2)) {
                if (!(obj3 instanceof a0) || obj2 == null) {
                    return null;
                }
                a0 a0Var = (a0) obj3;
                if (a0Var.d != obj2) {
                    return null;
                }
                if (!r0.a() || kotlin.u.d.l.a(a0Var.a, obj)) {
                    return p.a;
                }
                throw new AssertionError();
            }
        } while (!h.compareAndSet(this, obj3, L((n2) obj3, obj, this.c, lVar, obj2)));
        s();
        return p.a;
    }

    private final boolean O() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!g.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void h(Object obj) {
        throw new IllegalStateException(kotlin.u.d.l.l("Already resumed, but proposed with update ", obj).toString());
    }

    private final void j(kotlin.u.c.l<? super Throwable, kotlin.q> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            l0.a(getContext(), new CompletionHandlerException(kotlin.u.d.l.l("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    private final boolean p(Throwable th) {
        if (C()) {
            return ((kotlinx.coroutines.internal.i) this.d).r(th);
        }
        return false;
    }

    private final void s() {
        if (C()) {
            return;
        }
        r();
    }

    private final void t(int i) {
        if (M()) {
            return;
        }
        b1.a(this, i);
    }

    private final String x() {
        Object objW = w();
        if (objW instanceof n2) {
            return "Active";
        }
        return objW instanceof r ? "Cancelled" : "Completed";
    }

    public boolean B() {
        return !(w() instanceof n2);
    }

    protected String F() {
        return "CancellableContinuation";
    }

    public final void G(Throwable th) {
        if (p(th)) {
            return;
        }
        q(th);
        s();
    }

    public final boolean I() {
        if (r0.a()) {
            if (!(this.c == 2)) {
                throw new AssertionError();
            }
        }
        if (r0.a()) {
            if (!(this.f != m2.a)) {
                throw new AssertionError();
            }
        }
        Object obj = this._state;
        if (r0.a() && !(!(obj instanceof n2))) {
            throw new AssertionError();
        }
        if ((obj instanceof a0) && ((a0) obj).d != null) {
            r();
            return false;
        }
        this._decision = 0;
        this._state = d.a;
        return true;
    }

    @Override // kotlinx.coroutines.a1
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof n2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof b0) {
                return;
            }
            if (obj2 instanceof a0) {
                a0 a0Var = (a0) obj2;
                if (!(!a0Var.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (h.compareAndSet(this, obj2, a0.b(a0Var, null, null, null, null, th, 15, null))) {
                    a0Var.d(this, th);
                    return;
                }
            } else if (h.compareAndSet(this, obj2, new a0(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.a1
    public final kotlin.t.d<T> b() {
        return this.d;
    }

    @Override // kotlinx.coroutines.a1
    public Throwable c(Object obj) {
        Throwable thC = super.c(obj);
        if (thC == null) {
            return null;
        }
        kotlin.t.d<T> dVarB = b();
        return (r0.d() && (dVarB instanceof kotlin.t.j.a.e)) ? kotlinx.coroutines.internal.d0.j(thC, (kotlin.t.j.a.e) dVarB) : thC;
    }

    @Override // kotlinx.coroutines.n
    public Object d(T t2, Object obj) {
        return N(t2, obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.a1
    public <T> T e(Object obj) {
        return obj instanceof a0 ? (T) ((a0) obj).a : obj;
    }

    @Override // kotlinx.coroutines.a1
    public Object g() {
        return w();
    }

    @Override // kotlin.t.j.a.e
    public kotlin.t.j.a.e getCallerFrame() {
        kotlin.t.d<T> dVar = this.d;
        if (dVar instanceof kotlin.t.j.a.e) {
            return (kotlin.t.j.a.e) dVar;
        }
        return null;
    }

    @Override // kotlin.t.d
    public kotlin.t.g getContext() {
        return this.f6031e;
    }

    @Override // kotlin.t.j.a.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.n
    public void i(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        l lVarD = D(lVar);
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof d)) {
                if (obj instanceof l) {
                    E(lVar, obj);
                    throw null;
                }
                boolean z = obj instanceof b0;
                if (z) {
                    b0 b0Var = (b0) obj;
                    if (!b0Var.b()) {
                        E(lVar, obj);
                        throw null;
                    }
                    if (obj instanceof r) {
                        if (!z) {
                            b0Var = null;
                        }
                        j(lVar, b0Var != null ? b0Var.a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof a0) {
                    a0 a0Var = (a0) obj;
                    if (a0Var.f5867b != null) {
                        E(lVar, obj);
                        throw null;
                    }
                    if (lVarD instanceof e) {
                        return;
                    }
                    if (a0Var.c()) {
                        j(lVar, a0Var.f5868e);
                        return;
                    } else {
                        if (h.compareAndSet(this, obj, a0.b(a0Var, null, lVarD, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (lVarD instanceof e) {
                        return;
                    }
                    if (h.compareAndSet(this, obj, new a0(obj, lVarD, null, null, null, 28, null))) {
                        return;
                    }
                }
            } else if (h.compareAndSet(this, obj, lVarD)) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.n
    public Object k(T t2, Object obj, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        return N(t2, obj, lVar);
    }

    public final void l(l lVar, Throwable th) {
        try {
            lVar.a(th);
        } catch (Throwable th2) {
            l0.a(getContext(), new CompletionHandlerException(kotlin.u.d.l.l("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    public final void m(kotlin.u.c.l<? super Throwable, kotlin.q> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            l0.a(getContext(), new CompletionHandlerException(kotlin.u.d.l.l("Exception in resume onCancellation handler for ", this), th2));
        }
    }

    @Override // kotlinx.coroutines.n
    public void n(i0 i0Var, T t2) {
        kotlin.t.d<T> dVar = this.d;
        kotlinx.coroutines.internal.i iVar = dVar instanceof kotlinx.coroutines.internal.i ? (kotlinx.coroutines.internal.i) dVar : null;
        K(this, t2, (iVar != null ? iVar.d : null) == i0Var ? 4 : this.c, null, 4, null);
    }

    @Override // kotlinx.coroutines.n
    public void o(T t2, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        J(t2, this.c, lVar);
    }

    @Override // kotlinx.coroutines.n
    public boolean q(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof n2)) {
                return false;
            }
            z = obj instanceof l;
        } while (!h.compareAndSet(this, obj, new r(this, th, z)));
        l lVar = z ? (l) obj : null;
        if (lVar != null) {
            l(lVar, th);
        }
        s();
        t(this.c);
        return true;
    }

    public final void r() {
        f1 f1Var = this.f;
        if (f1Var == null) {
            return;
        }
        f1Var.dispose();
        this.f = m2.a;
    }

    @Override // kotlin.t.d
    public void resumeWith(Object obj) {
        K(this, e0.c(obj, this), this.c, null, 4, null);
    }

    public String toString() {
        return F() + '(' + s0.c(this.d) + "){" + x() + "}@" + s0.b(this);
    }

    public Throwable u(z1 z1Var) {
        return z1Var.p();
    }

    public final Object v() {
        z1 z1Var;
        boolean zC = C();
        if (O()) {
            if (this.f == null) {
                A();
            }
            if (zC) {
                H();
            }
            return kotlin.coroutines.intrinsics.c.d();
        }
        if (zC) {
            H();
        }
        Object objW = w();
        if (objW instanceof b0) {
            Throwable th = ((b0) objW).a;
            if (r0.d()) {
                throw kotlinx.coroutines.internal.d0.j(th, this);
            }
            throw th;
        }
        if (!b1.b(this.c) || (z1Var = (z1) getContext().get(z1.Q)) == null || z1Var.a()) {
            return e(objW);
        }
        CancellationException cancellationExceptionP = z1Var.p();
        a(objW, cancellationExceptionP);
        if (r0.d()) {
            throw kotlinx.coroutines.internal.d0.j(cancellationExceptionP, this);
        }
        throw cancellationExceptionP;
    }

    public final Object w() {
        return this._state;
    }

    @Override // kotlinx.coroutines.n
    public void y(Object obj) {
        if (r0.a()) {
            if (!(obj == p.a)) {
                throw new AssertionError();
            }
        }
        t(this.c);
    }

    public void z() {
        f1 f1VarA = A();
        if (f1VarA != null && B()) {
            f1VarA.dispose();
            this.f = m2.a;
        }
    }
}
