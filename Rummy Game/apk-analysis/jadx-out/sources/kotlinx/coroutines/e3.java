package kotlinx.coroutines;

/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e3 {
    public static final Object a(kotlin.t.d<? super kotlin.q> dVar) {
        Object objD;
        kotlin.t.g context = dVar.getContext();
        c2.f(context);
        kotlin.t.d dVarC = kotlin.coroutines.intrinsics.b.c(dVar);
        kotlinx.coroutines.internal.i iVar = dVarC instanceof kotlinx.coroutines.internal.i ? (kotlinx.coroutines.internal.i) dVarC : null;
        if (iVar == null) {
            objD = kotlin.q.a;
        } else {
            if (iVar.d.W(context)) {
                iVar.l(context, kotlin.q.a);
            } else {
                d3 d3Var = new d3();
                iVar.l(context.plus(d3Var), kotlin.q.a);
                objD = (!d3Var.a || kotlinx.coroutines.internal.j.d(iVar)) ? kotlin.coroutines.intrinsics.c.d() : kotlin.q.a;
            }
            objD = kotlin.coroutines.intrinsics.c.d();
        }
        if (objD == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objD == kotlin.coroutines.intrinsics.c.d() ? objD : kotlin.q.a;
    }
}
