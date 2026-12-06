package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T> implements e<T> {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {227}, m = "collect")
    static final class C0332a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f5895b;
        final /* synthetic */ a<T> c;
        int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0332a(a<T> aVar, kotlin.t.d<? super C0332a> dVar) {
            super(dVar);
            this.c = aVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f5895b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return this.c.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.e
    public final Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        C0332a c0332a;
        Throwable th;
        kotlinx.coroutines.flow.internal.s sVar;
        if (dVar instanceof C0332a) {
            c0332a = (C0332a) dVar;
            int i = c0332a.d;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                c0332a.d = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                c0332a = new C0332a(this, dVar);
            }
        } else {
            c0332a = new C0332a(this, dVar);
        }
        Object obj = c0332a.f5895b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = c0332a.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (kotlinx.coroutines.flow.internal.s) c0332a.a;
            try {
                kotlin.m.b(obj);
                sVar.releaseIntercepted();
                return kotlin.q.a;
            } catch (Throwable th2) {
                th = th2;
                sVar.releaseIntercepted();
                throw th;
            }
        }
        kotlin.m.b(obj);
        kotlinx.coroutines.flow.internal.s sVar2 = new kotlinx.coroutines.flow.internal.s(fVar, c0332a.getContext());
        try {
            c0332a.a = sVar2;
            c0332a.d = 1;
            if (e(sVar2, c0332a) == objD) {
                return objD;
            }
            sVar = sVar2;
            sVar.releaseIntercepted();
            return kotlin.q.a;
        } catch (Throwable th3) {
            th = th3;
            sVar = sVar2;
            sVar.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object e(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar);
}
