package kotlinx.coroutines.f3;

import kotlin.coroutines.intrinsics.c;
import kotlin.m;
import kotlin.t.d;
import kotlin.t.g;
import kotlin.t.j.a.e;
import kotlin.t.j.a.h;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlin.u.d.b0;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.i0;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final <T> void a(l<? super d<? super T>, ? extends Object> lVar, d<? super T> dVar) {
        h.a(dVar);
        try {
            g context = dVar.getContext();
            Object objC = i0.c(context, null);
            try {
                b0.c(lVar, 1);
                Object objInvoke = lVar.invoke(dVar);
                i0.a(context, objC);
                if (objInvoke != c.d()) {
                    kotlin.l.a aVar = kotlin.l.a;
                    kotlin.l.a(objInvoke);
                    dVar.resumeWith(objInvoke);
                }
            } catch (Throwable th) {
                i0.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            kotlin.l.a aVar2 = kotlin.l.a;
            Object objA = m.a(th2);
            kotlin.l.a(objA);
            dVar.resumeWith(objA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <R, T> void b(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r, d<? super T> dVar) {
        h.a(dVar);
        try {
            g context = dVar.getContext();
            Object objC = i0.c(context, null);
            try {
                b0.c(pVar, 2);
                Object objL = pVar.l(r, dVar);
                i0.a(context, objC);
                if (objL != c.d()) {
                    kotlin.l.a aVar = kotlin.l.a;
                    kotlin.l.a(objL);
                    dVar.resumeWith(objL);
                }
            } catch (Throwable th) {
                i0.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            kotlin.l.a aVar2 = kotlin.l.a;
            Object objA = m.a(th2);
            kotlin.l.a(objA);
            dVar.resumeWith(objA);
        }
    }

    public static final <T, R> Object c(c0<? super T> c0Var, R r, p<? super R, ? super d<? super T>, ? extends Object> pVar) {
        Object b0Var;
        Object objP0;
        try {
            b0.c(pVar, 2);
            b0Var = pVar.l(r, c0Var);
        } catch (Throwable th) {
            b0Var = new kotlinx.coroutines.b0(th, false, 2, null);
        }
        if (b0Var != c.d() && (objP0 = c0Var.p0(b0Var)) != h2.f6004b) {
            if (!(objP0 instanceof kotlinx.coroutines.b0)) {
                return h2.h(objP0);
            }
            Throwable th2 = ((kotlinx.coroutines.b0) objP0).a;
            d<? super T> dVar = c0Var.c;
            if (r0.d() && (dVar instanceof e)) {
                throw d0.j(th2, (e) dVar);
            }
            throw th2;
        }
        return c.d();
    }

    public static final <T, R> Object d(c0<? super T> c0Var, R r, p<? super R, ? super d<? super T>, ? extends Object> pVar) throws Throwable {
        Object b0Var;
        Object objP0;
        try {
            b0.c(pVar, 2);
            b0Var = pVar.l(r, c0Var);
        } catch (Throwable th) {
            b0Var = new kotlinx.coroutines.b0(th, false, 2, null);
        }
        if (b0Var != c.d() && (objP0 = c0Var.p0(b0Var)) != h2.f6004b) {
            if (objP0 instanceof kotlinx.coroutines.b0) {
                kotlinx.coroutines.b0 b0Var2 = (kotlinx.coroutines.b0) objP0;
                Throwable th2 = b0Var2.a;
                if (((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).a == c0Var) ? false : true) {
                    Throwable th3 = b0Var2.a;
                    d<? super T> dVar = c0Var.c;
                    if (r0.d() && (dVar instanceof e)) {
                        throw d0.j(th3, (e) dVar);
                    }
                    throw th3;
                }
                if (b0Var instanceof kotlinx.coroutines.b0) {
                    Throwable th4 = ((kotlinx.coroutines.b0) b0Var).a;
                    d<? super T> dVar2 = c0Var.c;
                    if (r0.d() && (dVar2 instanceof e)) {
                        throw d0.j(th4, (e) dVar2);
                    }
                    throw th4;
                }
            } else {
                b0Var = h2.h(objP0);
            }
            return b0Var;
        }
        return c.d();
    }
}
