package androidx.viewpager2.a;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.R$styleable;

/* JADX INFO: compiled from: ViewPager2.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewGroup {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static boolean f1734u = true;
    private final Rect a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f1735b;
    private androidx.viewpager2.a.b c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f1736e;
    private RecyclerView.i f;
    private LinearLayoutManager g;
    private int h;
    private Parcelable i;
    RecyclerView j;
    private androidx.recyclerview.widget.k k;
    androidx.viewpager2.a.e l;
    private androidx.viewpager2.a.b m;
    private androidx.viewpager2.a.c n;
    private androidx.viewpager2.a.d o;
    private RecyclerView.l p;
    private boolean q;
    private boolean r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    e f1737t;

    /* JADX INFO: compiled from: ViewPager2.java */
    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            f fVar = f.this;
            fVar.f1736e = true;
            fVar.l.l();
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.a.f.i
        public void a(int i) {
            if (i == 0) {
                f.this.n();
            }
        }

        @Override // androidx.viewpager2.a.f.i
        public void c(int i) {
            f fVar = f.this;
            if (fVar.d != i) {
                fVar.d = i;
                fVar.f1737t.q();
            }
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.a.f.i
        public void c(int i) {
            f.this.clearFocus();
            if (f.this.hasFocus()) {
                f.this.j.requestFocus(2);
            }
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    class d implements RecyclerView.q {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) pVar).width != -1 || ((ViewGroup.MarginLayoutParams) pVar).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private abstract class e {
        private e() {
        }

        boolean a() {
            return false;
        }

        boolean b(int i) {
            return false;
        }

        boolean c(int i, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        void e(RecyclerView.Adapter<?> adapter) {
        }

        void f(RecyclerView.Adapter<?> adapter) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(androidx.viewpager2.a.b bVar, RecyclerView recyclerView) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(androidx.core.view.i0.c cVar) {
        }

        boolean k(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean l(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        void m() {
        }

        CharSequence n() {
            throw new IllegalStateException("Not implemented.");
        }

        void o(AccessibilityEvent accessibilityEvent) {
        }

        void p() {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        /* synthetic */ e(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.a.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewPager2.java */
    class C0085f extends e {
        C0085f() {
            super(f.this, null);
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean b(int i) {
            return (i == 8192 || i == 4096) && !f.this.e();
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.a.f.e
        public void j(androidx.core.view.i0.c cVar) {
            if (f.this.e()) {
                return;
            }
            cVar.S(androidx.core.view.i0.c.a.j);
            cVar.S(androidx.core.view.i0.c.a.i);
            cVar.u0(false);
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean k(int i) {
            if (b(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.a.f.e
        public CharSequence n() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private static abstract class g extends RecyclerView.i {
        private g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i, int i2) {
            a();
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void M1(RecyclerView.a0 a0Var, int[] iArr) {
            int offscreenPageLimit = f.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.M1(a0Var, iArr);
                return;
            }
            int pageSize = f.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void N0(RecyclerView.v vVar, RecyclerView.a0 a0Var, androidx.core.view.i0.c cVar) {
            super.N0(vVar, a0Var, cVar);
            f.this.f1737t.j(cVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean h1(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, Bundle bundle) {
            return f.this.f1737t.b(i) ? f.this.f1737t.k(i) : super.h1(vVar, a0Var, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    public static abstract class i {
        public void a(int i) {
        }

        public void b(int i, float f, int i2) {
        }

        public void c(int i) {
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    class j extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.view.i0.f f1739b;
        private final androidx.core.view.i0.f c;
        private RecyclerView.i d;

        /* JADX INFO: compiled from: ViewPager2.java */
        class a implements androidx.core.view.i0.f {
            a() {
            }

            @Override // androidx.core.view.i0.f
            public boolean a(View view, androidx.core.view.i0.f.a aVar) {
                j.this.v(((f) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: compiled from: ViewPager2.java */
        class b implements androidx.core.view.i0.f {
            b() {
            }

            @Override // androidx.core.view.i0.f
            public boolean a(View view, androidx.core.view.i0.f.a aVar) {
                j.this.v(((f) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: compiled from: ViewPager2.java */
        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                j.this.w();
            }
        }

        j() {
            super(f.this, null);
            this.f1739b = new a();
            this.c = new b();
        }

        private void t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int iF;
            int iF2;
            if (f.this.getAdapter() != null) {
                if (f.this.getOrientation() == 1) {
                    iF = f.this.getAdapter().f();
                } else {
                    iF2 = f.this.getAdapter().f();
                    iF = 0;
                }
                androidx.core.view.i0.c.E0(accessibilityNodeInfo).c0(androidx.core.view.i0.c.b.a(iF, iF2, false, 0));
            }
            iF = 0;
            iF2 = 0;
            androidx.core.view.i0.c.E0(accessibilityNodeInfo).c0(androidx.core.view.i0.c.b.a(iF, iF2, false, 0));
        }

        private void u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int iF;
            RecyclerView.Adapter adapter = f.this.getAdapter();
            if (adapter == null || (iF = adapter.f()) == 0 || !f.this.e()) {
                return;
            }
            if (f.this.d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (f.this.d < iF - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean c(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.a.f.e
        public void e(RecyclerView.Adapter<?> adapter) {
            w();
            if (adapter != null) {
                adapter.x(this.d);
            }
        }

        @Override // androidx.viewpager2.a.f.e
        public void f(RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.z(this.d);
            }
        }

        @Override // androidx.viewpager2.a.f.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.a.f.e
        public void h(androidx.viewpager2.a.b bVar, RecyclerView recyclerView) {
            w.y0(recyclerView, 2);
            this.d = new c();
            if (w.y(f.this) == 0) {
                w.y0(f.this, 1);
            }
        }

        @Override // androidx.viewpager2.a.f.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            t(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                u(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.a.f.e
        public boolean l(int i, Bundle bundle) {
            if (!c(i, bundle)) {
                throw new IllegalStateException();
            }
            v(i == 8192 ? f.this.getCurrentItem() - 1 : f.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.a.f.e
        public void m() {
            w();
        }

        @Override // androidx.viewpager2.a.f.e
        public void o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(f.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.a.f.e
        public void p() {
            w();
        }

        @Override // androidx.viewpager2.a.f.e
        public void q() {
            w();
        }

        @Override // androidx.viewpager2.a.f.e
        public void r() {
            w();
        }

        @Override // androidx.viewpager2.a.f.e
        public void s() {
            w();
            if (Build.VERSION.SDK_INT < 21) {
                f.this.sendAccessibilityEvent(2048);
            }
        }

        void v(int i) {
            if (f.this.e()) {
                f.this.k(i, true);
            }
        }

        void w() {
            int iF;
            f fVar = f.this;
            int i = R.id.accessibilityActionPageLeft;
            w.j0(fVar, R.id.accessibilityActionPageLeft);
            w.j0(fVar, R.id.accessibilityActionPageRight);
            w.j0(fVar, R.id.accessibilityActionPageUp);
            w.j0(fVar, R.id.accessibilityActionPageDown);
            if (f.this.getAdapter() == null || (iF = f.this.getAdapter().f()) == 0 || !f.this.e()) {
                return;
            }
            if (f.this.getOrientation() != 0) {
                if (f.this.d < iF - 1) {
                    w.l0(fVar, new androidx.core.view.i0.c.a(R.id.accessibilityActionPageDown, null), null, this.f1739b);
                }
                if (f.this.d > 0) {
                    w.l0(fVar, new androidx.core.view.i0.c.a(R.id.accessibilityActionPageUp, null), null, this.c);
                    return;
                }
                return;
            }
            boolean zD = f.this.d();
            int i2 = zD ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (zD) {
                i = R.id.accessibilityActionPageRight;
            }
            if (f.this.d < iF - 1) {
                w.l0(fVar, new androidx.core.view.i0.c.a(i2, null), null, this.f1739b);
            }
            if (f.this.d > 0) {
                w.l0(fVar, new androidx.core.view.i0.c.a(i, null), null, this.c);
            }
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    public interface k {
        void a(View view, float f);
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private class l extends androidx.recyclerview.widget.k {
        l() {
        }

        @Override // androidx.recyclerview.widget.k, androidx.recyclerview.widget.o
        public View h(RecyclerView.o oVar) {
            if (f.this.c()) {
                return null;
            }
            return super.h(oVar);
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private class m extends RecyclerView {
        m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return f.this.f1737t.d() ? f.this.f1737t.n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(f.this.d);
            accessibilityEvent.setToIndex(f.this.d);
            f.this.f1737t.o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return f.this.e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return f.this.e() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    private static class o implements Runnable {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RecyclerView f1742b;

        o(int i, RecyclerView recyclerView) {
            this.a = i;
            this.f1742b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1742b.smoothScrollToPosition(this.a);
        }
    }

    public f(Context context) {
        super(context);
        this.a = new Rect();
        this.f1735b = new Rect();
        this.c = new androidx.viewpager2.a.b(3);
        this.f1736e = false;
        this.f = new a();
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        b(context, null);
    }

    private RecyclerView.q a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        this.f1737t = f1734u ? new j() : new C0085f();
        m mVar = new m(context);
        this.j = mVar;
        mVar.setId(w.j());
        this.j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.g = hVar;
        this.j.setLayoutManager(hVar);
        this.j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.j.addOnChildAttachStateChangeListener(a());
        androidx.viewpager2.a.e eVar = new androidx.viewpager2.a.e(this);
        this.l = eVar;
        this.n = new androidx.viewpager2.a.c(this, eVar, this.j);
        l lVar = new l();
        this.k = lVar;
        lVar.b(this.j);
        this.j.addOnScrollListener(this.l);
        androidx.viewpager2.a.b bVar = new androidx.viewpager2.a.b(3);
        this.m = bVar;
        this.l.o(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.m.d(bVar2);
        this.m.d(cVar);
        this.f1737t.h(this.m, this.j);
        this.m.d(this.c);
        androidx.viewpager2.a.d dVar = new androidx.viewpager2.a.d(this.g);
        this.o = dVar;
        this.m.d(dVar);
        RecyclerView recyclerView = this.j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.x(this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        RecyclerView.Adapter adapter;
        if (this.h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.c) {
                ((androidx.viewpager2.adapter.c) adapter).b(parcelable);
            }
            this.i = null;
        }
        int iMax = Math.max(0, Math.min(this.h, adapter.f() - 1));
        this.d = iMax;
        this.h = -1;
        this.j.scrollToPosition(iMax);
        this.f1737t.m();
    }

    private void l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ViewPager2);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, R$styleable.ViewPager2, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void m(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.z(this.f);
        }
    }

    public boolean c() {
        return this.n.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        return this.j.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        return this.j.canScrollVertically(i2);
    }

    boolean d() {
        return this.g.Z() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i2 = ((n) parcelable).a;
            sparseArray.put(this.j.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.r;
    }

    public void g(i iVar) {
        this.c.d(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f1737t.a() ? this.f1737t.g() : super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.g.l2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.l.h();
    }

    public void h() {
        if (this.o.d() == null) {
            return;
        }
        double dG = this.l.g();
        int i2 = (int) dG;
        float f = (float) (dG - ((double) i2));
        this.o.b(i2, f, Math.round(getPageSize() * f));
    }

    public void j(int i2, boolean z) {
        if (c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        k(i2, z);
    }

    void k(int i2, boolean z) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.h != -1) {
                this.h = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.f() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i2, 0), adapter.f() - 1);
        if (iMin == this.d && this.l.j()) {
            return;
        }
        if (iMin == this.d && z) {
            return;
        }
        double dG = this.d;
        this.d = iMin;
        this.f1737t.q();
        if (!this.l.j()) {
            dG = this.l.g();
        }
        this.l.m(iMin, z);
        if (!z) {
            this.j.scrollToPosition(iMin);
            return;
        }
        double d3 = iMin;
        if (Math.abs(d3 - dG) <= 3.0d) {
            this.j.smoothScrollToPosition(iMin);
            return;
        }
        this.j.scrollToPosition(d3 > dG ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.j;
        recyclerView.post(new o(iMin, recyclerView));
    }

    void n() {
        androidx.recyclerview.widget.k kVar = this.k;
        if (kVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewH = kVar.h(this.g);
        if (viewH == null) {
            return;
        }
        int iH0 = this.g.h0(viewH);
        if (iH0 != this.d && getScrollState() == 0) {
            this.m.c(iH0);
        }
        this.f1736e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f1737t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        this.a.left = getPaddingLeft();
        this.a.right = (i4 - i2) - getPaddingRight();
        this.a.top = getPaddingTop();
        this.a.bottom = (i5 - i3) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.a, this.f1735b);
        RecyclerView recyclerView = this.j;
        Rect rect = this.f1735b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f1736e) {
            n();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        measureChild(this.j, i2, i3);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i2, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.h = nVar.f1741b;
        this.i = nVar.c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.a = this.j.getId();
        int i2 = this.h;
        if (i2 == -1) {
            i2 = this.d;
        }
        nVar.f1741b = i2;
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            nVar.c = parcelable;
        } else {
            Object adapter = this.j.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.c) {
                nVar.c = ((androidx.viewpager2.adapter.c) adapter).a();
            }
        }
        return nVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(f.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        return this.f1737t.c(i2, bundle) ? this.f1737t.l(i2, bundle) : super.performAccessibilityAction(i2, bundle);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.j.getAdapter();
        this.f1737t.f(adapter2);
        m(adapter2);
        this.j.setAdapter(adapter);
        this.d = 0;
        i();
        this.f1737t.e(adapter);
        f(adapter);
    }

    public void setCurrentItem(int i2) {
        j(i2, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f1737t.p();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.s = i2;
        this.j.requestLayout();
    }

    public void setOrientation(int i2) {
        this.g.y2(i2);
        this.f1737t.r();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.q) {
                this.p = this.j.getItemAnimator();
                this.q = true;
            }
            this.j.setItemAnimator(null);
        } else if (this.q) {
            this.j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        if (kVar == this.o.d()) {
            return;
        }
        this.o.e(kVar);
        h();
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.f1737t.s();
    }

    /* JADX INFO: compiled from: ViewPager2.java */
    static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1741b;
        Parcelable c;

        /* JADX INFO: compiled from: ViewPager2.java */
        static class a implements Parcelable.ClassLoaderCreator<n> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new n(parcel, classLoader) : new n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public n[] newArray(int i) {
                return new n[i];
            }
        }

        n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readInt();
            this.f1741b = parcel.readInt();
            this.c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.f1741b);
            parcel.writeParcelable(this.c, i);
        }

        n(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        n(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
