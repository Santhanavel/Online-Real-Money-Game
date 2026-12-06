package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 extends kotlin.t.a implements kotlin.t.e {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    public static final class a extends kotlin.t.b<kotlin.t.e, i0> {

        /* JADX INFO: renamed from: kotlinx.coroutines.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineDispatcher.kt */
        static final class C0349a extends kotlin.u.d.m implements kotlin.u.c.l<kotlin.t.g.b, i0> {
            public static final C0349a a = new C0349a();

            C0349a() {
                super(1);
            }

            @Override // kotlin.u.c.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final i0 invoke(kotlin.t.g.b bVar) {
                if (bVar instanceof i0) {
                    return (i0) bVar;
                }
                return null;
            }
        }

        private a() {
            super(kotlin.t.e.O, C0349a.a);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public i0() {
        super(kotlin.t.e.O);
    }

    public abstract void N(kotlin.t.g gVar, Runnable runnable);

    public void T(kotlin.t.g gVar, Runnable runnable) {
        N(gVar, runnable);
    }

    public boolean W(kotlin.t.g gVar) {
        return true;
    }

    public i0 Y(int i) {
        kotlinx.coroutines.internal.p.a(i);
        return new kotlinx.coroutines.internal.o(this, i);
    }

    @Override // kotlin.t.e
    public final void c(kotlin.t.d<?> dVar) {
        ((kotlinx.coroutines.internal.i) dVar).s();
    }

    @Override // kotlin.t.e
    public final <T> kotlin.t.d<T> f(kotlin.t.d<? super T> dVar) {
        return new kotlinx.coroutines.internal.i(this, dVar);
    }

    @Override // kotlin.t.a, kotlin.t.g.b, kotlin.t.g
    public <E extends kotlin.t.g.b> E get(kotlin.t.g.c<E> cVar) {
        return (E) kotlin.t.e.a.a(this, cVar);
    }

    @Override // kotlin.t.a, kotlin.t.g
    public kotlin.t.g minusKey(kotlin.t.g.c<?> cVar) {
        return kotlin.t.e.a.b(this, cVar);
    }

    public String toString() {
        return s0.a(this) + '@' + s0.b(this);
    }
}
