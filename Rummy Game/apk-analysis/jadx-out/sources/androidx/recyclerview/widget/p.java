package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes.dex */
class p {
    final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f1554b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {
        int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1555b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1556e;

        a() {
        }

        void a(int i) {
            this.a = i | this.a;
        }

        boolean b() {
            int i = this.a;
            if ((i & 7) != 0 && (i & (c(this.d, this.f1555b) << 0)) == 0) {
                return false;
            }
            int i2 = this.a;
            if ((i2 & 112) != 0 && (i2 & (c(this.d, this.c) << 4)) == 0) {
                return false;
            }
            int i3 = this.a;
            if ((i3 & 1792) != 0 && (i3 & (c(this.f1556e, this.f1555b) << 8)) == 0) {
                return false;
            }
            int i4 = this.a;
            return (i4 & 28672) == 0 || (i4 & (c(this.f1556e, this.c) << 12)) != 0;
        }

        int c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        void d() {
            this.a = 0;
        }

        void e(int i, int i2, int i3, int i4) {
            this.f1555b = i;
            this.c = i2;
            this.d = i3;
            this.f1556e = i4;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        int a(View view);

        int b();

        int c();

        int d(View view);

        View getChildAt(int i);
    }

    p(b bVar) {
        this.a = bVar;
    }

    View a(int i, int i2, int i3, int i4) {
        int iB = this.a.b();
        int iC = this.a.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View childAt = this.a.getChildAt(i);
            this.f1554b.e(iB, iC, this.a.a(childAt), this.a.d(childAt));
            if (i3 != 0) {
                this.f1554b.d();
                this.f1554b.a(i3);
                if (this.f1554b.b()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                this.f1554b.d();
                this.f1554b.a(i4);
                if (this.f1554b.b()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }

    boolean b(View view, int i) {
        this.f1554b.e(this.a.b(), this.a.c(), this.a.a(view), this.a.d(view));
        if (i == 0) {
            return false;
        }
        this.f1554b.d();
        this.f1554b.a(i);
        return this.f1554b.b();
    }
}
