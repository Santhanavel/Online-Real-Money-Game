package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements i.a {
    private androidx.core.util.e<b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f1517b;
    final ArrayList<b> c;
    final InterfaceC0067a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f1518e;
    final boolean f;
    final i g;
    private int h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0067a {
        void a(int i, int i2);

        void b(b bVar);

        void c(int i, int i2, Object obj);

        void d(b bVar);

        RecyclerView.d0 e(int i);

        void f(int i, int i2);

        void g(int i, int i2);

        void h(int i, int i2);
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1519b;
        Object c;
        int d;

        b(int i, int i2, int i3, Object obj) {
            this.a = i;
            this.f1519b = i2;
            this.d = i3;
            this.c = obj;
        }

        String a() {
            int i = this.a;
            if (i == 1) {
                return "add";
            }
            if (i == 2) {
                return "rm";
            }
            if (i != 4) {
                return i != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.a;
            if (i != bVar.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.f1519b) == 1 && this.d == bVar.f1519b && this.f1519b == bVar.d) {
                return true;
            }
            if (this.d != bVar.d || this.f1519b != bVar.f1519b) {
                return false;
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.c)) {
                    return false;
                }
            } else if (bVar.c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.f1519b) * 31) + this.d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f1519b + "c:" + this.d + ",p:" + this.c + "]";
        }
    }

    a(InterfaceC0067a interfaceC0067a) {
        this(interfaceC0067a, false);
    }

    private void c(b bVar) {
        t(bVar);
    }

    private void d(b bVar) {
        t(bVar);
    }

    private void f(b bVar) {
        boolean z;
        byte b2;
        int i = bVar.f1519b;
        int i2 = bVar.d + i;
        byte b3 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.d.e(i3) != null || h(i3)) {
                if (b3 == 0) {
                    k(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 1;
            } else {
                if (b3 == 1) {
                    t(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b3 = b2;
        }
        if (i4 != bVar.d) {
            a(bVar);
            bVar = b(2, i, i4, null);
        }
        if (b3 == 0) {
            k(bVar);
        } else {
            t(bVar);
        }
    }

    private void g(b bVar) {
        int i = bVar.f1519b;
        int i2 = bVar.d + i;
        int i3 = i;
        byte b2 = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.d.e(i) != null || h(i)) {
                if (b2 == 0) {
                    k(b(4, i3, i4, bVar.c));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 1;
            } else {
                if (b2 == 1) {
                    t(b(4, i3, i4, bVar.c));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 0;
            }
            i4++;
            i++;
        }
        if (i4 != bVar.d) {
            Object obj = bVar.c;
            a(bVar);
            bVar = b(4, i3, i4, obj);
        }
        if (b2 == 0) {
            k(bVar);
        } else {
            t(bVar);
        }
    }

    private boolean h(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                if (n(bVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1519b;
                int i5 = bVar.d + i4;
                while (i4 < i5) {
                    if (n(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i;
        int i2 = bVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iX = x(bVar.f1519b, i2);
        int i3 = bVar.f1519b;
        int i4 = bVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.d; i6++) {
            int iX2 = x(bVar.f1519b + (i * i6), bVar.a);
            int i7 = bVar.a;
            if (i7 == 2 ? iX2 == iX : i7 == 4 && iX2 == iX + 1) {
                i5++;
            } else {
                b bVarB = b(bVar.a, iX, i5, bVar.c);
                l(bVarB, i3);
                a(bVarB);
                if (bVar.a == 4) {
                    i3 += i5;
                }
                iX = iX2;
                i5 = 1;
            }
        }
        Object obj = bVar.c;
        a(bVar);
        if (i5 > 0) {
            b bVarB2 = b(bVar.a, iX, i5, obj);
            l(bVarB2, i3);
            a(bVarB2);
        }
    }

    private void t(b bVar) {
        this.c.add(bVar);
        int i = bVar.a;
        if (i == 1) {
            this.d.g(bVar.f1519b, bVar.d);
            return;
        }
        if (i == 2) {
            this.d.f(bVar.f1519b, bVar.d);
            return;
        }
        if (i == 4) {
            this.d.c(bVar.f1519b, bVar.d, bVar.c);
        } else {
            if (i == 8) {
                this.d.a(bVar.f1519b, bVar.d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int x(int i, int i2) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            b bVar = this.c.get(size);
            int i3 = bVar.a;
            if (i3 == 8) {
                int i4 = bVar.f1519b;
                int i5 = bVar.d;
                if (i4 >= i5) {
                    i5 = i4;
                    i4 = i5;
                }
                if (i < i4 || i > i5) {
                    int i6 = bVar.f1519b;
                    if (i < i6) {
                        if (i2 == 1) {
                            bVar.f1519b = i6 + 1;
                            bVar.d++;
                        } else if (i2 == 2) {
                            bVar.f1519b = i6 - 1;
                            bVar.d--;
                        }
                    }
                } else {
                    int i7 = bVar.f1519b;
                    if (i4 == i7) {
                        if (i2 == 1) {
                            bVar.d++;
                        } else if (i2 == 2) {
                            bVar.d--;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            bVar.f1519b = i7 + 1;
                        } else if (i2 == 2) {
                            bVar.f1519b = i7 - 1;
                        }
                        i--;
                    }
                }
            } else {
                int i8 = bVar.f1519b;
                if (i8 <= i) {
                    if (i3 == 1) {
                        i -= bVar.d;
                    } else if (i3 == 2) {
                        i += bVar.d;
                    }
                } else if (i2 == 1) {
                    bVar.f1519b = i8 + 1;
                } else if (i2 == 2) {
                    bVar.f1519b = i8 - 1;
                }
            }
        }
        for (int size2 = this.c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.c.get(size2);
            if (bVar2.a == 8) {
                int i9 = bVar2.d;
                if (i9 == bVar2.f1519b || i9 < 0) {
                    this.c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.d <= 0) {
                this.c.remove(size2);
                a(bVar2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.i.a
    public void a(b bVar) {
        if (this.f) {
            return;
        }
        bVar.c = null;
        this.a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.i.a
    public b b(int i, int i2, int i3, Object obj) {
        b bVarB = this.a.b();
        if (bVarB == null) {
            return new b(i, i2, i3, obj);
        }
        bVarB.a = i;
        bVarB.f1519b = i2;
        bVarB.d = i3;
        bVarB.c = obj;
        return bVarB;
    }

    public int e(int i) {
        int size = this.f1517b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1517b.get(i2);
            int i3 = bVar.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = bVar.f1519b;
                    if (i4 <= i) {
                        int i5 = bVar.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = bVar.f1519b;
                    if (i6 == i) {
                        i = bVar.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (bVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (bVar.f1519b <= i) {
                i += bVar.d;
            }
        }
        return i;
    }

    void i() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.d.d(this.c.get(i));
        }
        v(this.c);
        this.h = 0;
    }

    void j() {
        i();
        int size = this.f1517b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1517b.get(i);
            int i2 = bVar.a;
            if (i2 == 1) {
                this.d.d(bVar);
                this.d.g(bVar.f1519b, bVar.d);
            } else if (i2 == 2) {
                this.d.d(bVar);
                this.d.h(bVar.f1519b, bVar.d);
            } else if (i2 == 4) {
                this.d.d(bVar);
                this.d.c(bVar.f1519b, bVar.d, bVar.c);
            } else if (i2 == 8) {
                this.d.d(bVar);
                this.d.a(bVar.f1519b, bVar.d);
            }
            Runnable runnable = this.f1518e;
            if (runnable != null) {
                runnable.run();
            }
        }
        v(this.f1517b);
        this.h = 0;
    }

    void l(b bVar, int i) {
        this.d.b(bVar);
        int i2 = bVar.a;
        if (i2 == 2) {
            this.d.h(i, bVar.d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.d.c(i, bVar.d, bVar.c);
        }
    }

    int m(int i) {
        return n(i, 0);
    }

    int n(int i, int i2) {
        int size = this.c.size();
        while (i2 < size) {
            b bVar = this.c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                int i4 = bVar.f1519b;
                if (i4 == i) {
                    i = bVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1519b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    boolean o(int i) {
        return (i & this.h) != 0;
    }

    boolean p() {
        return this.f1517b.size() > 0;
    }

    boolean q() {
        return (this.c.isEmpty() || this.f1517b.isEmpty()) ? false : true;
    }

    boolean r(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f1517b.add(b(1, i, i2, null));
        this.h |= 1;
        return this.f1517b.size() == 1;
    }

    boolean s(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f1517b.add(b(2, i, i2, null));
        this.h |= 2;
        return this.f1517b.size() == 1;
    }

    void u() {
        this.g.b(this.f1517b);
        int size = this.f1517b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1517b.get(i);
            int i2 = bVar.a;
            if (i2 == 1) {
                c(bVar);
            } else if (i2 == 2) {
                f(bVar);
            } else if (i2 == 4) {
                g(bVar);
            } else if (i2 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f1518e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f1517b.clear();
    }

    void v(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a(list.get(i));
        }
        list.clear();
    }

    void w() {
        v(this.f1517b);
        v(this.c);
        this.h = 0;
    }

    a(InterfaceC0067a interfaceC0067a, boolean z) {
        this.a = new Pools$SimplePool(30);
        this.f1517b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.h = 0;
        this.d = interfaceC0067a;
        this.f = z;
        this.g = new i(this);
    }
}
