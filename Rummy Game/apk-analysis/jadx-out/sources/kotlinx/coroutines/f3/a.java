package kotlinx.coroutines.f3;

import kotlin.l;
import kotlin.m;
import kotlin.q;
import kotlin.t.d;
import kotlin.u.c.p;
import kotlinx.coroutines.internal.j;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private static final void a(d<?> dVar, Throwable th) throws Throwable {
        l.a aVar = l.a;
        Object objA = m.a(th);
        l.a(objA);
        dVar.resumeWith(objA);
        throw th;
    }

    public static final void b(d<? super q> dVar, d<?> dVar2) throws Throwable {
        try {
            d dVarC = kotlin.coroutines.intrinsics.b.c(dVar);
            l.a aVar = l.a;
            q qVar = q.a;
            l.a(qVar);
            j.c(dVarC, qVar, null, 2, null);
        } catch (Throwable th) {
            a(dVar2, th);
            throw null;
        }
    }

    public static final <T> void c(kotlin.u.c.l<? super d<? super T>, ? extends Object> lVar, d<? super T> dVar) throws Throwable {
        try {
            d dVarC = kotlin.coroutines.intrinsics.b.c(kotlin.coroutines.intrinsics.b.a(lVar, dVar));
            l.a aVar = l.a;
            q qVar = q.a;
            l.a(qVar);
            j.c(dVarC, qVar, null, 2, null);
        } catch (Throwable th) {
            a(dVar, th);
            throw null;
        }
    }

    public static final <R, T> void d(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r, d<? super T> dVar, kotlin.u.c.l<? super Throwable, q> lVar) throws Throwable {
        try {
            d dVarC = kotlin.coroutines.intrinsics.b.c(kotlin.coroutines.intrinsics.b.b(pVar, r, dVar));
            l.a aVar = l.a;
            q qVar = q.a;
            l.a(qVar);
            j.b(dVarC, qVar, lVar);
        } catch (Throwable th) {
            a(dVar, th);
            throw null;
        }
    }

    public static /* synthetic */ void e(p pVar, Object obj, d dVar, kotlin.u.c.l lVar, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            lVar = null;
        }
        d(pVar, obj, dVar, lVar);
    }
}
