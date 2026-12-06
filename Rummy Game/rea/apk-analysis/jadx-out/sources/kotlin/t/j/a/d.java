package kotlin.t.j.a;

import kotlin.u.d.l;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends a {
    private final kotlin.t.g _context;
    private transient kotlin.t.d<Object> intercepted;

    public d(kotlin.t.d<Object> dVar, kotlin.t.g gVar) {
        super(dVar);
        this._context = gVar;
    }

    @Override // kotlin.t.d
    public kotlin.t.g getContext() {
        kotlin.t.g gVar = this._context;
        l.c(gVar);
        return gVar;
    }

    public final kotlin.t.d<Object> intercepted() {
        kotlin.t.d<Object> dVarF = this.intercepted;
        if (dVarF == null) {
            kotlin.t.e eVar = (kotlin.t.e) getContext().get(kotlin.t.e.O);
            dVarF = eVar == null ? this : eVar.f(this);
            this.intercepted = dVarF;
        }
        return dVarF;
    }

    @Override // kotlin.t.j.a.a
    protected void releaseIntercepted() {
        kotlin.t.d<?> dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            kotlin.t.g.b bVar = getContext().get(kotlin.t.e.O);
            l.c(bVar);
            ((kotlin.t.e) bVar).c(dVar);
        }
        this.intercepted = c.a;
    }

    public d(kotlin.t.d<Object> dVar) {
        this(dVar, dVar == null ? null : dVar.getContext());
    }
}
