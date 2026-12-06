package kotlinx.coroutines.internal;

import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 {
    public static final e0 a = new e0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.u.c.p<Object, kotlin.t.g.b, Object> f6009b = a.a;
    private static final kotlin.u.c.p<w2<?>, kotlin.t.g.b, w2<?>> c = b.a;
    private static final kotlin.u.c.p<l0, kotlin.t.g.b, l0> d = c.a;

    /* JADX INFO: compiled from: ThreadContext.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<Object, kotlin.t.g.b, Object> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(Object obj, kotlin.t.g.b bVar) {
            if (!(bVar instanceof w2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num == null ? 1 : num.intValue();
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    /* JADX INFO: compiled from: ThreadContext.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.p<w2<?>, kotlin.t.g.b, w2<?>> {
        public static final b a = new b();

        b() {
            super(2);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w2<?> l(w2<?> w2Var, kotlin.t.g.b bVar) {
            if (w2Var != null) {
                return w2Var;
            }
            if (bVar instanceof w2) {
                return (w2) bVar;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ThreadContext.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.p<l0, kotlin.t.g.b, l0> {
        public static final c a = new c();

        c() {
            super(2);
        }

        public final l0 a(l0 l0Var, kotlin.t.g.b bVar) {
            if (bVar instanceof w2) {
                w2<?> w2Var = (w2) bVar;
                l0Var.a(w2Var, w2Var.J(l0Var.a));
            }
            return l0Var;
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ l0 l(l0 l0Var, kotlin.t.g.b bVar) {
            l0 l0Var2 = l0Var;
            a(l0Var2, bVar);
            return l0Var2;
        }
    }

    public static final void a(kotlin.t.g gVar, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof l0) {
            ((l0) obj).b(gVar);
            return;
        }
        Object objFold = gVar.fold(null, c);
        if (objFold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((w2) objFold).z(gVar, obj);
    }

    public static final Object b(kotlin.t.g gVar) {
        Object objFold = gVar.fold(0, f6009b);
        kotlin.u.d.l.c(objFold);
        return objFold;
    }

    public static final Object c(kotlin.t.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? gVar.fold(new l0(gVar, ((Number) obj).intValue()), d) : ((w2) obj).J(gVar);
    }
}
