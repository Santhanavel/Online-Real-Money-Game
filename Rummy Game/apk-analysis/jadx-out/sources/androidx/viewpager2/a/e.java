package androidx.viewpager2.a;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: ScrollEventAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.t {
    private f.i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f1731b;
    private final RecyclerView c;
    private final LinearLayoutManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1732e;
    private int f;
    private a g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    /* JADX INFO: compiled from: ScrollEventAdapter.java */
    private static final class a {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1733b;
        int c;

        a() {
        }

        void a() {
            this.a = -1;
            this.f1733b = 0.0f;
            this.c = 0;
        }
    }

    e(f fVar) {
        this.f1731b = fVar;
        RecyclerView recyclerView = fVar.j;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new a();
        n();
    }

    private void c(int i, float f, int i2) {
        f.i iVar = this.a;
        if (iVar != null) {
            iVar.b(i, f, i2);
        }
    }

    private void d(int i) {
        f.i iVar = this.a;
        if (iVar != null) {
            iVar.c(i);
        }
    }

    private void e(int i) {
        if ((this.f1732e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        f.i iVar = this.a;
        if (iVar != null) {
            iVar.a(i);
        }
    }

    private int f() {
        return this.d.Y1();
    }

    private boolean k() {
        int i = this.f1732e;
        return i == 1 || i == 4;
    }

    private void n() {
        this.f1732e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    private void p(boolean z) {
        this.m = z;
        this.f1732e = z ? 4 : 1;
        int i = this.i;
        if (i != -1) {
            this.h = i;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = f();
        }
        e(1);
    }

    private void q() {
        int top;
        a aVar = this.g;
        int iY1 = this.d.Y1();
        aVar.a = iY1;
        if (iY1 == -1) {
            aVar.a();
            return;
        }
        View viewC = this.d.C(iY1);
        if (viewC == null) {
            aVar.a();
            return;
        }
        int iA0 = this.d.a0(viewC);
        int iJ0 = this.d.j0(viewC);
        int iM0 = this.d.m0(viewC);
        int iH = this.d.H(viewC);
        ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iA0 += marginLayoutParams.leftMargin;
            iJ0 += marginLayoutParams.rightMargin;
            iM0 += marginLayoutParams.topMargin;
            iH += marginLayoutParams.bottomMargin;
        }
        int height = viewC.getHeight() + iM0 + iH;
        int width = viewC.getWidth() + iA0 + iJ0;
        if (this.d.l2() == 0) {
            top = (viewC.getLeft() - iA0) - this.c.getPaddingLeft();
            if (this.f1731b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewC.getTop() - iM0) - this.c.getPaddingTop();
        }
        int i = -top;
        aVar.c = i;
        if (i >= 0) {
            aVar.f1733b = height == 0 ? 0.0f : i / height;
        } else {
            if (!new androidx.viewpager2.a.a(this.d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f1732e == 1 && this.f == 1) && i == 1) {
            p(false);
            return;
        }
        if (k() && i == 2) {
            if (this.k) {
                e(2);
                this.j = true;
                return;
            }
            return;
        }
        if (k() && i == 0) {
            q();
            if (this.k) {
                a aVar = this.g;
                if (aVar.c == 0) {
                    int i2 = this.h;
                    int i3 = aVar.a;
                    if (i2 != i3) {
                        d(i3);
                    }
                } else {
                    z = false;
                }
            } else {
                int i4 = this.g.a;
                if (i4 != -1) {
                    c(i4, 0.0f, 0);
                }
            }
            if (z) {
                e(0);
                n();
            }
        }
        if (this.f1732e == 2 && i == 0 && this.l) {
            q();
            a aVar2 = this.g;
            if (aVar2.c == 0) {
                int i5 = this.i;
                int i6 = aVar2.a;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    d(i6);
                }
                e(0);
                n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        int i3;
        this.k = true;
        q();
        if (this.j) {
            this.j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    z = (i < 0) == this.f1731b.d();
                }
            }
            if (z) {
                a aVar = this.g;
                if (aVar.c != 0) {
                    i3 = aVar.a + 1;
                } else {
                    i3 = this.g.a;
                }
            } else {
                i3 = this.g.a;
            }
            this.i = i3;
            if (this.h != i3) {
                d(i3);
            }
        } else if (this.f1732e == 0) {
            int i4 = this.g.a;
            if (i4 == -1) {
                i4 = 0;
            }
            d(i4);
        }
        int i5 = this.g.a;
        if (i5 == -1) {
            i5 = 0;
        }
        a aVar2 = this.g;
        c(i5, aVar2.f1733b, aVar2.c);
        int i6 = this.g.a;
        int i7 = this.i;
        if ((i6 == i7 || i7 == -1) && this.g.c == 0 && this.f != 1) {
            e(0);
            n();
        }
    }

    double g() {
        q();
        a aVar = this.g;
        return ((double) aVar.a) + ((double) aVar.f1733b);
    }

    int h() {
        return this.f;
    }

    boolean i() {
        return this.m;
    }

    boolean j() {
        return this.f == 0;
    }

    void l() {
        this.l = true;
    }

    void m(int i, boolean z) {
        this.f1732e = z ? 2 : 3;
        this.m = false;
        boolean z2 = this.i != i;
        this.i = i;
        e(2);
        if (z2) {
            d(i);
        }
    }

    void o(f.i iVar) {
        this.a = iVar;
    }
}
