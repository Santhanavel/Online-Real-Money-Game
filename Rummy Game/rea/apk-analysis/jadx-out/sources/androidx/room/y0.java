package androidx.room;

import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements kotlin.t.g.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f1617b = new a(null);
    private final kotlin.t.e a;

    /* JADX INFO: compiled from: RoomDatabase.kt */
    public static final class a implements kotlin.t.g.c<y0> {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public final kotlin.t.e d() {
        return this.a;
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, kotlin.u.c.p<? super R, ? super kotlin.t.g.b, ? extends R> pVar) {
        kotlin.u.d.l.e(pVar, "operation");
        return (R) kotlin.t.g.b.a.a(this, r, pVar);
    }

    @Override // kotlin.t.g.b, kotlin.t.g
    public <E extends kotlin.t.g.b> E get(kotlin.t.g.c<E> cVar) {
        kotlin.u.d.l.e(cVar, "key");
        return (E) kotlin.t.g.b.a.b(this, cVar);
    }

    @Override // kotlin.t.g.b
    public kotlin.t.g.c<y0> getKey() {
        return f1617b;
    }

    @Override // kotlin.t.g
    public kotlin.t.g minusKey(kotlin.t.g.c<?> cVar) {
        kotlin.u.d.l.e(cVar, "key");
        return kotlin.t.g.b.a.c(this, cVar);
    }

    @Override // kotlin.t.g
    public kotlin.t.g plus(kotlin.t.g gVar) {
        kotlin.u.d.l.e(gVar, PaymentConstants.LogCategory.CONTEXT);
        return kotlin.t.g.b.a.d(this, gVar);
    }
}
