package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
final class w<T> extends a<T> {
    private final kotlin.u.c.p<f<? super T>, kotlin.t.d<? super kotlin.q>, Object> a;

    /* JADX WARN: Multi-variable type inference failed */
    public w(kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        this.a = pVar;
    }

    @Override // kotlinx.coroutines.flow.a
    public Object e(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objL = this.a.l(fVar, dVar);
        return objL == kotlin.coroutines.intrinsics.c.d() ? objL : kotlin.q.a;
    }
}
