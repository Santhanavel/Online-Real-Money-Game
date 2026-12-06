package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b3<T> extends kotlinx.coroutines.internal.c0<T> {
    private kotlin.t.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f5877e;

    public b3(kotlin.t.g gVar, kotlin.t.d<? super T> dVar) {
        super(gVar.get(c3.a) == null ? gVar.plus(c3.a) : gVar, dVar);
    }

    @Override // kotlinx.coroutines.internal.c0, kotlinx.coroutines.a
    protected void M0(Object obj) {
        kotlin.t.g gVar = this.d;
        if (gVar != null) {
            kotlinx.coroutines.internal.i0.a(gVar, this.f5877e);
            this.d = null;
            this.f5877e = null;
        }
        Object objA = e0.a(obj, this.c);
        kotlin.t.d<T> dVar = this.c;
        kotlin.t.g context = dVar.getContext();
        Object objC = kotlinx.coroutines.internal.i0.c(context, null);
        b3<?> b3VarE = objC != kotlinx.coroutines.internal.i0.a ? h0.e(dVar, context, objC) : null;
        try {
            this.c.resumeWith(objA);
            kotlin.q qVar = kotlin.q.a;
        } finally {
            if (b3VarE == null || b3VarE.R0()) {
                kotlinx.coroutines.internal.i0.a(context, objC);
            }
        }
    }

    public final boolean R0() {
        if (this.d == null) {
            return false;
        }
        this.d = null;
        this.f5877e = null;
        return true;
    }

    public final void S0(kotlin.t.g gVar, Object obj) {
        this.d = gVar;
        this.f5877e = obj;
    }
}
