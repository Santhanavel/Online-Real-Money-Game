package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f<S, T> extends d<T> {
    protected final kotlinx.coroutines.flow.e<S> d;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {152}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.flow.f<? super T>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5923b;
        /* synthetic */ Object c;
        final /* synthetic */ f<S, T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f<S, T> fVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = fVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, dVar);
            aVar.c = obj;
            return aVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5923b;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlinx.coroutines.flow.f<? super T> fVar = (kotlinx.coroutines.flow.f) this.c;
                f<S, T> fVar2 = this.d;
                this.f5923b = 1;
                if (fVar2.s(fVar, this) == objD) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public f(kotlinx.coroutines.flow.e<? extends S> eVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(gVar, i, bufferOverflow);
        this.d = eVar;
    }

    static /* synthetic */ Object p(f fVar, kotlinx.coroutines.flow.f fVar2, kotlin.t.d dVar) {
        if (fVar.f5919b == -3) {
            kotlin.t.g context = dVar.getContext();
            kotlin.t.g gVarPlus = context.plus(fVar.a);
            if (kotlin.u.d.l.a(gVarPlus, context)) {
                Object objS = fVar.s(fVar2, dVar);
                return objS == kotlin.coroutines.intrinsics.c.d() ? objS : kotlin.q.a;
            }
            if (kotlin.u.d.l.a(gVarPlus.get(kotlin.t.e.O), context.get(kotlin.t.e.O))) {
                Object objR = fVar.r(fVar2, gVarPlus, dVar);
                return objR == kotlin.coroutines.intrinsics.c.d() ? objR : kotlin.q.a;
            }
        }
        Object objA = super.a(fVar2, dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }

    static /* synthetic */ Object q(f fVar, kotlinx.coroutines.channels.q qVar, kotlin.t.d dVar) {
        Object objS = fVar.s(new v(qVar), dVar);
        return objS == kotlin.coroutines.intrinsics.c.d() ? objS : kotlin.q.a;
    }

    private final Object r(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.g gVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objC = e.c(gVar, e.d(fVar, dVar.getContext()), null, new a(this, null), dVar, 4, null);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : kotlin.q.a;
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.e
    public Object a(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        return p(this, fVar, dVar);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected Object i(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar) {
        return q(this, qVar, dVar);
    }

    protected abstract Object s(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar);

    @Override // kotlinx.coroutines.flow.internal.d
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
