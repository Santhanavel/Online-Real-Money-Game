package kotlin.t;

import kotlin.t.g.b;
import kotlin.u.c.l;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<B extends g.b, E extends B> implements g.c<E> {
    private final l<g.b, E> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.c<?> f5839b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.t.g$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.u.c.l<? super kotlin.t.g$b, ? extends E extends B>, kotlin.u.c.l<kotlin.t.g$b, E extends B>] */
    public b(g.c<B> cVar, l<? super g.b, ? extends E> lVar) {
        kotlin.u.d.l.e(cVar, "baseKey");
        kotlin.u.d.l.e(lVar, "safeCast");
        this.a = lVar;
        this.f5839b = cVar instanceof b ? (g.c<B>) ((b) cVar).f5839b : cVar;
    }

    public final boolean a(g.c<?> cVar) {
        kotlin.u.d.l.e(cVar, "key");
        return cVar == this || this.f5839b == cVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/t/g$b;)TE; */
    public final g.b b(g.b bVar) {
        kotlin.u.d.l.e(bVar, "element");
        return (g.b) this.a.invoke(bVar);
    }
}
