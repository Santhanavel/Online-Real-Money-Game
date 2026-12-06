package kotlinx.coroutines;

/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T> extends g2 implements z1, kotlin.t.d<T>, o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.t.g f5866b;

    public a(kotlin.t.g gVar, boolean z, boolean z2) {
        super(z2);
        if (z) {
            j0((z1) gVar.get(z1.Q));
        }
        this.f5866b = gVar.plus(this);
    }

    protected void M0(Object obj) {
        K(obj);
    }

    protected void N0(Throwable th, boolean z) {
    }

    protected void O0(T t2) {
    }

    public final <R> void P0(CoroutineStart coroutineStart, R r, kotlin.u.c.p<? super R, ? super kotlin.t.d<? super T>, ? extends Object> pVar) {
        coroutineStart.invoke(pVar, r, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.g2
    public String T() {
        return kotlin.u.d.l.l(s0.a(this), " was cancelled");
    }

    @Override // kotlinx.coroutines.g2, kotlinx.coroutines.z1
    public boolean a() {
        return super.a();
    }

    @Override // kotlin.t.d
    public final kotlin.t.g getContext() {
        return this.f5866b;
    }

    @Override // kotlinx.coroutines.g2
    public final void i0(Throwable th) {
        l0.a(this.f5866b, th);
    }

    @Override // kotlinx.coroutines.o0
    public kotlin.t.g j() {
        return this.f5866b;
    }

    @Override // kotlinx.coroutines.g2
    public String r0() {
        String strB = h0.b(this.f5866b);
        if (strB == null) {
            return super.r0();
        }
        return '\"' + strB + "\":" + super.r0();
    }

    @Override // kotlin.t.d
    public final void resumeWith(Object obj) {
        Object objP0 = p0(e0.d(obj, null, 1, null));
        if (objP0 == h2.f6004b) {
            return;
        }
        M0(objP0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.g2
    protected final void w0(Object obj) {
        if (!(obj instanceof b0)) {
            O0(obj);
        } else {
            b0 b0Var = (b0) obj;
            N0(b0Var.a, b0Var.a());
        }
    }
}
