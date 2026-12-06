package kotlinx.coroutines.channels;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: compiled from: Produce.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {153}, m = "awaitClose")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5891b;
        /* synthetic */ Object c;
        int d;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return o.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Produce.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, kotlin.q> {
        final /* synthetic */ kotlinx.coroutines.n<kotlin.q> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.n<? super kotlin.q> nVar) {
            super(1);
            this.a = nVar;
        }

        public final void a(Throwable th) {
            kotlinx.coroutines.n<kotlin.q> nVar = this.a;
            kotlin.l.a aVar = kotlin.l.a;
            kotlin.q qVar = kotlin.q.a;
            kotlin.l.a(qVar);
            nVar.resumeWith(qVar);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
            a(th);
            return kotlin.q.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(q<?> qVar, kotlin.u.c.a<kotlin.q> aVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a aVar2;
        if (dVar instanceof a) {
            aVar2 = (a) dVar;
            int i = aVar2.d;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar2.d = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar2 = new a(dVar);
            }
        } else {
            aVar2 = new a(dVar);
        }
        Object obj = aVar2.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar2.d;
        try {
            if (i2 == 0) {
                kotlin.m.b(obj);
                if (!(aVar2.getContext().get(z1.Q) == qVar)) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                aVar2.a = qVar;
                aVar2.f5891b = aVar;
                aVar2.d = 1;
                kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(aVar2), 1);
                oVar.z();
                qVar.r(new b(oVar));
                Object objV = oVar.v();
                if (objV == kotlin.coroutines.intrinsics.c.d()) {
                    kotlin.t.j.a.h.c(aVar2);
                }
                if (objV == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (kotlin.u.c.a) aVar2.f5891b;
                kotlin.m.b(obj);
            }
            aVar.c();
            return kotlin.q.a;
        } catch (Throwable th) {
            aVar.c();
            throw th;
        }
    }

    public static final <E> s<E> b(o0 o0Var, kotlin.t.g gVar, int i, kotlin.u.c.p<? super q<? super E>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return c(o0Var, gVar, i, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, pVar);
    }

    public static final <E> s<E> c(o0 o0Var, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, kotlin.u.c.l<? super Throwable, kotlin.q> lVar, kotlin.u.c.p<? super q<? super E>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        p pVar2 = new p(h0.c(o0Var, gVar), g.b(i, bufferOverflow, null, 4, null));
        if (lVar != null) {
            pVar2.x(lVar);
        }
        pVar2.P0(coroutineStart, pVar2, pVar);
        return pVar2;
    }

    public static /* synthetic */ s d(o0 o0Var, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, kotlin.u.c.l lVar, kotlin.u.c.p pVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gVar = kotlin.t.h.a;
        }
        kotlin.t.g gVar2 = gVar;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i2 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i2 & 16) != 0) {
            lVar = null;
        }
        return c(o0Var, gVar2, i3, bufferOverflow2, coroutineStart2, lVar, pVar);
    }
}
