package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final <T, R> e<R> A(e<? extends T> eVar, kotlin.u.c.q<? super f<? super R>, ? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
        return p.d(eVar, qVar);
    }

    public static final <T> e<T> a(e<? extends T> eVar, int i, BufferOverflow bufferOverflow) {
        return k.a(eVar, i, bufferOverflow);
    }

    public static final <T> e<T> c(kotlin.u.c.p<? super kotlinx.coroutines.channels.q<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return h.a(pVar);
    }

    public static final <T> e<T> d(e<? extends T> eVar, kotlin.u.c.q<? super f<? super T>, ? super Throwable, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
        return n.a(eVar, qVar);
    }

    public static final <T> Object e(e<? extends T> eVar, f<? super T> fVar, kotlin.t.d<? super Throwable> dVar) {
        return n.b(eVar, fVar, dVar);
    }

    public static final Object f(e<?> eVar, kotlin.t.d<? super kotlin.q> dVar) {
        return j.a(eVar, dVar);
    }

    public static final <T> Object g(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar, kotlin.t.d<? super kotlin.q> dVar) {
        return j.b(eVar, pVar, dVar);
    }

    public static final <T> e<T> h(e<? extends T> eVar) {
        return l.a(eVar);
    }

    public static final <T> e<T> i(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar) {
        return o.a(eVar, pVar);
    }

    public static final <T> Object j(f<? super T> fVar, kotlinx.coroutines.channels.s<? extends T> sVar, kotlin.t.d<? super kotlin.q> dVar) {
        return i.b(fVar, sVar, dVar);
    }

    public static final void k(f<?> fVar) {
        m.b(fVar);
    }

    public static final <T> Object l(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar, kotlin.t.d<? super T> dVar) {
        return q.a(eVar, pVar, dVar);
    }

    public static final <T> e<T> m(kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return h.b(pVar);
    }

    public static final <T1, T2, R> e<R> n(e<? extends T1> eVar, e<? extends T2> eVar2, kotlin.u.c.q<? super T1, ? super T2, ? super kotlin.t.d<? super R>, ? extends Object> qVar) {
        return t.b(eVar, eVar2, qVar);
    }

    public static final <T> e<T> o(T t2) {
        return h.c(t2);
    }

    public static final <T> z1 p(e<? extends T> eVar, o0 o0Var) {
        return j.c(eVar, o0Var);
    }

    public static final <T, R> e<R> q(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super R>, ? extends Object> pVar) {
        return p.a(eVar, pVar);
    }

    public static final <T> e<T> r(Iterable<? extends e<? extends T>> iterable) {
        return p.b(iterable);
    }

    public static final <T> e<T> s(e<? extends T>... eVarArr) {
        return p.c(eVarArr);
    }

    public static final <T> e<T> t(e<? extends T> eVar, kotlin.u.c.q<? super f<? super T>, ? super Throwable, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
        return m.d(eVar, qVar);
    }

    public static final <T> e<T> u(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return s.a(eVar, pVar);
    }

    public static final <T> e<T> v(e<? extends T> eVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return m.e(eVar, pVar);
    }

    public static final <T> x<T> w(x<? extends T> xVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return r.c(xVar, pVar);
    }

    public static final <T, R> e<R> x(e<? extends T> eVar, R r, kotlin.u.c.q<? super R, ? super T, ? super kotlin.t.d<? super R>, ? extends Object> qVar) {
        return s.b(eVar, r, qVar);
    }

    public static final <T> x<T> y(e<? extends T> eVar, o0 o0Var, c0 c0Var, int i) {
        return r.d(eVar, o0Var, c0Var, i);
    }
}
