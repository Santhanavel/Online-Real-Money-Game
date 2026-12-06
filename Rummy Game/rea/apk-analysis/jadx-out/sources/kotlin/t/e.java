package kotlin.t;

import kotlin.u.d.l;

/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface e extends g.b {
    public static final b O = b.a;

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> cVar) {
            l.e(eVar, "this");
            l.e(cVar, "key");
            if (!(cVar instanceof kotlin.t.b)) {
                if (e.O == cVar) {
                    return eVar;
                }
                return null;
            }
            kotlin.t.b bVar = (kotlin.t.b) cVar;
            if (!bVar.a(eVar.getKey())) {
                return null;
            }
            E e2 = (E) bVar.b(eVar);
            if (e2 instanceof g.b) {
                return e2;
            }
            return null;
        }

        public static g b(e eVar, g.c<?> cVar) {
            l.e(eVar, "this");
            l.e(cVar, "key");
            if (!(cVar instanceof kotlin.t.b)) {
                return e.O == cVar ? h.a : eVar;
            }
            kotlin.t.b bVar = (kotlin.t.b) cVar;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.a;
        }
    }

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    public static final class b implements g.c<e> {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    void c(d<?> dVar);

    <T> d<T> f(d<? super T> dVar);
}
