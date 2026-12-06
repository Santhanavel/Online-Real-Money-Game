package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
final class b<T> extends c<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.u.c.p<kotlinx.coroutines.channels.q<? super T>, kotlin.t.d<? super kotlin.q>, Object> f5897e;

    /* JADX INFO: compiled from: Builders.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {336}, m = "collectTo")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f5898b;
        final /* synthetic */ b<T> c;
        int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<T> bVar, kotlin.t.d<? super a> dVar) {
            super(dVar);
            this.c = bVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f5898b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return this.c.i(null, this);
        }
    }

    public /* synthetic */ b(kotlin.u.c.p pVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, int i2, kotlin.u.d.g gVar2) {
        this(pVar, (i2 & 2) != 0 ? kotlin.t.h.a : gVar, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.c, kotlinx.coroutines.flow.internal.d
    protected Object i(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i = aVar.d;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.d = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(this, dVar);
            }
        } else {
            aVar = new a(this, dVar);
        }
        Object obj = aVar.f5898b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar.d;
        if (i2 == 0) {
            kotlin.m.b(obj);
            aVar.a = qVar;
            aVar.d = 1;
            if (super.i(qVar, aVar) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (kotlinx.coroutines.channels.q) aVar.a;
            kotlin.m.b(obj);
        }
        if (qVar.v()) {
            return kotlin.q.a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected kotlinx.coroutines.flow.internal.d<T> k(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return new b(this.f5897e, gVar, i, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(kotlin.u.c.p<? super kotlinx.coroutines.channels.q<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(pVar, gVar, i, bufferOverflow);
        this.f5897e = pVar;
    }
}
