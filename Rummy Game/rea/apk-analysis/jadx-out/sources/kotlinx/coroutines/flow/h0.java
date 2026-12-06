package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h0<T> implements f<T> {
    private final f<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.u.c.p<f<? super T>, kotlin.t.d<? super kotlin.q>, Object> f5911b;

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5912b;
        /* synthetic */ Object c;
        final /* synthetic */ h0<T> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5913e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0<T> h0Var, kotlin.t.d<? super a> dVar) {
            super(dVar);
            this.d = h0Var;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f5913e |= RecyclerView.UNDEFINED_DURATION;
            return this.d.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h0(f<? super T> fVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        this.a = fVar;
        this.f5911b = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.s] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public final Object a(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a aVar;
        kotlinx.coroutines.flow.internal.s sVar;
        h0<T> h0Var;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i = aVar.f5913e;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.f5913e = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(this, dVar);
            }
        } else {
            aVar = new a(this, dVar);
        }
        Object obj = aVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        ?? r2 = aVar.f5913e;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    sVar = (kotlinx.coroutines.flow.internal.s) aVar.f5912b;
                    h0Var = (h0) aVar.a;
                    kotlin.m.b(obj);
                } else {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            sVar = new kotlinx.coroutines.flow.internal.s(this.a, aVar.getContext());
            kotlin.u.c.p<f<? super T>, kotlin.t.d<? super kotlin.q>, Object> pVar = this.f5911b;
            aVar.a = this;
            aVar.f5912b = sVar;
            aVar.f5913e = 1;
            if (pVar.l(sVar, aVar) == objD) {
                return objD;
            }
            h0Var = this;
            sVar.releaseIntercepted();
            f<T> fVar = h0Var.a;
            r2 = fVar instanceof h0;
            if (r2 == 0) {
                return kotlin.q.a;
            }
            aVar.a = null;
            aVar.f5912b = null;
            aVar.f5913e = 2;
            if (((h0) fVar).a(aVar) == objD) {
                return objD;
            }
            return kotlin.q.a;
        } catch (Throwable th) {
            r2.releaseIntercepted();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.flow.f
    public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        return this.a.b(t2, dVar);
    }
}
