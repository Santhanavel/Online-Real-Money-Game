package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
class c<T> extends kotlinx.coroutines.flow.internal.d<T> {
    private final kotlin.u.c.p<kotlinx.coroutines.channels.q<? super T>, kotlin.t.d<? super kotlin.q>, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(kotlin.u.c.p<? super kotlinx.coroutines.channels.q<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(gVar, i, bufferOverflow);
        this.d = pVar;
    }

    static /* synthetic */ Object p(c cVar, kotlinx.coroutines.channels.q qVar, kotlin.t.d dVar) {
        Object objL = cVar.d.l(qVar, dVar);
        return objL == kotlin.coroutines.intrinsics.c.d() ? objL : kotlin.q.a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected Object i(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar) {
        return p(this, qVar, dVar);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
