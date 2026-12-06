package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import kotlinx.coroutines.internal.k0;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes3.dex */
public class j0<T extends k0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;
    private T[] a;

    private final T[] f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new k0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        kotlin.u.d.l.d(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((k0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void j(int i) {
        this._size = i;
    }

    private final void k(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= c()) {
                return;
            }
            T[] tArr = this.a;
            kotlin.u.d.l.c(tArr);
            int i3 = i2 + 1;
            if (i3 < c()) {
                T t2 = tArr[i3];
                kotlin.u.d.l.c(t2);
                T t3 = tArr[i2];
                kotlin.u.d.l.c(t3);
                if (((Comparable) t2).compareTo(t3) < 0) {
                    i2 = i3;
                }
            }
            T t4 = tArr[i];
            kotlin.u.d.l.c(t4);
            T t5 = tArr[i2];
            kotlin.u.d.l.c(t5);
            if (((Comparable) t4).compareTo(t5) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    private final void l(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            kotlin.u.d.l.c(tArr);
            int i2 = (i - 1) / 2;
            T t2 = tArr[i2];
            kotlin.u.d.l.c(t2);
            T t3 = tArr[i];
            kotlin.u.d.l.c(t3);
            if (((Comparable) t2).compareTo(t3) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    private final void m(int i, int i2) {
        T[] tArr = this.a;
        kotlin.u.d.l.c(tArr);
        T t2 = tArr[i2];
        kotlin.u.d.l.c(t2);
        T t3 = tArr[i];
        kotlin.u.d.l.c(t3);
        tArr[i] = t2;
        tArr[i2] = t3;
        t2.c(i);
        t3.c(i2);
    }

    public final void a(T t2) {
        if (r0.a()) {
            if (!(t2.b() == null)) {
                throw new AssertionError();
            }
        }
        t2.a(this);
        k0[] k0VarArrF = f();
        int iC = c();
        j(iC + 1);
        k0VarArrF[iC] = t2;
        t2.c(iC);
        l(iC);
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr == null) {
            return null;
        }
        return tArr[0];
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final T e() {
        T t2;
        synchronized (this) {
            t2 = (T) b();
        }
        return t2;
    }

    public final boolean g(T t2) {
        boolean z;
        synchronized (this) {
            z = true;
            if (t2.b() == null) {
                z = false;
            } else {
                int iE = t2.e();
                if (r0.a()) {
                    if (!(iE >= 0)) {
                        throw new AssertionError();
                    }
                }
                h(iE);
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    public final T h(int i) {
        if (r0.a()) {
            if (!(c() > 0)) {
                throw new AssertionError();
            }
        }
        T[] tArr = this.a;
        kotlin.u.d.l.c(tArr);
        j(c() - 1);
        if (i < c()) {
            m(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t2 = tArr[i];
                kotlin.u.d.l.c(t2);
                T t3 = tArr[i2];
                kotlin.u.d.l.c(t3);
                if (((Comparable) t2).compareTo(t3) < 0) {
                    m(i, i2);
                    l(i2);
                } else {
                    k(i);
                }
            } else {
                k(i);
            }
        }
        T t4 = tArr[c()];
        kotlin.u.d.l.c(t4);
        if (r0.a()) {
            if (!(t4.b() == this)) {
                throw new AssertionError();
            }
        }
        t4.a(null);
        t4.c(-1);
        tArr[c()] = null;
        return t4;
    }

    public final T i() {
        T t2;
        synchronized (this) {
            t2 = c() > 0 ? (T) h(0) : null;
        }
        return t2;
    }
}
