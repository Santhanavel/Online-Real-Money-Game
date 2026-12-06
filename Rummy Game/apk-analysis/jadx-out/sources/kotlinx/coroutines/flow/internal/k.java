package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements kotlin.t.g.b {
    public static final a c = new a(null);
    public final Throwable a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.t.g.c<?> f5939b = c;

    /* JADX INFO: compiled from: SafeCollector.kt */
    public static final class a implements kotlin.t.g.c<k> {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public k(Throwable th) {
        this.a = th;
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
        return this.f5939b;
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
