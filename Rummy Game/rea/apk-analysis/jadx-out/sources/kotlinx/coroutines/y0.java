package kotlinx.coroutines;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y0 {
    public static final Object a(long j, kotlin.t.d<? super kotlin.q> dVar) {
        if (j <= 0) {
            return kotlin.q.a;
        }
        o oVar = new o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
        oVar.z();
        if (j < Long.MAX_VALUE) {
            b(oVar.getContext()).g(j, oVar);
        }
        Object objV = oVar.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    public static final x0 b(kotlin.t.g gVar) {
        kotlin.t.g.b bVar = gVar.get(kotlin.t.e.O);
        x0 x0Var = bVar instanceof x0 ? (x0) bVar : null;
        return x0Var == null ? u0.a() : x0Var;
    }
}
