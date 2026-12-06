package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public class b2 extends g2 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5876b;

    public b2(z1 z1Var) {
        super(true);
        j0(z1Var);
        this.f5876b = M0();
    }

    private final boolean M0() {
        t tVarF0 = f0();
        u uVar = tVarF0 instanceof u ? (u) tVarF0 : null;
        g2 g2VarD = uVar == null ? null : uVar.D();
        if (g2VarD == null) {
            return false;
        }
        while (!g2VarD.c0()) {
            t tVarF1 = g2VarD.f0();
            u uVar2 = tVarF1 instanceof u ? (u) tVarF1 : null;
            g2VarD = uVar2 == null ? null : uVar2.D();
            if (g2VarD == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.g2
    public boolean c0() {
        return this.f5876b;
    }

    @Override // kotlinx.coroutines.g2
    public boolean d0() {
        return true;
    }
}
