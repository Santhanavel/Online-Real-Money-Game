package kotlin.t;

import kotlin.u.c.p;
import kotlin.u.d.l;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements g.b {
    private final g.c<?> key;

    public a(g.c<?> cVar) {
        l.e(cVar, "key");
        this.key = cVar;
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r, pVar);
    }

    @Override // kotlin.t.g.b, kotlin.t.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // kotlin.t.g.b
    public g.c<?> getKey() {
        return this.key;
    }

    @Override // kotlin.t.g
    public g minusKey(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // kotlin.t.g
    public g plus(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
