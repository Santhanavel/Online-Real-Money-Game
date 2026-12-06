package kotlinx.coroutines.flow.internal;

import kotlin.u.d.b0;
import kotlinx.coroutines.internal.i0;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final <T, V> Object b(kotlin.t.g gVar, V v, Object obj, kotlin.u.c.p<? super V, ? super kotlin.t.d<? super T>, ? extends Object> pVar, kotlin.t.d<? super T> dVar) {
        Object objC = i0.c(gVar, obj);
        try {
            w wVar = new w(dVar, gVar);
            b0.c(pVar, 2);
            Object objL = pVar.l(v, wVar);
            i0.a(gVar, objC);
            if (objL == kotlin.coroutines.intrinsics.c.d()) {
                kotlin.t.j.a.h.c(dVar);
            }
            return objL;
        } catch (Throwable th) {
            i0.a(gVar, objC);
            throw th;
        }
    }

    public static /* synthetic */ Object c(kotlin.t.g gVar, Object obj, Object obj2, kotlin.u.c.p pVar, kotlin.t.d dVar, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = i0.b(gVar);
        }
        return b(gVar, obj, obj2, pVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> kotlinx.coroutines.flow.f<T> d(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.g gVar) {
        return fVar instanceof v ? true : fVar instanceof q ? fVar : new y(fVar, gVar);
    }
}
