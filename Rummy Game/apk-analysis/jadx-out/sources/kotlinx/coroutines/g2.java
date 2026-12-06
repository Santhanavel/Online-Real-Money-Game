package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public class g2 implements z1, v, o2 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(g2.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: compiled from: JobSupport.kt */
    private static final class a<T> extends o<T> {
        private final g2 i;

        public a(kotlin.t.d<? super T> dVar, g2 g2Var) {
            super(dVar, 1);
            this.i = g2Var;
        }

        @Override // kotlinx.coroutines.o
        protected String F() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.o
        public Throwable u(z1 z1Var) {
            Throwable thE;
            Object objG0 = this.i.g0();
            if (!(objG0 instanceof c) || (thE = ((c) objG0).e()) == null) {
                return objG0 instanceof b0 ? ((b0) objG0).a : z1Var.p();
            }
            return thE;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    private static final class b extends f2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final g2 f5995e;
        private final c f;
        private final u g;
        private final Object h;

        public b(g2 g2Var, c cVar, u uVar, Object obj) {
            this.f5995e = g2Var;
            this.f = cVar;
            this.g = uVar;
            this.h = obj;
        }

        @Override // kotlinx.coroutines.d0
        public void C(Throwable th) {
            this.f5995e.W(this.f, this.g, this.h);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
            C(th);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    private static final class c implements u1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;
        private final l2 a;

        public c(l2 l2Var, boolean z, Throwable th) {
            this.a = l2Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return this._exceptionsHolder;
        }

        private final void l(Object obj) {
            this._exceptionsHolder = obj;
        }

        @Override // kotlinx.coroutines.u1
        public boolean a() {
            return e() == null;
        }

        public final void b(Throwable th) {
            Throwable thE = e();
            if (thE == null) {
                m(th);
                return;
            }
            if (th == thE) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                l(th);
                return;
            }
            if (!(objD instanceof Throwable)) {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("State is ", objD).toString());
                }
                ((ArrayList) objD).add(th);
            } else {
                if (th == objD) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objD);
                arrayListC.add(th);
                l(arrayListC);
            }
        }

        public final Throwable e() {
            return (Throwable) this._rootCause;
        }

        public final boolean f() {
            return e() != null;
        }

        @Override // kotlinx.coroutines.u1
        public l2 g() {
            return this.a;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean h() {
            return this._isCompleting;
        }

        public final boolean i() {
            return d() == h2.f6005e;
        }

        public final List<Throwable> j(Throwable th) {
            ArrayList<Throwable> arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("State is ", objD).toString());
                }
                arrayListC = (ArrayList) objD;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListC.add(0, thE);
            }
            if (th != null && !kotlin.u.d.l.a(th, thE)) {
                arrayListC.add(th);
            }
            l(h2.f6005e);
            return arrayListC;
        }

        public final void k(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void m(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + h() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + g() + ']';
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static final class d extends kotlinx.coroutines.internal.s.b {
        final /* synthetic */ g2 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f5996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.internal.s sVar, g2 g2Var, Object obj) {
            super(sVar);
            this.d = g2Var;
            this.f5996e = obj;
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.s sVar) {
            if (this.d.g0() == this.f5996e) {
                return null;
            }
            return kotlinx.coroutines.internal.r.a();
        }
    }

    public g2(boolean z) {
        this._state = z ? h2.g : h2.f;
        this._parentHandle = null;
    }

    private final boolean C(Object obj, l2 l2Var, f2 f2Var) {
        int iB;
        d dVar = new d(f2Var, this, obj);
        do {
            iB = l2Var.t().B(f2Var, l2Var, dVar);
            if (iB == 1) {
                return true;
            }
        } while (iB != 2);
        return false;
    }

    private final int C0(Object obj) {
        if (obj instanceof i1) {
            if (((i1) obj).a()) {
                return 0;
            }
            if (!a.compareAndSet(this, obj, h2.g)) {
                return -1;
            }
            x0();
            return 1;
        }
        if (!(obj instanceof t1)) {
            return 0;
        }
        if (!a.compareAndSet(this, obj, ((t1) obj).g())) {
            return -1;
        }
        x0();
        return 1;
    }

    private final String D0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof u1) {
                return ((u1) obj).a() ? "Active" : "New";
            }
            return obj instanceof b0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.f()) {
            return "Cancelling";
        }
        return cVar.h() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException F0(g2 g2Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return g2Var.E0(th, str);
    }

    private final boolean H0(u1 u1Var, Object obj) throws Throwable {
        if (r0.a()) {
            if (!((u1Var instanceof i1) || (u1Var instanceof f2))) {
                throw new AssertionError();
            }
        }
        if (r0.a() && !(!(obj instanceof b0))) {
            throw new AssertionError();
        }
        if (!a.compareAndSet(this, u1Var, h2.g(obj))) {
            return false;
        }
        v0(null);
        w0(obj);
        V(u1Var, obj);
        return true;
    }

    private final void I(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Throwable thL = !r0.d() ? th : kotlinx.coroutines.internal.d0.l(th);
        for (Throwable thL2 : list) {
            if (r0.d()) {
                thL2 = kotlinx.coroutines.internal.d0.l(thL2);
            }
            if (thL2 != th && thL2 != thL && !(thL2 instanceof CancellationException) && setNewSetFromMap.add(thL2)) {
                kotlin.b.a(th, thL2);
            }
        }
    }

    private final boolean I0(u1 u1Var, Throwable th) throws Throwable {
        if (r0.a() && !(!(u1Var instanceof c))) {
            throw new AssertionError();
        }
        if (r0.a() && !u1Var.a()) {
            throw new AssertionError();
        }
        l2 l2VarE0 = e0(u1Var);
        if (l2VarE0 == null) {
            return false;
        }
        if (!a.compareAndSet(this, u1Var, new c(l2VarE0, false, th))) {
            return false;
        }
        t0(l2VarE0, th);
        return true;
    }

    private final Object J0(Object obj, Object obj2) {
        if (!(obj instanceof u1)) {
            return h2.a;
        }
        if ((!(obj instanceof i1) && !(obj instanceof f2)) || (obj instanceof u) || (obj2 instanceof b0)) {
            return K0((u1) obj, obj2);
        }
        return H0((u1) obj, obj2) ? obj2 : h2.c;
    }

    private final Object K0(u1 u1Var, Object obj) throws Throwable {
        l2 l2VarE0 = e0(u1Var);
        if (l2VarE0 == null) {
            return h2.c;
        }
        c cVar = u1Var instanceof c ? (c) u1Var : null;
        if (cVar == null) {
            cVar = new c(l2VarE0, false, null);
        }
        synchronized (cVar) {
            if (cVar.h()) {
                return h2.a;
            }
            cVar.k(true);
            if (cVar != u1Var && !a.compareAndSet(this, u1Var, cVar)) {
                return h2.c;
            }
            if (r0.a() && !(!cVar.i())) {
                throw new AssertionError();
            }
            boolean zF = cVar.f();
            b0 b0Var = obj instanceof b0 ? (b0) obj : null;
            if (b0Var != null) {
                cVar.b(b0Var.a);
            }
            Throwable thE = true ^ zF ? cVar.e() : null;
            kotlin.q qVar = kotlin.q.a;
            if (thE != null) {
                t0(l2VarE0, thE);
            }
            u uVarZ = Z(u1Var);
            return (uVarZ == null || !L0(cVar, uVarZ, obj)) ? Y(cVar, obj) : h2.f6004b;
        }
    }

    private final boolean L0(c cVar, u uVar, Object obj) {
        while (z1.a.d(uVar.f6051e, false, false, new b(this, cVar, uVar, obj), 1, null) == m2.a) {
            uVar = s0(uVar);
            if (uVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object N(kotlin.t.d<Object> dVar) {
        a aVar = new a(kotlin.coroutines.intrinsics.b.c(dVar), this);
        aVar.z();
        q.a(aVar, x(new q2(aVar)));
        Object objV = aVar.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV;
    }

    private final Object R(Object obj) {
        Object objJ0;
        do {
            Object objG0 = g0();
            if (!(objG0 instanceof u1) || ((objG0 instanceof c) && ((c) objG0).h())) {
                return h2.a;
            }
            objJ0 = J0(objG0, new b0(X(obj), false, 2, null));
        } while (objJ0 == h2.c);
        return objJ0;
    }

    private final boolean S(Throwable th) {
        if (k0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        t tVarF0 = f0();
        if (tVarF0 == null || tVarF0 == m2.a) {
            return z;
        }
        return tVarF0.d(th) || z;
    }

    private final void V(u1 u1Var, Object obj) throws Throwable {
        t tVarF0 = f0();
        if (tVarF0 != null) {
            tVarF0.dispose();
            B0(m2.a);
        }
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        Throwable th = b0Var != null ? b0Var.a : null;
        if (!(u1Var instanceof f2)) {
            l2 l2VarG = u1Var.g();
            if (l2VarG == null) {
                return;
            }
            u0(l2VarG, th);
            return;
        }
        try {
            ((f2) u1Var).C(th);
        } catch (Throwable th2) {
            i0(new CompletionHandlerException("Exception in completion handler " + u1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(c cVar, u uVar, Object obj) {
        if (r0.a()) {
            if (!(g0() == cVar)) {
                throw new AssertionError();
            }
        }
        u uVarS0 = s0(uVar);
        if (uVarS0 == null || !L0(cVar, uVarS0, obj)) {
            K(Y(cVar, obj));
        }
    }

    private final Throwable X(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(T(), null, this) : th;
        }
        if (obj != null) {
            return ((o2) obj).G();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object Y(c cVar, Object obj) throws Throwable {
        boolean zF;
        Throwable thB0;
        boolean z = true;
        if (r0.a()) {
            if (!(g0() == cVar)) {
                throw new AssertionError();
            }
        }
        if (r0.a() && !(!cVar.i())) {
            throw new AssertionError();
        }
        if (r0.a() && !cVar.h()) {
            throw new AssertionError();
        }
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        Throwable th = b0Var == null ? null : b0Var.a;
        synchronized (cVar) {
            zF = cVar.f();
            List<Throwable> listJ = cVar.j(th);
            thB0 = b0(cVar, listJ);
            if (thB0 != null) {
                I(thB0, listJ);
            }
        }
        if (thB0 != null && thB0 != th) {
            obj = new b0(thB0, false, 2, null);
        }
        if (thB0 != null) {
            if (!S(thB0) && !h0(thB0)) {
                z = false;
            }
            if (z) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((b0) obj).b();
            }
        }
        if (!zF) {
            v0(thB0);
        }
        w0(obj);
        boolean zCompareAndSet = a.compareAndSet(this, cVar, h2.g(obj));
        if (r0.a() && !zCompareAndSet) {
            throw new AssertionError();
        }
        V(cVar, obj);
        return obj;
    }

    private final u Z(u1 u1Var) {
        u uVar = u1Var instanceof u ? (u) u1Var : null;
        if (uVar != null) {
            return uVar;
        }
        l2 l2VarG = u1Var.g();
        if (l2VarG == null) {
            return null;
        }
        return s0(l2VarG);
    }

    private final Throwable a0(Object obj) {
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        if (b0Var == null) {
            return null;
        }
        return b0Var.a;
    }

    private final Throwable b0(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.f()) {
                return new JobCancellationException(T(), null, this);
            }
            return null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final l2 e0(u1 u1Var) {
        l2 l2VarG = u1Var.g();
        if (l2VarG != null) {
            return l2VarG;
        }
        if (u1Var instanceof i1) {
            return new l2();
        }
        if (!(u1Var instanceof f2)) {
            throw new IllegalStateException(kotlin.u.d.l.l("State should have list: ", u1Var).toString());
        }
        z0((f2) u1Var);
        return null;
    }

    private final boolean l0() {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof u1)) {
                return false;
            }
        } while (C0(objG0) < 0);
        return true;
    }

    private final Object m0(kotlin.t.d<? super kotlin.q> dVar) {
        o oVar = new o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
        oVar.z();
        q.a(oVar, x(new r2(oVar)));
        Object objV = oVar.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    private final Object n0(Object obj) throws Throwable {
        Throwable thX = null;
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof c) {
                synchronized (objG0) {
                    if (((c) objG0).i()) {
                        return h2.d;
                    }
                    boolean zF = ((c) objG0).f();
                    if (obj != null || !zF) {
                        if (thX == null) {
                            thX = X(obj);
                        }
                        ((c) objG0).b(thX);
                    }
                    Throwable thE = zF ^ true ? ((c) objG0).e() : null;
                    if (thE != null) {
                        t0(((c) objG0).g(), thE);
                    }
                    return h2.a;
                }
            }
            if (!(objG0 instanceof u1)) {
                return h2.d;
            }
            if (thX == null) {
                thX = X(obj);
            }
            u1 u1Var = (u1) objG0;
            if (!u1Var.a()) {
                Object objJ0 = J0(objG0, new b0(thX, false, 2, null));
                if (objJ0 == h2.a) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Cannot happen in ", objG0).toString());
                }
                if (objJ0 != h2.c) {
                    return objJ0;
                }
            } else if (I0(u1Var, thX)) {
                return h2.a;
            }
        }
    }

    private final f2 q0(kotlin.u.c.l<? super Throwable, kotlin.q> lVar, boolean z) {
        f2 y1Var = null;
        if (z) {
            y1Var = lVar instanceof a2 ? (a2) lVar : null;
            if (y1Var == null) {
                y1Var = new x1(lVar);
            }
        } else {
            f2 f2Var = lVar instanceof f2 ? (f2) lVar : null;
            if (f2Var != null) {
                if (r0.a() && !(!(f2Var instanceof a2))) {
                    throw new AssertionError();
                }
                y1Var = f2Var;
            }
            if (y1Var == null) {
                y1Var = new y1(lVar);
            }
        }
        y1Var.E(this);
        return y1Var;
    }

    private final u s0(kotlinx.coroutines.internal.s sVar) {
        while (sVar.w()) {
            sVar = sVar.t();
        }
        while (true) {
            sVar = sVar.s();
            if (!sVar.w()) {
                if (sVar instanceof u) {
                    return (u) sVar;
                }
                if (sVar instanceof l2) {
                    return null;
                }
            }
        }
    }

    private final void t0(l2 l2Var, Throwable th) throws Throwable {
        CompletionHandlerException completionHandlerException;
        v0(th);
        CompletionHandlerException completionHandlerException2 = null;
        for (kotlinx.coroutines.internal.s sVarS = (kotlinx.coroutines.internal.s) l2Var.r(); !kotlin.u.d.l.a(sVarS, l2Var); sVarS = sVarS.s()) {
            if (sVarS instanceof a2) {
                f2 f2Var = (f2) sVarS;
                try {
                    f2Var.C(th);
                } catch (Throwable th2) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        kotlin.b.a(completionHandlerException2, th2);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + f2Var + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException2 != null) {
            i0(completionHandlerException2);
        }
        S(th);
    }

    private final void u0(l2 l2Var, Throwable th) throws Throwable {
        CompletionHandlerException completionHandlerException;
        CompletionHandlerException completionHandlerException2 = null;
        for (kotlinx.coroutines.internal.s sVarS = (kotlinx.coroutines.internal.s) l2Var.r(); !kotlin.u.d.l.a(sVarS, l2Var); sVarS = sVarS.s()) {
            if (sVarS instanceof f2) {
                f2 f2Var = (f2) sVarS;
                try {
                    f2Var.C(th);
                } catch (Throwable th2) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        kotlin.b.a(completionHandlerException2, th2);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + f2Var + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException2 == null) {
            return;
        }
        i0(completionHandlerException2);
    }

    private final void y0(i1 i1Var) {
        l2 l2Var = new l2();
        Object t1Var = l2Var;
        if (!i1Var.a()) {
            t1Var = new t1(l2Var);
        }
        a.compareAndSet(this, i1Var, t1Var);
    }

    private final void z0(f2 f2Var) {
        f2Var.n(new l2());
        a.compareAndSet(this, f2Var, f2Var.s());
    }

    public final void A0(f2 f2Var) {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof f2)) {
                if (!(objG0 instanceof u1) || ((u1) objG0).g() == null) {
                    return;
                }
                f2Var.x();
                return;
            }
            if (objG0 != f2Var) {
                return;
            }
        } while (!a.compareAndSet(this, objG0, h2.g));
    }

    public final void B0(t tVar) {
        this._parentHandle = tVar;
    }

    protected final CancellationException E0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = T();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    @Override // kotlinx.coroutines.o2
    public CancellationException G() {
        Throwable thE;
        Object objG0 = g0();
        if (objG0 instanceof c) {
            thE = ((c) objG0).e();
        } else if (objG0 instanceof b0) {
            thE = ((b0) objG0).a;
        } else {
            if (objG0 instanceof u1) {
                throw new IllegalStateException(kotlin.u.d.l.l("Cannot be cancelling child in this state: ", objG0).toString());
            }
            thE = null;
        }
        CancellationException cancellationException = thE instanceof CancellationException ? (CancellationException) thE : null;
        return cancellationException == null ? new JobCancellationException(kotlin.u.d.l.l("Parent job is ", D0(objG0)), thE, this) : cancellationException;
    }

    public final String G0() {
        return r0() + '{' + D0(g0()) + '}';
    }

    @Override // kotlinx.coroutines.z1
    public final boolean H() {
        return !(g0() instanceof u1);
    }

    protected void K(Object obj) {
    }

    @Override // kotlinx.coroutines.z1
    public final t L(v vVar) {
        return (t) z1.a.d(this, true, false, new u(vVar), 2, null);
    }

    public final Object M(kotlin.t.d<Object> dVar) throws Throwable {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof u1)) {
                if (!(objG0 instanceof b0)) {
                    return h2.h(objG0);
                }
                Throwable th = ((b0) objG0).a;
                if (r0.d() && (dVar instanceof kotlin.t.j.a.e)) {
                    throw kotlinx.coroutines.internal.d0.j(th, (kotlin.t.j.a.e) dVar);
                }
                throw th;
            }
        } while (C0(objG0) < 0);
        return N(dVar);
    }

    public final boolean O(Throwable th) {
        return P(th);
    }

    public final boolean P(Object obj) throws Throwable {
        Object objN0 = h2.a;
        if (d0() && (objN0 = R(obj)) == h2.f6004b) {
            return true;
        }
        if (objN0 == h2.a) {
            objN0 = n0(obj);
        }
        if (objN0 == h2.a || objN0 == h2.f6004b) {
            return true;
        }
        if (objN0 == h2.d) {
            return false;
        }
        K(objN0);
        return true;
    }

    public void Q(Throwable th) throws Throwable {
        P(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String T() {
        return "Job was cancelled";
    }

    public boolean U(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return P(th) && c0();
    }

    @Override // kotlinx.coroutines.z1
    public boolean a() {
        Object objG0 = g0();
        return (objG0 instanceof u1) && ((u1) objG0).a();
    }

    @Override // kotlinx.coroutines.z1, kotlinx.coroutines.channels.s
    public void b(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(T(), null, this);
        }
        Q(cancellationException);
    }

    public boolean c0() {
        return true;
    }

    public boolean d0() {
        return false;
    }

    public final t f0() {
        return (t) this._parentHandle;
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, kotlin.u.c.p<? super R, ? super kotlin.t.g.b, ? extends R> pVar) {
        return (R) z1.a.b(this, r, pVar);
    }

    public final Object g0() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.a0)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.a0) obj).c(this);
        }
    }

    @Override // kotlin.t.g.b, kotlin.t.g
    public <E extends kotlin.t.g.b> E get(kotlin.t.g.c<E> cVar) {
        return (E) z1.a.c(this, cVar);
    }

    @Override // kotlin.t.g.b
    public final kotlin.t.g.c<?> getKey() {
        return z1.Q;
    }

    protected boolean h0(Throwable th) {
        return false;
    }

    public void i0(Throwable th) throws Throwable {
        throw th;
    }

    @Override // kotlinx.coroutines.z1
    public final boolean isCancelled() {
        Object objG0 = g0();
        return (objG0 instanceof b0) || ((objG0 instanceof c) && ((c) objG0).f());
    }

    protected final void j0(z1 z1Var) {
        if (r0.a()) {
            if (!(f0() == null)) {
                throw new AssertionError();
            }
        }
        if (z1Var == null) {
            B0(m2.a);
            return;
        }
        z1Var.start();
        t tVarL = z1Var.L(this);
        B0(tVarL);
        if (H()) {
            tVarL.dispose();
            B0(m2.a);
        }
    }

    protected boolean k0() {
        return false;
    }

    @Override // kotlinx.coroutines.z1
    public final Object l(kotlin.t.d<? super kotlin.q> dVar) {
        if (l0()) {
            Object objM0 = m0(dVar);
            return objM0 == kotlin.coroutines.intrinsics.c.d() ? objM0 : kotlin.q.a;
        }
        c2.f(dVar.getContext());
        return kotlin.q.a;
    }

    @Override // kotlinx.coroutines.z1
    public final f1 m(boolean z, boolean z2, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        f2 f2VarQ0 = q0(lVar, z);
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof i1) {
                i1 i1Var = (i1) objG0;
                if (!i1Var.a()) {
                    y0(i1Var);
                } else if (a.compareAndSet(this, objG0, f2VarQ0)) {
                    return f2VarQ0;
                }
            } else {
                Throwable thE = null;
                if (!(objG0 instanceof u1)) {
                    if (z2) {
                        b0 b0Var = objG0 instanceof b0 ? (b0) objG0 : null;
                        lVar.invoke(b0Var != null ? b0Var.a : null);
                    }
                    return m2.a;
                }
                l2 l2VarG = ((u1) objG0).g();
                if (l2VarG != null) {
                    f1 f1Var = m2.a;
                    if (z && (objG0 instanceof c)) {
                        synchronized (objG0) {
                            thE = ((c) objG0).e();
                            if (thE == null || ((lVar instanceof u) && !((c) objG0).h())) {
                                if (C(objG0, l2VarG, f2VarQ0)) {
                                    if (thE == null) {
                                        return f2VarQ0;
                                    }
                                    f1Var = f2VarQ0;
                                }
                            }
                            kotlin.q qVar = kotlin.q.a;
                        }
                    }
                    if (thE != null) {
                        if (z2) {
                            lVar.invoke(thE);
                        }
                        return f1Var;
                    }
                    if (C(objG0, l2VarG, f2VarQ0)) {
                        return f2VarQ0;
                    }
                } else {
                    if (objG0 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    z0((f2) objG0);
                }
            }
        }
    }

    @Override // kotlin.t.g
    public kotlin.t.g minusKey(kotlin.t.g.c<?> cVar) {
        return z1.a.e(this, cVar);
    }

    public final boolean o0(Object obj) {
        Object objJ0;
        do {
            objJ0 = J0(g0(), obj);
            if (objJ0 == h2.a) {
                return false;
            }
            if (objJ0 == h2.f6004b) {
                return true;
            }
        } while (objJ0 == h2.c);
        K(objJ0);
        return true;
    }

    @Override // kotlinx.coroutines.z1
    public final CancellationException p() {
        Object objG0 = g0();
        if (!(objG0 instanceof c)) {
            if (objG0 instanceof u1) {
                throw new IllegalStateException(kotlin.u.d.l.l("Job is still new or active: ", this).toString());
            }
            return objG0 instanceof b0 ? F0(this, ((b0) objG0).a, null, 1, null) : new JobCancellationException(kotlin.u.d.l.l(s0.a(this), " has completed normally"), null, this);
        }
        Throwable thE = ((c) objG0).e();
        CancellationException cancellationExceptionE0 = thE != null ? E0(thE, kotlin.u.d.l.l(s0.a(this), " is cancelling")) : null;
        if (cancellationExceptionE0 != null) {
            return cancellationExceptionE0;
        }
        throw new IllegalStateException(kotlin.u.d.l.l("Job is still new or active: ", this).toString());
    }

    public final Object p0(Object obj) {
        Object objJ0;
        do {
            objJ0 = J0(g0(), obj);
            if (objJ0 == h2.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, a0(obj));
            }
        } while (objJ0 == h2.c);
        return objJ0;
    }

    @Override // kotlin.t.g
    public kotlin.t.g plus(kotlin.t.g gVar) {
        return z1.a.f(this, gVar);
    }

    public String r0() {
        return s0.a(this);
    }

    @Override // kotlinx.coroutines.z1
    public final boolean start() {
        int iC0;
        do {
            iC0 = C0(g0());
            if (iC0 == 0) {
                return false;
            }
        } while (iC0 != 1);
        return true;
    }

    public String toString() {
        return G0() + '@' + s0.b(this);
    }

    protected void v0(Throwable th) {
    }

    @Override // kotlinx.coroutines.v
    public final void w(o2 o2Var) throws Throwable {
        P(o2Var);
    }

    protected void w0(Object obj) {
    }

    @Override // kotlinx.coroutines.z1
    public final f1 x(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        return m(false, true, lVar);
    }

    protected void x0() {
    }
}
