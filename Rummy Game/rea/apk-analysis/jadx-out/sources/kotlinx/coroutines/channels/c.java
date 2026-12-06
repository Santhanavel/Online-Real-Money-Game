package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.u.d.b0;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<E> implements w<E> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "onCloseHandler");
    protected final kotlin.u.c.l<E, kotlin.q> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.internal.q f5884b = new kotlinx.coroutines.internal.q();
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* JADX INFO: compiled from: AbstractChannel.kt */
    public static final class a<E> extends v {
        public final E d;

        public a(E e2) {
            this.d = e2;
        }

        @Override // kotlinx.coroutines.channels.v
        public void C() {
        }

        @Override // kotlinx.coroutines.channels.v
        public Object D() {
            return this.d;
        }

        @Override // kotlinx.coroutines.channels.v
        public void E(l<?> lVar) {
            if (r0.a()) {
                throw new AssertionError();
            }
        }

        @Override // kotlinx.coroutines.channels.v
        public e0 F(kotlinx.coroutines.internal.s.c cVar) {
            e0 e0Var = kotlinx.coroutines.p.a;
            if (cVar == null) {
                return e0Var;
            }
            cVar.d();
            throw null;
        }

        @Override // kotlinx.coroutines.internal.s
        public String toString() {
            return "SendBuffered@" + s0.b(this) + '(' + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static final class b extends kotlinx.coroutines.internal.s.b {
        final /* synthetic */ c d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(kotlinx.coroutines.internal.s sVar, c cVar) {
            super(sVar);
            this.d = cVar;
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.s sVar) {
            if (this.d.w()) {
                return null;
            }
            return kotlinx.coroutines.internal.r.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(kotlin.u.c.l<? super E, kotlin.q> lVar) {
        this.a = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[EDGE_INSN: B:31:0x0069->B:32:0x006e BREAK  A[LOOP:0: B:3:0x0008->B:47:?]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:3:0x0008->B:47:?, LOOP_END, SYNTHETIC] */
    private final Object B(E e2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objY;
        kotlinx.coroutines.o oVarB = kotlinx.coroutines.q.b(kotlin.coroutines.intrinsics.b.c(dVar));
        while (true) {
            if (x()) {
                v xVar = this.a == null ? new x(e2, oVarB) : new y(e2, oVarB, this.a);
                Object objF = f(xVar);
                if (objF == null) {
                    kotlinx.coroutines.q.c(oVarB, xVar);
                    break;
                }
                if (objF instanceof l) {
                    p(oVarB, e2, (l) objF);
                    break;
                }
                if (objF != kotlinx.coroutines.channels.b.f5883e && !(objF instanceof r)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("enqueueSend returned ", objF).toString());
                }
                objY = y(e2);
                if (objY == kotlinx.coroutines.channels.b.f5882b) {
                    kotlin.l.a aVar = kotlin.l.a;
                    kotlin.q qVar = kotlin.q.a;
                    kotlin.l.a(qVar);
                    oVarB.resumeWith(qVar);
                    break;
                }
                if (objY == kotlinx.coroutines.channels.b.c) {
                    if (objY instanceof l) {
                        throw new IllegalStateException(kotlin.u.d.l.l("offerInternal returned ", objY).toString());
                    }
                    p(oVarB, e2, (l) objY);
                    break;
                }
            } else {
                objY = y(e2);
                if (objY == kotlinx.coroutines.channels.b.f5882b) {
                    kotlin.l.a aVar2 = kotlin.l.a;
                    kotlin.q qVar2 = kotlin.q.a;
                    kotlin.l.a(qVar2);
                    oVarB.resumeWith(qVar2);
                    break;
                }
                if (objY == kotlinx.coroutines.channels.b.c) {
                    if (objY instanceof l) {
                        throw new IllegalStateException(kotlin.u.d.l.l("offerInternal returned ", objY).toString());
                    }
                    p(oVarB, e2, (l) objY);
                    break;
                }
            }
        }
        Object objV = oVarB.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    private final int d() {
        kotlinx.coroutines.internal.q qVar = this.f5884b;
        int i = 0;
        for (kotlinx.coroutines.internal.s sVarS = (kotlinx.coroutines.internal.s) qVar.r(); !kotlin.u.d.l.a(sVarS, qVar); sVarS = sVarS.s()) {
            if (sVarS instanceof kotlinx.coroutines.internal.s) {
                i++;
            }
        }
        return i;
    }

    private final String m() {
        String strL;
        kotlinx.coroutines.internal.s sVarS = this.f5884b.s();
        if (sVarS == this.f5884b) {
            return "EmptyQueue";
        }
        if (sVarS instanceof l) {
            strL = sVarS.toString();
        } else if (sVarS instanceof r) {
            strL = "ReceiveQueued";
        } else {
            strL = sVarS instanceof v ? "SendQueued" : kotlin.u.d.l.l("UNEXPECTED:", sVarS);
        }
        kotlinx.coroutines.internal.s sVarT = this.f5884b.t();
        if (sVarT == sVarS) {
            return strL;
        }
        String str = strL + ",queueSize=" + d();
        if (!(sVarT instanceof l)) {
            return str;
        }
        return str + ",closedForSend=" + sVarT;
    }

    private final void n(l<?> lVar) {
        Object objB = kotlinx.coroutines.internal.n.b(null, 1, null);
        while (true) {
            kotlinx.coroutines.internal.s sVarT = lVar.t();
            r rVar = sVarT instanceof r ? (r) sVarT : null;
            if (rVar == null) {
                break;
            } else if (rVar.x()) {
                objB = kotlinx.coroutines.internal.n.c(objB, rVar);
            } else {
                rVar.u();
            }
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                ((r) objB).E(lVar);
            } else {
                if (objB == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                }
                ArrayList arrayList = (ArrayList) objB;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        ((r) arrayList.get(size)).E(lVar);
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                }
            }
        }
        z(lVar);
    }

    private final Throwable o(l<?> lVar) {
        n(lVar);
        return lVar.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(kotlin.t.d<?> dVar, E e2, l<?> lVar) {
        UndeliveredElementException undeliveredElementExceptionD;
        n(lVar);
        Throwable thK = lVar.K();
        kotlin.u.c.l<E, kotlin.q> lVar2 = this.a;
        if (lVar2 == null || (undeliveredElementExceptionD = z.d(lVar2, e2, null, 2, null)) == null) {
            kotlin.l.a aVar = kotlin.l.a;
            Object objA = kotlin.m.a(thK);
            kotlin.l.a(objA);
            dVar.resumeWith(objA);
            return;
        }
        kotlin.b.a(undeliveredElementExceptionD, thK);
        kotlin.l.a aVar2 = kotlin.l.a;
        Object objA2 = kotlin.m.a(undeliveredElementExceptionD);
        kotlin.l.a(objA2);
        dVar.resumeWith(objA2);
    }

    private final void q(Throwable th) {
        e0 e0Var;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (e0Var = kotlinx.coroutines.channels.b.f) || !c.compareAndSet(this, obj, e0Var)) {
            return;
        }
        b0.c(obj, 1);
        ((kotlin.u.c.l) obj).invoke(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean x() {
        return !(this.f5884b.s() instanceof t) && w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final t<?> A(E e2) {
        kotlinx.coroutines.internal.s sVarT;
        kotlinx.coroutines.internal.q qVar = this.f5884b;
        a aVar = new a(e2);
        do {
            sVarT = qVar.t();
            if (sVarT instanceof t) {
                return (t) sVarT;
            }
        } while (!sVarT.m(aVar, qVar));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.s] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    protected t<E> C() {
        ?? r1;
        kotlinx.coroutines.internal.s sVarZ;
        kotlinx.coroutines.internal.q qVar = this.f5884b;
        while (true) {
            r1 = (kotlinx.coroutines.internal.s) qVar.r();
            if (r1 == qVar || !(r1 instanceof t)) {
                break;
            }
            if ((!(((t) r1) instanceof l) || r1.w()) && (sVarZ = r1.z()) != null) {
                sVarZ.v();
            }
            return (t) r1;
        }
        r1 = 0;
        return (t) r1;
    }

    protected final v D() {
        kotlinx.coroutines.internal.s sVar;
        kotlinx.coroutines.internal.s sVarZ;
        kotlinx.coroutines.internal.q qVar = this.f5884b;
        while (true) {
            sVar = (kotlinx.coroutines.internal.s) qVar.r();
            if (sVar == qVar || !(sVar instanceof v)) {
                break;
            }
            if ((!(((v) sVar) instanceof l) || sVar.w()) && (sVarZ = sVar.z()) != null) {
                sVarZ.v();
            }
            return (v) sVar;
        }
        sVar = null;
        return (v) sVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x0039 A[ORIG_RETURN, RETURN] */
    protected Object f(v vVar) {
        int iB;
        boolean z;
        kotlinx.coroutines.internal.s sVarT;
        if (s()) {
            kotlinx.coroutines.internal.s sVar = this.f5884b;
            do {
                sVarT = sVar.t();
                if (sVarT instanceof t) {
                    return sVarT;
                }
            } while (!sVarT.m(vVar, sVar));
            return null;
        }
        kotlinx.coroutines.internal.s sVar2 = this.f5884b;
        b bVar = new b(vVar, this);
        do {
            kotlinx.coroutines.internal.s sVarT2 = sVar2.t();
            if (sVarT2 instanceof t) {
                return sVarT2;
            }
            iB = sVarT2.B(vVar, sVar2, bVar);
            z = true;
            if (iB != 1) {
            }
            if (z) {
                return null;
            }
            return kotlinx.coroutines.channels.b.f5883e;
        } while (iB != 2);
        z = false;
        if (z) {
            return kotlinx.coroutines.channels.b.f5883e;
        }
        return null;
    }

    @Override // kotlinx.coroutines.channels.w
    public boolean h(Throwable th) {
        kotlinx.coroutines.internal.s sVarT;
        boolean z;
        l<?> lVar = new l<>(th);
        kotlinx.coroutines.internal.s sVar = this.f5884b;
        do {
            sVarT = sVar.t();
            z = true;
            if (!(!(sVarT instanceof l))) {
                z = false;
                break;
            }
        } while (!sVarT.m(lVar, sVar));
        if (!z) {
            lVar = (l) this.f5884b.t();
        }
        n(lVar);
        if (z) {
            q(th);
        }
        return z;
    }

    protected String i() {
        return "";
    }

    protected final l<?> j() {
        kotlinx.coroutines.internal.s sVarS = this.f5884b.s();
        l<?> lVar = sVarS instanceof l ? (l) sVarS : null;
        if (lVar == null) {
            return null;
        }
        n(lVar);
        return lVar;
    }

    protected final l<?> k() {
        kotlinx.coroutines.internal.s sVarT = this.f5884b.t();
        l<?> lVar = sVarT instanceof l ? (l) sVarT : null;
        if (lVar == null) {
            return null;
        }
        n(lVar);
        return lVar;
    }

    protected final kotlinx.coroutines.internal.q l() {
        return this.f5884b;
    }

    @Override // kotlinx.coroutines.channels.w
    public void r(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        if (!c.compareAndSet(this, null, lVar)) {
            Object obj = this.onCloseHandler;
            if (obj != kotlinx.coroutines.channels.b.f) {
                throw new IllegalStateException(kotlin.u.d.l.l("Another handler was already registered: ", obj));
            }
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        l<?> lVarK = k();
        if (lVarK == null || !c.compareAndSet(this, lVar, kotlinx.coroutines.channels.b.f)) {
            return;
        }
        lVar.invoke(lVarK.d);
    }

    protected abstract boolean s();

    @Override // kotlinx.coroutines.channels.w
    public final Object t(E e2) {
        Object objY = y(e2);
        if (objY == kotlinx.coroutines.channels.b.f5882b) {
            h.b bVar = h.f5887b;
            kotlin.q qVar = kotlin.q.a;
            bVar.c(qVar);
            return qVar;
        }
        if (objY == kotlinx.coroutines.channels.b.c) {
            l<?> lVarK = k();
            return lVarK == null ? h.f5887b.b() : h.f5887b.a(o(lVarK));
        }
        if (objY instanceof l) {
            return h.f5887b.a(o((l) objY));
        }
        throw new IllegalStateException(kotlin.u.d.l.l("trySend returned ", objY).toString());
    }

    public String toString() {
        return s0.a(this) + '@' + s0.b(this) + '{' + m() + '}' + i();
    }

    @Override // kotlinx.coroutines.channels.w
    public final Object u(E e2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objB;
        return (y(e2) != kotlinx.coroutines.channels.b.f5882b && (objB = B(e2, dVar)) == kotlin.coroutines.intrinsics.c.d()) ? objB : kotlin.q.a;
    }

    @Override // kotlinx.coroutines.channels.w
    public final boolean v() {
        return k() != null;
    }

    protected abstract boolean w();

    protected Object y(E e2) {
        t<E> tVarC;
        e0 e0VarI;
        do {
            tVarC = C();
            if (tVarC == null) {
                return kotlinx.coroutines.channels.b.c;
            }
            e0VarI = tVarC.i(e2, null);
        } while (e0VarI == null);
        if (r0.a()) {
            if (!(e0VarI == kotlinx.coroutines.p.a)) {
                throw new AssertionError();
            }
        }
        tVarC.h(e2);
        return tVarC.b();
    }

    protected void z(kotlinx.coroutines.internal.s sVar) {
    }
}
