package kotlinx.coroutines;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i {
    public static final <T> T a(kotlin.t.g gVar, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super T>, ? extends Object> pVar) throws InterruptedException {
        j1 j1VarA;
        kotlin.t.g gVarC;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.t.e eVar = (kotlin.t.e) gVar.get(kotlin.t.e.O);
        if (eVar == null) {
            j1VarA = x2.a.b();
            gVarC = h0.c(s1.a, gVar.plus(j1VarA));
        } else {
            j1 j1Var = null;
            j1 j1Var2 = eVar instanceof j1 ? (j1) eVar : null;
            if (j1Var2 != null && j1Var2.K0()) {
                j1Var = j1Var2;
            }
            j1VarA = j1Var == null ? x2.a.a() : j1Var;
            gVarC = h0.c(s1.a, gVar);
        }
        f fVar = new f(gVarC, threadCurrentThread, j1VarA);
        fVar.P0(CoroutineStart.DEFAULT, fVar, pVar);
        return (T) fVar.Q0();
    }

    public static /* synthetic */ Object b(kotlin.t.g gVar, kotlin.u.c.p pVar, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            gVar = kotlin.t.h.a;
        }
        return h.e(gVar, pVar);
    }
}
