package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class l {
    private static final kotlin.u.c.l<Object, Object> a = b.a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.u.c.p<Object, Object, Boolean> f5948b = a.a;

    /* JADX INFO: compiled from: Distinct.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<Object, Object, Boolean> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean l(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.u.d.l.a(obj, obj2));
        }
    }

    /* JADX INFO: compiled from: Distinct.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.l<Object, Object> {
        public static final b a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.u.c.l
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> e<T> a(e<? extends T> eVar) {
        return eVar instanceof g0 ? eVar : b(eVar, a, f5948b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> e<T> b(e<? extends T> eVar, kotlin.u.c.l<? super T, ? extends Object> lVar, kotlin.u.c.p<Object, Object, Boolean> pVar) {
        if (eVar instanceof d) {
            d dVar = (d) eVar;
            if (dVar.f5901b == lVar && dVar.c == pVar) {
                return eVar;
            }
        }
        return new d(eVar, lVar, pVar);
    }
}
