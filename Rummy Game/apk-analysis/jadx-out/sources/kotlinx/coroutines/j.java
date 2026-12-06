package kotlinx.coroutines;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j {
    public static final <T> v0<T> a(o0 o0Var, kotlin.t.g gVar, CoroutineStart coroutineStart, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super T>, ? extends Object> pVar) {
        kotlin.t.g gVarC = h0.c(o0Var, gVar);
        w0 i2Var = coroutineStart.isLazy() ? new i2(gVarC, pVar) : new w0(gVarC, true);
        ((a) i2Var).P0(coroutineStart, i2Var, pVar);
        return (v0<T>) i2Var;
    }

    public static /* synthetic */ v0 b(o0 o0Var, kotlin.t.g gVar, CoroutineStart coroutineStart, kotlin.u.c.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            gVar = kotlin.t.h.a;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return h.a(o0Var, gVar, coroutineStart, pVar);
    }

    public static final z1 c(o0 o0Var, kotlin.t.g gVar, CoroutineStart coroutineStart, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        kotlin.t.g gVarC = h0.c(o0Var, gVar);
        a j2Var = coroutineStart.isLazy() ? new j2(gVarC, pVar) : new t2(gVarC, true);
        j2Var.P0(coroutineStart, j2Var, pVar);
        return j2Var;
    }

    public static /* synthetic */ z1 d(o0 o0Var, kotlin.t.g gVar, CoroutineStart coroutineStart, kotlin.u.c.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            gVar = kotlin.t.h.a;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return h.c(o0Var, gVar, coroutineStart, pVar);
    }

    public static final <T> Object e(kotlin.t.g gVar, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super T>, ? extends Object> pVar, kotlin.t.d<? super T> dVar) throws Throwable {
        Object objR0;
        kotlin.t.g context = dVar.getContext();
        kotlin.t.g gVarPlus = context.plus(gVar);
        c2.f(gVarPlus);
        if (gVarPlus == context) {
            kotlinx.coroutines.internal.c0 c0Var = new kotlinx.coroutines.internal.c0(gVarPlus, dVar);
            objR0 = kotlinx.coroutines.f3.b.c(c0Var, c0Var, pVar);
        } else if (kotlin.u.d.l.a(gVarPlus.get(kotlin.t.e.O), context.get(kotlin.t.e.O))) {
            b3 b3Var = new b3(gVarPlus, dVar);
            Object objC = kotlinx.coroutines.internal.i0.c(gVarPlus, null);
            try {
                Object objC2 = kotlinx.coroutines.f3.b.c(b3Var, b3Var, pVar);
                kotlinx.coroutines.internal.i0.a(gVarPlus, objC);
                objR0 = objC2;
            } catch (Throwable th) {
                kotlinx.coroutines.internal.i0.a(gVarPlus, objC);
                throw th;
            }
        } else {
            z0 z0Var = new z0(gVarPlus, dVar);
            kotlinx.coroutines.f3.a.e(pVar, z0Var, z0Var, null, 4, null);
            objR0 = z0Var.R0();
        }
        if (objR0 == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objR0;
    }
}
