package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.NoSuchElementException;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    public static final class a<T> implements f<T> {
        final /* synthetic */ kotlin.u.c.p a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.d.x f5968b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Limit.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {143}, m = "emit")
        public static final class C0342a extends kotlin.t.j.a.d {
            Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f5969b;
            int c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f5970e;

            public C0342a(kotlin.t.d dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.f5969b = obj;
                this.c |= RecyclerView.UNDEFINED_DURATION;
                return a.this.b(null, this);
            }
        }

        public a(kotlin.u.c.p pVar, kotlin.u.d.x xVar) {
            this.a = pVar;
            this.f5968b = xVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            C0342a c0342a;
            a<T> aVar;
            if (dVar instanceof C0342a) {
                c0342a = (C0342a) dVar;
                int i = c0342a.c;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    c0342a.c = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    c0342a = new C0342a(dVar);
                }
            } else {
                c0342a = new C0342a(dVar);
            }
            Object objL = c0342a.f5969b;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = c0342a.c;
            boolean z = true;
            if (i2 == 0) {
                kotlin.m.b(objL);
                kotlin.u.c.p pVar = this.a;
                c0342a.a = this;
                c0342a.f5970e = t2;
                c0342a.c = 1;
                kotlin.u.d.k.a(6);
                objL = pVar.l(t2, c0342a);
                kotlin.u.d.k.a(7);
                if (objL == objD) {
                    return objD;
                }
                aVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t2 = (T) c0342a.f5970e;
                aVar = (a) c0342a.a;
                kotlin.m.b(objL);
            }
            if (((Boolean) objL).booleanValue()) {
                aVar.f5968b.a = t2;
                z = false;
            }
            if (z) {
                return kotlin.q.a;
            }
            throw new AbortFlowException(aVar);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {183}, m = "first")
    static final class b<T> extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5971b;
        Object c;
        /* synthetic */ Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5972e;

        b(kotlin.t.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f5972e |= RecyclerView.UNDEFINED_DURATION;
            return g.l(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object a(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar, kotlin.t.d<? super T> dVar) throws Throwable {
        b bVar;
        kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar2;
        kotlin.u.d.x xVar;
        AbortFlowException e2;
        f<? super Object> fVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i = bVar.f5972e;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                bVar.f5972e = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = bVar.f5972e;
        if (i2 == 0) {
            kotlin.m.b(obj);
            kotlin.u.d.x xVar2 = new kotlin.u.d.x();
            xVar2.a = (T) kotlinx.coroutines.flow.internal.r.a;
            f<? super Object> aVar = new a<>(pVar, xVar2);
            try {
                bVar.a = pVar;
                bVar.f5971b = xVar2;
                bVar.c = aVar;
                bVar.f5972e = 1;
                if (eVar.a(aVar, bVar) == objD) {
                    return objD;
                }
                pVar2 = pVar;
                xVar = xVar2;
            } catch (AbortFlowException e3) {
                pVar2 = pVar;
                xVar = xVar2;
                e2 = e3;
                fVar = aVar;
                kotlinx.coroutines.flow.internal.n.a(e2, fVar);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (a) bVar.c;
            xVar = (kotlin.u.d.x) bVar.f5971b;
            pVar2 = (kotlin.u.c.p) bVar.a;
            try {
                kotlin.m.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                kotlinx.coroutines.flow.internal.n.a(e2, fVar);
            }
        }
        T t2 = xVar.a;
        if (t2 != kotlinx.coroutines.flow.internal.r.a) {
            return t2;
        }
        throw new NoSuchElementException(kotlin.u.d.l.l("Expected at least one element matching the predicate ", pVar2));
    }
}
