package kotlinx.coroutines;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {
    public static final <T> Object a(Object obj, kotlin.t.d<? super T> dVar) {
        if (!(obj instanceof b0)) {
            kotlin.l.a aVar = kotlin.l.a;
            kotlin.l.a(obj);
            return obj;
        }
        kotlin.l.a aVar2 = kotlin.l.a;
        Throwable thJ = ((b0) obj).a;
        if (r0.d() && (dVar instanceof kotlin.t.j.a.e)) {
            thJ = kotlinx.coroutines.internal.d0.j(thJ, (kotlin.t.j.a.e) dVar);
        }
        Object objA = kotlin.m.a(thJ);
        kotlin.l.a(objA);
        return objA;
    }

    public static final <T> Object b(Object obj, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        Throwable thB = kotlin.l.b(obj);
        if (thB == null) {
            return lVar != null ? new c0(obj, lVar) : obj;
        }
        return new b0(thB, false, 2, null);
    }

    public static final <T> Object c(Object obj, n<?> nVar) {
        Throwable thB = kotlin.l.b(obj);
        if (thB != null) {
            if (r0.d() && (nVar instanceof kotlin.t.j.a.e)) {
                thB = kotlinx.coroutines.internal.d0.j(thB, (kotlin.t.j.a.e) nVar);
            }
            obj = new b0(thB, false, 2, null);
        }
        return obj;
    }

    public static /* synthetic */ Object d(Object obj, kotlin.u.c.l lVar, int i, Object obj2) {
        if ((i & 1) != 0) {
            lVar = null;
        }
        return b(obj, lVar);
    }
}
