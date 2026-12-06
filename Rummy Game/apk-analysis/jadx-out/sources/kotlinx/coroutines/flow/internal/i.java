package kotlinx.coroutines.flow.internal;

import java.util.Iterator;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i<T> extends d<T> {
    private final Iterable<kotlinx.coroutines.flow.e<T>> d;

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {96}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5932b;
        final /* synthetic */ kotlinx.coroutines.flow.e<T> c;
        final /* synthetic */ v<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.e<? extends T> eVar, v<T> vVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.c = eVar;
            this.d = vVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new a(this.c, this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5932b;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlinx.coroutines.flow.e<T> eVar = this.c;
                v<T> vVar = this.d;
                this.f5932b = 1;
                if (eVar.a(vVar, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    public /* synthetic */ i(Iterable iterable, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, int i2, kotlin.u.d.g gVar2) {
        this(iterable, (i2 & 2) != 0 ? kotlin.t.h.a : gVar, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected Object i(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar) {
        v vVar = new v(qVar);
        Iterator<kotlinx.coroutines.flow.e<T>> it = this.d.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.j.d(qVar, null, null, new a(it.next(), vVar, null), 3, null);
        }
        return kotlin.q.a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected d<T> k(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return new i(this.d, gVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public kotlinx.coroutines.channels.s<T> o(o0 o0Var) {
        return kotlinx.coroutines.channels.o.b(o0Var, this.a, this.f5919b, m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(Iterable<? extends kotlinx.coroutines.flow.e<? extends T>> iterable, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(gVar, i, bufferOverflow);
        this.d = iterable;
    }
}
