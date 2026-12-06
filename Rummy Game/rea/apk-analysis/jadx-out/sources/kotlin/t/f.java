package kotlin.t;

import kotlin.q;
import kotlin.u.c.l;
import kotlin.u.c.p;

/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final <T> void a(l<? super d<? super T>, ? extends Object> lVar, d<? super T> dVar) {
        kotlin.u.d.l.e(lVar, "<this>");
        kotlin.u.d.l.e(dVar, "completion");
        d dVarC = kotlin.coroutines.intrinsics.b.c(kotlin.coroutines.intrinsics.b.a(lVar, dVar));
        kotlin.l.a aVar = kotlin.l.a;
        q qVar = q.a;
        kotlin.l.a(qVar);
        dVarC.resumeWith(qVar);
    }

    public static final <R, T> void b(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r, d<? super T> dVar) {
        kotlin.u.d.l.e(pVar, "<this>");
        kotlin.u.d.l.e(dVar, "completion");
        d dVarC = kotlin.coroutines.intrinsics.b.c(kotlin.coroutines.intrinsics.b.b(pVar, r, dVar));
        kotlin.l.a aVar = kotlin.l.a;
        q qVar = q.a;
        kotlin.l.a(qVar);
        dVarC.resumeWith(qVar);
    }
}
