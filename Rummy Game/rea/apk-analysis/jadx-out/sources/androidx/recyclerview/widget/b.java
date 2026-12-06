package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes.dex */
class b {
    final InterfaceC0068b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f1520b = new a();
    final List<View> c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {
        long a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f1521b;

        a() {
        }

        private void c() {
            if (this.f1521b == null) {
                this.f1521b = new a();
            }
        }

        void a(int i) {
            if (i < 64) {
                this.a &= ~(1 << i);
                return;
            }
            a aVar = this.f1521b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        int b(int i) {
            a aVar = this.f1521b;
            if (aVar == null) {
                return i >= 64 ? Long.bitCount(this.a) : Long.bitCount(this.a & ((1 << i) - 1));
            }
            return i < 64 ? Long.bitCount(this.a & ((1 << i) - 1)) : aVar.b(i - 64) + Long.bitCount(this.a);
        }

        boolean d(int i) {
            if (i < 64) {
                return (this.a & (1 << i)) != 0;
            }
            c();
            return this.f1521b.d(i - 64);
        }

        void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f1521b.e(i - 64, z);
                return;
            }
            boolean z2 = (this.a & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.a;
            this.a = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f1521b != null) {
                c();
                this.f1521b.e(0, z2);
            }
        }

        boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f1521b.f(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.a & j) != 0;
            long j2 = this.a & (~j);
            this.a = j2;
            long j3 = j - 1;
            this.a = (j2 & j3) | Long.rotateRight((~j3) & j2, 1);
            a aVar = this.f1521b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1521b.f(0);
            }
            return z;
        }

        void g() {
            this.a = 0L;
            a aVar = this.f1521b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i) {
            if (i < 64) {
                this.a |= 1 << i;
            } else {
                c();
                this.f1521b.h(i - 64);
            }
        }

        public String toString() {
            if (this.f1521b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.f1521b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildHelper.java */
    interface InterfaceC0068b {
        void a(View view);

        void b();

        int c(View view);

        RecyclerView.d0 d(View view);

        void e(int i);

        void f(View view);

        void g(View view, int i);

        View getChildAt(int i);

        int getChildCount();

        void h(int i);

        void i(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0068b interfaceC0068b) {
        this.a = interfaceC0068b;
    }

    private int h(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iB = i - (i2 - this.f1520b.b(i2));
            if (iB == 0) {
                while (this.f1520b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.c.add(view);
        this.a.a(view);
    }

    private boolean t(View view) {
        if (!this.c.remove(view)) {
            return false;
        }
        this.a.f(view);
        return true;
    }

    void a(View view, int i, boolean z) {
        int childCount = i < 0 ? this.a.getChildCount() : h(i);
        this.f1520b.e(childCount, z);
        if (z) {
            l(view);
        }
        this.a.g(view, childCount);
    }

    void b(View view, boolean z) {
        a(view, -1, z);
    }

    void c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int childCount = i < 0 ? this.a.getChildCount() : h(i);
        this.f1520b.e(childCount, z);
        if (z) {
            l(view);
        }
        this.a.i(view, childCount, layoutParams);
    }

    void d(int i) {
        int iH = h(i);
        this.f1520b.f(iH);
        this.a.e(iH);
    }

    View e(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.c.get(i2);
            RecyclerView.d0 d0VarD = this.a.d(view);
            if (d0VarD.m() == i && !d0VarD.t() && !d0VarD.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i) {
        return this.a.getChildAt(h(i));
    }

    int g() {
        return this.a.getChildCount() - this.c.size();
    }

    View i(int i) {
        return this.a.getChildAt(i);
    }

    int j() {
        return this.a.getChildCount();
    }

    void k(View view) {
        int iC = this.a.c(view);
        if (iC >= 0) {
            this.f1520b.h(iC);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iC = this.a.c(view);
        if (iC == -1 || this.f1520b.d(iC)) {
            return -1;
        }
        return iC - this.f1520b.b(iC);
    }

    boolean n(View view) {
        return this.c.contains(view);
    }

    void o() {
        this.f1520b.g();
        for (int size = this.c.size() - 1; size >= 0; size--) {
            this.a.f(this.c.get(size));
            this.c.remove(size);
        }
        this.a.b();
    }

    void p(View view) {
        int iC = this.a.c(view);
        if (iC < 0) {
            return;
        }
        if (this.f1520b.f(iC)) {
            t(view);
        }
        this.a.h(iC);
    }

    void q(int i) {
        int iH = h(i);
        View childAt = this.a.getChildAt(iH);
        if (childAt == null) {
            return;
        }
        if (this.f1520b.f(iH)) {
            t(childAt);
        }
        this.a.h(iH);
    }

    boolean r(View view) {
        int iC = this.a.c(view);
        if (iC == -1) {
            t(view);
            return true;
        }
        if (!this.f1520b.d(iC)) {
            return false;
        }
        this.f1520b.f(iC);
        t(view);
        this.a.h(iC);
        return true;
    }

    void s(View view) {
        int iC = this.a.c(view);
        if (iC < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f1520b.d(iC)) {
            this.f1520b.a(iC);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f1520b.toString() + ", hidden list:" + this.c.size();
    }
}
