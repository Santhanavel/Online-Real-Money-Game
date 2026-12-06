package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
final class c3 implements kotlin.t.g.b, kotlin.t.g.c<c3> {
    public static final c3 a = new c3();

    private c3() {
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, kotlin.u.c.p<? super R, ? super kotlin.t.g.b, ? extends R> pVar) {
        return (R) kotlin.t.g.b.a.a(this, r, pVar);
    }

    @Override // kotlin.t.g.b, kotlin.t.g
    public <E extends kotlin.t.g.b> E get(kotlin.t.g.c<E> cVar) {
        return (E) kotlin.t.g.b.a.b(this, cVar);
    }

    @Override // kotlin.t.g.b
    public kotlin.t.g.c<?> getKey() {
        return this;
    }

    @Override // kotlin.t.g
    public kotlin.t.g minusKey(kotlin.t.g.c<?> cVar) {
        return kotlin.t.g.b.a.c(this, cVar);
    }

    @Override // kotlin.t.g
    public kotlin.t.g plus(kotlin.t.g gVar) {
        return kotlin.t.g.b.a.d(this, gVar);
    }
}
