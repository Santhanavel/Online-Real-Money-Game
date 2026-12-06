package kotlinx.coroutines;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final void a(n<?> nVar, f1 f1Var) {
        nVar.i(new g1(f1Var));
    }

    public static final <T> o<T> b(kotlin.t.d<? super T> dVar) {
        if (!(dVar instanceof kotlinx.coroutines.internal.i)) {
            return new o<>(dVar, 1);
        }
        o<T> oVarJ = ((kotlinx.coroutines.internal.i) dVar).j();
        if (oVarJ == null || !oVarJ.I()) {
            oVarJ = null;
        }
        return oVarJ == null ? new o<>(dVar, 2) : oVarJ;
    }

    public static final void c(n<?> nVar, kotlinx.coroutines.internal.s sVar) {
        nVar.i(new p2(sVar));
    }
}
