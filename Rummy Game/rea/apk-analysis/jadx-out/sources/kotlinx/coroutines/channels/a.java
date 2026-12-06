package kotlinx.coroutines.channels;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<E> extends kotlinx.coroutines.channels.c<E> implements kotlinx.coroutines.channels.e<E> {

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractChannel.kt */
    private static class C0331a<E> extends r<E> {
        public final kotlinx.coroutines.n<Object> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f5879e;

        public C0331a(kotlinx.coroutines.n<Object> nVar, int i) {
            this.d = nVar;
            this.f5879e = i;
        }

        @Override // kotlinx.coroutines.channels.r
        public void E(l<?> lVar) {
            if (this.f5879e == 1) {
                kotlinx.coroutines.n<Object> nVar = this.d;
                kotlin.l.a aVar = kotlin.l.a;
                h hVarB = h.b(h.f5887b.a(lVar.d));
                kotlin.l.a(hVarB);
                nVar.resumeWith(hVarB);
                return;
            }
            kotlinx.coroutines.n<Object> nVar2 = this.d;
            kotlin.l.a aVar2 = kotlin.l.a;
            Object objA = kotlin.m.a(lVar.J());
            kotlin.l.a(objA);
            nVar2.resumeWith(objA);
        }

        public final Object F(E e2) {
            if (this.f5879e != 1) {
                return e2;
            }
            h.f5887b.c(e2);
            return h.b(e2);
        }

        @Override // kotlinx.coroutines.channels.t
        public void h(E e2) {
            this.d.y(kotlinx.coroutines.p.a);
        }

        @Override // kotlinx.coroutines.channels.t
        public e0 i(E e2, kotlinx.coroutines.internal.s.c cVar) {
            Object objK = this.d.k(F(e2), cVar == null ? null : cVar.a, D(e2));
            if (objK == null) {
                return null;
            }
            if (r0.a()) {
                if (!(objK == kotlinx.coroutines.p.a)) {
                    throw new AssertionError();
                }
            }
            if (cVar == null) {
                return kotlinx.coroutines.p.a;
            }
            cVar.d();
            throw null;
        }

        @Override // kotlinx.coroutines.internal.s
        public String toString() {
            return "ReceiveElement@" + s0.b(this) + "[receiveMode=" + this.f5879e + ']';
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    private static final class b<E> extends C0331a<E> {
        public final kotlin.u.c.l<E, kotlin.q> f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(kotlinx.coroutines.n<Object> nVar, int i, kotlin.u.c.l<? super E, kotlin.q> lVar) {
            super(nVar, i);
            this.f = lVar;
        }

        @Override // kotlinx.coroutines.channels.r
        public kotlin.u.c.l<Throwable, kotlin.q> D(E e2) {
            return z.a(this.f, e2, this.d.getContext());
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    private final class c extends kotlinx.coroutines.e {
        private final r<?> a;

        public c(r<?> rVar) {
            this.a = rVar;
        }

        @Override // kotlinx.coroutines.m
        public void a(Throwable th) {
            if (this.a.x()) {
                a.this.O();
            }
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
            a(th);
            return kotlin.q.a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.a + ']';
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static final class d extends kotlinx.coroutines.internal.s.b {
        final /* synthetic */ a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.internal.s sVar, a aVar) {
            super(sVar);
            this.d = aVar;
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.s sVar) {
            if (this.d.K()) {
                return null;
            }
            return kotlinx.coroutines.internal.r.a();
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.channels.AbstractChannel", f = "AbstractChannel.kt", l = {633}, m = "receiveCatching-JP2dKIU")
    static final class e extends kotlin.t.j.a.d {
        /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<E> f5881b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a<E> aVar, kotlin.t.d<? super e> dVar) {
            super(dVar);
            this.f5881b = aVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            Object objG = this.f5881b.g(this);
            return objG == kotlin.coroutines.intrinsics.c.d() ? objG : h.b(objG);
        }
    }

    public a(kotlin.u.c.l<? super E, kotlin.q> lVar) {
        super(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H(r<? super E> rVar) {
        boolean zI = I(rVar);
        if (zI) {
            P();
        }
        return zI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <R> Object R(int i, kotlin.t.d<? super R> dVar) {
        kotlinx.coroutines.o oVarB = kotlinx.coroutines.q.b(kotlin.coroutines.intrinsics.b.c(dVar));
        C0331a c0331a = this.a == null ? new C0331a(oVarB, i) : new b(oVarB, i, this.a);
        while (true) {
            if (H(c0331a)) {
                S(oVarB, c0331a);
                break;
            }
            Object objQ = Q();
            if (objQ instanceof l) {
                c0331a.E((l) objQ);
                break;
            }
            if (objQ != kotlinx.coroutines.channels.b.d) {
                oVarB.o(c0331a.F(objQ), c0331a.D(objQ));
                break;
            }
        }
        Object objV = oVarB.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(kotlinx.coroutines.n<?> nVar, r<?> rVar) {
        nVar.i(new c(rVar));
    }

    @Override // kotlinx.coroutines.channels.c
    protected t<E> C() {
        t<E> tVarC = super.C();
        if (tVarC != null && !(tVarC instanceof l)) {
            O();
        }
        return tVarC;
    }

    public final boolean G(Throwable th) {
        boolean zH = h(th);
        M(zH);
        return zH;
    }

    protected boolean I(r<? super E> rVar) {
        int iB;
        kotlinx.coroutines.internal.s sVarT;
        if (!J()) {
            kotlinx.coroutines.internal.s sVarL = l();
            d dVar = new d(rVar, this);
            do {
                kotlinx.coroutines.internal.s sVarT2 = sVarL.t();
                if (!(!(sVarT2 instanceof v))) {
                    return false;
                }
                iB = sVarT2.B(rVar, sVarL, dVar);
                if (iB != 1) {
                }
            } while (iB != 2);
            return false;
        }
        kotlinx.coroutines.internal.s sVarL2 = l();
        do {
            sVarT = sVarL2.t();
            if (!(!(sVarT instanceof v))) {
                return false;
            }
        } while (!sVarT.m(rVar, sVarL2));
        return true;
    }

    protected abstract boolean J();

    protected abstract boolean K();

    public boolean L() {
        return j() != null && K();
    }

    protected void M(boolean z) {
        l<?> lVarK = k();
        if (lVarK == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objB = kotlinx.coroutines.internal.n.b(null, 1, null);
        while (true) {
            kotlinx.coroutines.internal.s sVarT = lVarK.t();
            if (sVarT instanceof kotlinx.coroutines.internal.q) {
                N(objB, lVarK);
                return;
            } else {
                if (r0.a() && !(sVarT instanceof v)) {
                    throw new AssertionError();
                }
                if (sVarT.x()) {
                    objB = kotlinx.coroutines.internal.n.c(objB, (v) sVarT);
                } else {
                    sVarT.u();
                }
            }
        }
    }

    protected void N(Object obj, l<?> lVar) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((v) obj).E(lVar);
            return;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ((v) arrayList.get(size)).E(lVar);
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    protected void O() {
    }

    protected void P() {
    }

    protected Object Q() {
        while (true) {
            v vVarD = D();
            if (vVarD == null) {
                return kotlinx.coroutines.channels.b.d;
            }
            e0 e0VarF = vVarD.F(null);
            if (e0VarF != null) {
                if (r0.a()) {
                    if (!(e0VarF == kotlinx.coroutines.p.a)) {
                        throw new AssertionError();
                    }
                }
                vVarD.C();
                return vVarD.D();
            }
            vVarD.G();
        }
    }

    @Override // kotlinx.coroutines.channels.s
    public final void b(CancellationException cancellationException) {
        if (L()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(kotlin.u.d.l.l(s0.a(this), " was cancelled"));
        }
        G(cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.s
    public final Object e() {
        Object objQ = Q();
        if (objQ == kotlinx.coroutines.channels.b.d) {
            return h.f5887b.b();
        }
        if (objQ instanceof l) {
            return h.f5887b.a(((l) objQ).d);
        }
        h.f5887b.c(objQ);
        return objQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.s
    public final Object g(kotlin.t.d<? super h<? extends E>> dVar) throws Throwable {
        e eVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i = eVar.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                eVar.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                eVar = new e(this, dVar);
            }
        } else {
            eVar = new e(this, dVar);
        }
        Object objR = eVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = eVar.c;
        if (i2 == 0) {
            kotlin.m.b(objR);
            Object objQ = Q();
            if (objQ != kotlinx.coroutines.channels.b.d) {
                if (objQ instanceof l) {
                    return h.f5887b.a(((l) objQ).d);
                }
                h.f5887b.c(objQ);
                return objQ;
            }
            eVar.c = 1;
            objR = R(1, eVar);
            if (objR == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(objR);
        }
        return ((h) objR).k();
    }
}
