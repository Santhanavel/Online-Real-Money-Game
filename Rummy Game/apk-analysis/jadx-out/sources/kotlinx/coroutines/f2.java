package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f2 extends d0 implements f1, u1 {
    public g2 d;

    public final g2 D() {
        g2 g2Var = this.d;
        if (g2Var != null) {
            return g2Var;
        }
        kotlin.u.d.l.q("job");
        throw null;
    }

    public final void E(g2 g2Var) {
        this.d = g2Var;
    }

    @Override // kotlinx.coroutines.u1
    public boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.f1
    public void dispose() {
        D().A0(this);
    }

    @Override // kotlinx.coroutines.u1
    public l2 g() {
        return null;
    }

    @Override // kotlinx.coroutines.internal.s
    public String toString() {
        return s0.a(this) + '@' + s0.b(this) + "[job@" + s0.b(D()) + ']';
    }
}
