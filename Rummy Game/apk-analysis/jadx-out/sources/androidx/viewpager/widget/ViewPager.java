package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.g0;
import androidx.core.view.q;
import androidx.core.view.w;
import androidx.recyclerview.widget.RecyclerView;
import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    static final int[] u0 = {R.attr.layout_gravity};
    private static final Comparator<f> v0 = new a();
    private static final Interpolator w0 = new b();
    private static final n x0 = new n();
    private int A;
    private int B;
    private float C;
    private float S;
    private float T;
    private float U;
    private int V;
    private VelocityTracker W;
    private int a;
    private int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<f> f1717b;
    private int b0;
    private final f c;
    private int c0;
    private final Rect d;
    private int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f1718e;
    private boolean e0;
    int f;
    private EdgeEffect f0;
    private int g;
    private EdgeEffect g0;
    private Parcelable h;
    private boolean h0;
    private ClassLoader i;
    private boolean i0;
    private Scroller j;
    private int j0;
    private boolean k;
    private List<j> k0;
    private l l;
    private j l0;
    private int m;
    private j m0;
    private Drawable n;
    private List<i> n0;
    private int o;
    private k o0;
    private int p;
    private int p0;
    private float q;
    private int q0;
    private float r;
    private ArrayList<View> r0;
    private int s;
    private final Runnable s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1719t;
    private int t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1720u;
    private boolean v;
    private int w;
    private boolean x;
    private boolean y;
    private int z;

    static class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f1722b - fVar2.f1722b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f3 = f - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.E();
        }
    }

    class d implements q {
        private final Rect a = new Rect();

        d() {
        }

        @Override // androidx.core.view.q
        public g0 a(View view, g0 g0Var) {
            g0 g0VarB0 = w.b0(view, g0Var);
            if (g0VarB0.n()) {
                return g0VarB0;
            }
            Rect rect = this.a;
            rect.left = g0VarB0.i();
            rect.top = g0VarB0.k();
            rect.right = g0VarB0.j();
            rect.bottom = g0VarB0.h();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                g0 g0VarG = w.g(ViewPager.this.getChildAt(i), g0VarB0);
                rect.left = Math.min(g0VarG.i(), rect.left);
                rect.top = Math.min(g0VarG.k(), rect.top);
                rect.right = Math.min(g0VarG.j(), rect.right);
                rect.bottom = Math.min(g0VarG.h(), rect.bottom);
            }
            return g0VarB0.o(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1722b;
        boolean c;
        float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f1723e;

        f() {
        }
    }

    class h extends androidx.core.view.a {
        h() {
        }

        private boolean a() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f1718e;
            return aVar != null && aVar.d() > 1;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(a());
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f1718e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.d());
            accessibilityEvent.setFromIndex(ViewPager.this.f);
            accessibilityEvent.setToIndex(ViewPager.this.f);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
            super.onInitializeAccessibilityNodeInfo(view, cVar);
            cVar.a0(ViewPager.class.getName());
            cVar.u0(a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                cVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                cVar.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f + 1);
                return true;
            }
            if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f - 1);
            return true;
        }
    }

    public interface i {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    public interface j {
        void a(int i, float f, int i2);

        void b(int i);

        void c(int i);
    }

    public interface k {
        void a(View view, float f);
    }

    private class l extends DataSetObserver {
        l() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.h();
        }
    }

    public static class m extends androidx.customview.a.a {
        public static final Parcelable.Creator<m> CREATOR = new a();
        int c;
        Parcelable d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ClassLoader f1726e;

        static class a implements Parcelable.ClassLoaderCreator<m> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public m createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new m(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public m[] newArray(int i) {
                return new m[i];
            }
        }

        public m(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.c + "}";
        }

        @Override // androidx.customview.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.d, i);
        }

        m(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? m.class.getClassLoader() : classLoader;
            this.c = parcel.readInt();
            this.d = parcel.readParcelable(classLoader);
            this.f1726e = classLoader;
        }
    }

    static class n implements Comparator<View> {
        n() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z = gVar.a;
            if (z != gVar2.a) {
                return z ? 1 : -1;
            }
            return gVar.f1725e - gVar2.f1725e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1717b = new ArrayList<>();
        this.c = new f();
        this.d = new Rect();
        this.g = -1;
        this.h = null;
        this.i = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.V = -1;
        this.h0 = true;
        this.s0 = new c();
        this.t0 = 0;
        v();
    }

    private boolean C(int i2) {
        if (this.f1717b.size() == 0) {
            if (this.h0) {
                return false;
            }
            this.i0 = false;
            y(0, 0.0f, 0);
            if (this.i0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarT = t();
        int clientWidth = getClientWidth();
        int i3 = this.m;
        int i4 = clientWidth + i3;
        float f3 = clientWidth;
        int i5 = fVarT.f1722b;
        float f4 = ((i2 / f3) - fVarT.f1723e) / (fVarT.d + (i3 / f3));
        this.i0 = false;
        y(i5, f4, (int) (i4 * f4));
        if (this.i0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean D(float f3) {
        boolean z;
        boolean z2;
        float f4 = this.C - f3;
        this.C = f3;
        float scrollX = getScrollX() + f4;
        float clientWidth = getClientWidth();
        float f5 = this.q * clientWidth;
        float f6 = this.r * clientWidth;
        boolean z3 = false;
        f fVar = this.f1717b.get(0);
        ArrayList<f> arrayList = this.f1717b;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f1722b != 0) {
            f5 = fVar.f1723e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (fVar2.f1722b != this.f1718e.d() - 1) {
            f6 = fVar2.f1723e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f5) {
            if (z) {
                this.f0.onPull(Math.abs(f5 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        } else if (scrollX > f6) {
            if (z2) {
                this.g0.onPull(Math.abs(scrollX - f6) / clientWidth);
                z3 = true;
            }
            scrollX = f6;
        }
        int i2 = (int) scrollX;
        this.C += scrollX - i2;
        scrollTo(i2, getScrollY());
        C(i2);
        return z3;
    }

    private void G(int i2, int i3, int i4, int i5) {
        if (i3 > 0 && !this.f1717b.isEmpty()) {
            if (!this.j.isFinished()) {
                this.j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)), getScrollY());
                return;
            }
        }
        f fVarU = u(this.f);
        int iMin = (int) ((fVarU != null ? Math.min(fVarU.f1723e, this.r) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            g(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void H() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((g) getChildAt(i2).getLayoutParams()).a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    private void K(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean L() {
        this.V = -1;
        o();
        this.f0.onRelease();
        this.g0.onRelease();
        return this.f0.isFinished() || this.g0.isFinished();
    }

    private void M(int i2, boolean z, int i3, boolean z2) {
        f fVarU = u(i2);
        int clientWidth = fVarU != null ? (int) (getClientWidth() * Math.max(this.q, Math.min(fVarU.f1723e, this.r))) : 0;
        if (z) {
            Q(clientWidth, 0, i3);
            if (z2) {
                k(i2);
                return;
            }
            return;
        }
        if (z2) {
            k(i2);
        }
        g(false);
        scrollTo(clientWidth, 0);
        C(clientWidth);
    }

    private void R() {
        if (this.q0 != 0) {
            ArrayList<View> arrayList = this.r0;
            if (arrayList == null) {
                this.r0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.r0.add(getChildAt(i2));
            }
            Collections.sort(this.r0, x0);
        }
    }

    private void e(f fVar, int i2, f fVar2) {
        int i3;
        int i4;
        f fVar3;
        f fVar4;
        int iD = this.f1718e.d();
        int clientWidth = getClientWidth();
        float f3 = clientWidth > 0 ? this.m / clientWidth : 0.0f;
        if (fVar2 != null) {
            int i5 = fVar2.f1722b;
            int i6 = fVar.f1722b;
            if (i5 < i6) {
                int i7 = 0;
                float fG = fVar2.f1723e + fVar2.d + f3;
                while (true) {
                    i5++;
                    if (i5 > fVar.f1722b || i7 >= this.f1717b.size()) {
                        break;
                    }
                    f fVar5 = this.f1717b.get(i7);
                    while (true) {
                        fVar4 = fVar5;
                        if (i5 <= fVar4.f1722b || i7 >= this.f1717b.size() - 1) {
                            break;
                        }
                        i7++;
                        fVar5 = this.f1717b.get(i7);
                    }
                    while (i5 < fVar4.f1722b) {
                        fG += this.f1718e.g(i5) + f3;
                        i5++;
                    }
                    fVar4.f1723e = fG;
                    fG += fVar4.d + f3;
                }
            } else if (i5 > i6) {
                int size = this.f1717b.size() - 1;
                float fG2 = fVar2.f1723e;
                while (true) {
                    i5--;
                    if (i5 < fVar.f1722b || size < 0) {
                        break;
                    }
                    f fVar6 = this.f1717b.get(size);
                    while (true) {
                        fVar3 = fVar6;
                        if (i5 >= fVar3.f1722b || size <= 0) {
                            break;
                        }
                        size--;
                        fVar6 = this.f1717b.get(size);
                    }
                    while (i5 > fVar3.f1722b) {
                        fG2 -= this.f1718e.g(i5) + f3;
                        i5--;
                    }
                    fG2 -= fVar3.d + f3;
                    fVar3.f1723e = fG2;
                }
            }
        }
        int size2 = this.f1717b.size();
        float fG3 = fVar.f1723e;
        int i8 = fVar.f1722b;
        int i9 = i8 - 1;
        this.q = i8 == 0 ? fG3 : -3.4028235E38f;
        int i10 = iD - 1;
        this.r = fVar.f1722b == i10 ? (fVar.f1723e + fVar.d) - 1.0f : Float.MAX_VALUE;
        int i11 = i2 - 1;
        while (i11 >= 0) {
            f fVar7 = this.f1717b.get(i11);
            while (true) {
                i4 = fVar7.f1722b;
                if (i9 <= i4) {
                    break;
                }
                fG3 -= this.f1718e.g(i9) + f3;
                i9--;
            }
            fG3 -= fVar7.d + f3;
            fVar7.f1723e = fG3;
            if (i4 == 0) {
                this.q = fG3;
            }
            i11--;
            i9--;
        }
        float fG4 = fVar.f1723e + fVar.d + f3;
        int i12 = fVar.f1722b + 1;
        int i13 = i2 + 1;
        while (i13 < size2) {
            f fVar8 = this.f1717b.get(i13);
            while (true) {
                i3 = fVar8.f1722b;
                if (i12 >= i3) {
                    break;
                }
                fG4 += this.f1718e.g(i12) + f3;
                i12++;
            }
            if (i3 == i10) {
                this.r = (fVar8.d + fG4) - 1.0f;
            }
            fVar8.f1723e = fG4;
            fG4 += fVar8.d + f3;
            i13++;
            i12++;
        }
    }

    private void g(boolean z) {
        boolean z2 = this.t0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.j.isFinished()) {
                this.j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.j.getCurrX();
                int currY = this.j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        C(currX);
                    }
                }
            }
        }
        this.v = false;
        for (int i2 = 0; i2 < this.f1717b.size(); i2++) {
            f fVar = this.f1717b.get(i2);
            if (fVar.c) {
                fVar.c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                w.h0(this, this.s0);
            } else {
                this.s0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int i(int i2, float f3, int i3, int i4) {
        if (Math.abs(i4) <= this.c0 || Math.abs(i3) <= this.a0) {
            i2 += (int) (f3 + (i2 >= this.f ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.f1717b.size() <= 0) {
            return i2;
        }
        f fVar = this.f1717b.get(0);
        ArrayList<f> arrayList = this.f1717b;
        return Math.max(fVar.f1722b, Math.min(i2, arrayList.get(arrayList.size() - 1).f1722b));
    }

    private void j(int i2, float f3, int i3) {
        j jVar = this.l0;
        if (jVar != null) {
            jVar.a(i2, f3, i3);
        }
        List<j> list = this.k0;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                j jVar2 = this.k0.get(i4);
                if (jVar2 != null) {
                    jVar2.a(i2, f3, i3);
                }
            }
        }
        j jVar3 = this.m0;
        if (jVar3 != null) {
            jVar3.a(i2, f3, i3);
        }
    }

    private void k(int i2) {
        j jVar = this.l0;
        if (jVar != null) {
            jVar.c(i2);
        }
        List<j> list = this.k0;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                j jVar2 = this.k0.get(i3);
                if (jVar2 != null) {
                    jVar2.c(i2);
                }
            }
        }
        j jVar3 = this.m0;
        if (jVar3 != null) {
            jVar3.c(i2);
        }
    }

    private void l(int i2) {
        j jVar = this.l0;
        if (jVar != null) {
            jVar.b(i2);
        }
        List<j> list = this.k0;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                j jVar2 = this.k0.get(i3);
                if (jVar2 != null) {
                    jVar2.b(i2);
                }
            }
        }
        j jVar3 = this.m0;
        if (jVar3 != null) {
            jVar3.b(i2);
        }
    }

    private void n(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            getChildAt(i2).setLayerType(z ? this.p0 : 0, null);
        }
    }

    private void o() {
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.W;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.W = null;
        }
    }

    private Rect q(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f1720u != z) {
            this.f1720u = z;
        }
    }

    private f t() {
        int i2;
        int clientWidth = getClientWidth();
        float f3 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f4 = clientWidth > 0 ? this.m / clientWidth : 0.0f;
        f fVar = null;
        float f5 = 0.0f;
        int i3 = -1;
        int i4 = 0;
        boolean z = true;
        while (i4 < this.f1717b.size()) {
            f fVar2 = this.f1717b.get(i4);
            if (!z && fVar2.f1722b != (i2 = i3 + 1)) {
                fVar2 = this.c;
                fVar2.f1723e = f3 + f5 + f4;
                fVar2.f1722b = i2;
                fVar2.d = this.f1718e.g(i2);
                i4--;
            }
            f3 = fVar2.f1723e;
            float f6 = fVar2.d + f3 + f4;
            if (!z && scrollX < f3) {
                return fVar;
            }
            if (scrollX < f6 || i4 == this.f1717b.size() - 1) {
                return fVar2;
            }
            i3 = fVar2.f1722b;
            f5 = fVar2.d;
            i4++;
            fVar = fVar2;
            z = false;
        }
        return fVar;
    }

    private static boolean w(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean x(float f3, float f4) {
        return (f3 < ((float) this.A) && f4 > 0.0f) || (f3 > ((float) (getWidth() - this.A)) && f4 < 0.0f);
    }

    private void z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.V) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.C = motionEvent.getX(i2);
            this.V = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.W;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean A() {
        int i2 = this.f;
        if (i2 <= 0) {
            return false;
        }
        N(i2 - 1, true);
        return true;
    }

    boolean B() {
        androidx.viewpager.widget.a aVar = this.f1718e;
        if (aVar == null || this.f >= aVar.d() - 1) {
            return false;
        }
        N(this.f + 1, true);
        return true;
    }

    void E() {
        F(this.f);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f7 A[PHI: r7 r10 r15
  0x00f7: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00f7: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00f7: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    void F(int i2) {
        f fVarU;
        String hexString;
        f fVarA;
        f fVarS;
        f fVar;
        int i3 = this.f;
        if (i3 != i2) {
            fVarU = u(i3);
            this.f = i2;
        } else {
            fVarU = null;
        }
        if (this.f1718e == null) {
            R();
            return;
        }
        if (this.v) {
            R();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f1718e.r(this);
        int i4 = this.w;
        int iMax = Math.max(0, this.f - i4);
        int iD = this.f1718e.d();
        int iMin = Math.min(iD - 1, this.f + i4);
        if (iD != this.a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.a + ", found: " + iD + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f1718e.getClass());
        }
        int i5 = 0;
        while (true) {
            if (i5 < this.f1717b.size()) {
                fVarA = this.f1717b.get(i5);
                int i6 = fVarA.f1722b;
                int i7 = this.f;
                if (i6 >= i7) {
                    if (i6 != i7) {
                        break;
                    } else {
                        break;
                    }
                }
                i5++;
            }
            fVarA = null;
            break;
        }
        if (fVarA == null && iD > 0) {
            fVarA = a(this.f, i5);
        }
        if (fVarA != null) {
            int i8 = i5 - 1;
            f fVar2 = i8 >= 0 ? this.f1717b.get(i8) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVarA.d) + (getPaddingLeft() / clientWidth);
            float f3 = 0.0f;
            for (int i9 = this.f - 1; i9 >= 0; i9--) {
                if (f3 < paddingLeft || i9 >= iMax) {
                    if (fVar2 == null || i9 != fVar2.f1722b) {
                        f3 += a(i9, i8 + 1).d;
                        i5++;
                        if (i8 >= 0) {
                            fVar = this.f1717b.get(i8);
                        } else {
                            fVar = null;
                        }
                    } else {
                        f3 += fVar2.d;
                        i8--;
                        if (i8 >= 0) {
                            fVar = this.f1717b.get(i8);
                        } else {
                            fVar = null;
                        }
                    }
                    fVar2 = fVar;
                } else {
                    if (fVar2 == null) {
                        break;
                    }
                    if (i9 == fVar2.f1722b && !fVar2.c) {
                        this.f1717b.remove(i8);
                        this.f1718e.a(this, i9, fVar2.a);
                        i8--;
                        i5--;
                        if (i8 >= 0) {
                            fVar = this.f1717b.get(i8);
                        } else {
                            fVar = null;
                        }
                        fVar2 = fVar;
                    }
                }
            }
            float f4 = fVarA.d;
            int i10 = i5 + 1;
            if (f4 < 2.0f) {
                f fVar3 = i10 < this.f1717b.size() ? this.f1717b.get(i10) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i11 = this.f;
                while (true) {
                    i11++;
                    if (i11 >= iD) {
                        break;
                    }
                    if (f4 >= paddingRight && i11 > iMin) {
                        if (fVar3 == null) {
                            break;
                        }
                        if (i11 == fVar3.f1722b && !fVar3.c) {
                            this.f1717b.remove(i10);
                            this.f1718e.a(this, i11, fVar3.a);
                            if (i10 < this.f1717b.size()) {
                                fVar3 = this.f1717b.get(i10);
                            }
                        }
                    } else if (fVar3 == null || i11 != fVar3.f1722b) {
                        f fVarA2 = a(i11, i10);
                        i10++;
                        f4 += fVarA2.d;
                        fVar3 = i10 < this.f1717b.size() ? this.f1717b.get(i10) : null;
                    } else {
                        f4 += fVar3.d;
                        i10++;
                        if (i10 < this.f1717b.size()) {
                            fVar3 = this.f1717b.get(i10);
                        }
                    }
                }
            }
            e(fVarA, i5, fVarU);
            this.f1718e.o(this, this.f, fVarA.a);
        }
        this.f1718e.c(this);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            g gVar = (g) childAt.getLayoutParams();
            gVar.f = i12;
            if (!gVar.a && gVar.c == 0.0f && (fVarS = s(childAt)) != null) {
                gVar.c = fVarS.d;
                gVar.f1725e = fVarS.f1722b;
            }
        }
        R();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            f fVarR = viewFindFocus != null ? r(viewFindFocus) : null;
            if (fVarR == null || fVarR.f1722b != this.f) {
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt2 = getChildAt(i13);
                    f fVarS2 = s(childAt2);
                    if (fVarS2 != null && fVarS2.f1722b == this.f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void I(i iVar) {
        List<i> list = this.n0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void J(j jVar) {
        List<j> list = this.k0;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void N(int i2, boolean z) {
        this.v = false;
        O(i2, z, false);
    }

    void O(int i2, boolean z, boolean z2) {
        P(i2, z, z2, 0);
    }

    void P(int i2, boolean z, boolean z2, int i3) {
        androidx.viewpager.widget.a aVar = this.f1718e;
        if (aVar == null || aVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f == i2 && this.f1717b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= this.f1718e.d()) {
            i2 = this.f1718e.d() - 1;
        }
        int i4 = this.w;
        int i5 = this.f;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < this.f1717b.size(); i6++) {
                this.f1717b.get(i6).c = true;
            }
        }
        boolean z3 = this.f != i2;
        if (!this.h0) {
            F(i2);
            M(i2, z, i3, z3);
        } else {
            this.f = i2;
            if (z3) {
                k(i2);
            }
            requestLayout();
        }
    }

    void Q(int i2, int i3, int i4) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.j;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.k ? this.j.getCurrX() : this.j.getStartX();
            this.j.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i5 = scrollX;
        int scrollY = getScrollY();
        int i6 = i2 - i5;
        int i7 = i3 - scrollY;
        if (i6 == 0 && i7 == 0) {
            g(false);
            E();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f3 = clientWidth;
        float f4 = i8;
        float fM = f4 + (m(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f3)) * f4);
        int iAbs2 = Math.abs(i4);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i6) / ((f3 * this.f1718e.g(this.f)) + this.m)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, LogSeverity.CRITICAL_VALUE);
        this.k = false;
        this.j.startScroll(i5, scrollY, i6, i7, iMin);
        w.g0(this);
    }

    f a(int i2, int i3) {
        f fVar = new f();
        fVar.f1722b = i2;
        fVar.a = this.f1718e.h(this, i2);
        fVar.d = this.f1718e.g(i2);
        if (i3 < 0 || i3 >= this.f1717b.size()) {
            this.f1717b.add(fVar);
        } else {
            this.f1717b.add(i3, fVar);
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        f fVarS;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (fVarS = s(childAt)) != null && fVarS.f1722b == this.f) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f fVarS;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarS = s(childAt)) != null && fVarS.f1722b == this.f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean zW = gVar.a | w(view);
        gVar.a = zW;
        if (!this.f1719t) {
            super.addView(view, i2, layoutParams);
        } else {
            if (gVar != null && zW) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.d = true;
            addViewInLayout(view, i2, layoutParams);
        }
    }

    public void b(i iVar) {
        if (this.n0 == null) {
            this.n0 = new ArrayList();
        }
        this.n0.add(iVar);
    }

    public void c(j jVar) {
        if (this.k0 == null) {
            this.k0 = new ArrayList();
        }
        this.k0.add(jVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.f1718e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i2 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.q));
        }
        return i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.k = true;
        if (this.j.isFinished() || !this.j.computeScrollOffset()) {
            g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.j.getCurrX();
        int currY = this.j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!C(currX)) {
                this.j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        w.g0(this);
    }

    public boolean d(int i2) {
        boolean z;
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        boolean zA = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i2);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i2 == 17) {
                zRequestFocus = (viewFindFocus == null || q(this.d, viewFindNextFocus).left < q(this.d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : A();
            } else if (i2 == 66) {
                zRequestFocus = (viewFindFocus == null || q(this.d, viewFindNextFocus).left > q(this.d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : B();
            }
            zA = zRequestFocus;
        } else if (i2 == 17 || i2 == 1) {
            zA = A();
        } else if (i2 == 66 || i2 == 2) {
            zA = B();
        }
        if (zA) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return zA;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || p(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarS;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarS = s(childAt)) != null && fVarS.f1722b == this.f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f1718e) != null && aVar.d() > 1)) {
            if (!this.f0.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.q * width);
                this.f0.setSize(height, width);
                zDraw = false | this.f0.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.g0.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
                this.g0.setSize(height2, width2);
                zDraw |= this.g0.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f0.finish();
            this.g0.finish();
        }
        if (zDraw) {
            w.g0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    protected boolean f(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && f(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.f1718e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        if (this.q0 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((g) this.r0.get(i3).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.m;
    }

    void h() {
        int iD = this.f1718e.d();
        this.a = iD;
        boolean z = this.f1717b.size() < (this.w * 2) + 1 && this.f1717b.size() < iD;
        int iMax = this.f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f1717b.size()) {
            f fVar = this.f1717b.get(i2);
            int iE = this.f1718e.e(fVar.a);
            if (iE != -1) {
                if (iE == -2) {
                    this.f1717b.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f1718e.r(this);
                        z2 = true;
                    }
                    this.f1718e.a(this, fVar.f1722b, fVar.a);
                    int i3 = this.f;
                    if (i3 == fVar.f1722b) {
                        iMax = Math.max(0, Math.min(i3, iD - 1));
                    }
                } else {
                    int i4 = fVar.f1722b;
                    if (i4 != iE) {
                        if (i4 == this.f) {
                            iMax = iE;
                        }
                        fVar.f1722b = iE;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f1718e.c(this);
        }
        Collections.sort(this.f1717b, v0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                g gVar = (g) getChildAt(i5).getLayoutParams();
                if (!gVar.a) {
                    gVar.c = 0.0f;
                }
            }
            O(iMax, false, true);
            requestLayout();
        }
    }

    float m(float f3) {
        return (float) Math.sin((f3 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.s0);
        Scroller scroller = this.j;
        if (scroller != null && !scroller.isFinished()) {
            this.j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f3;
        super.onDraw(canvas);
        if (this.m <= 0 || this.n == null || this.f1717b.size() <= 0 || this.f1718e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f4 = width;
        float f5 = this.m / f4;
        int i2 = 0;
        f fVar = this.f1717b.get(0);
        float f6 = fVar.f1723e;
        int size = this.f1717b.size();
        int i3 = fVar.f1722b;
        int i4 = this.f1717b.get(size - 1).f1722b;
        while (i3 < i4) {
            while (i3 > fVar.f1722b && i2 < size) {
                i2++;
                fVar = this.f1717b.get(i2);
            }
            if (i3 == fVar.f1722b) {
                float f7 = fVar.f1723e;
                float f8 = fVar.d;
                f3 = (f7 + f8) * f4;
                f6 = f7 + f8 + f5;
            } else {
                float fG = this.f1718e.g(i3);
                f3 = (f6 + fG) * f4;
                f6 += fG + f5;
            }
            if (this.m + f3 > scrollX) {
                this.n.setBounds(Math.round(f3), this.o, Math.round(this.m + f3), this.p);
                this.n.draw(canvas);
            }
            if (f3 > scrollX + width) {
                return;
            }
            i3++;
            f5 = f5;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            L();
            return false;
        }
        if (action != 0) {
            if (this.x) {
                return true;
            }
            if (this.y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.T = x;
            this.C = x;
            float y = motionEvent.getY();
            this.U = y;
            this.S = y;
            this.V = motionEvent.getPointerId(0);
            this.y = false;
            this.k = true;
            this.j.computeScrollOffset();
            if (this.t0 != 2 || Math.abs(this.j.getFinalX() - this.j.getCurrX()) <= this.d0) {
                g(false);
                this.x = false;
            } else {
                this.j.abortAnimation();
                this.v = false;
                E();
                this.x = true;
                K(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.V;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f3 = x2 - this.C;
                float fAbs = Math.abs(f3);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.U);
                if (f3 != 0.0f && !x(this.C, f3) && f(this, false, (int) f3, (int) x2, (int) y2)) {
                    this.C = x2;
                    this.S = y2;
                    this.y = true;
                    return false;
                }
                if (fAbs > this.B && fAbs * 0.5f > fAbs2) {
                    this.x = true;
                    K(true);
                    setScrollState(1);
                    float f4 = this.T;
                    float f5 = this.B;
                    this.C = f3 > 0.0f ? f4 + f5 : f4 - f5;
                    this.S = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > this.B) {
                    this.y = true;
                }
                if (this.x && D(x2)) {
                    w.g0(this);
                }
            }
        } else if (action == 6) {
            z(motionEvent);
        }
        if (this.W == null) {
            this.W = VelocityTracker.obtain();
        }
        this.W.addMovement(motionEvent);
        return this.x;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        f fVarS;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.a) {
                    int i10 = gVar.f1724b;
                    int i11 = i10 & 7;
                    int i12 = i10 & 112;
                    if (i11 != 1) {
                        if (i11 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i11 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i6 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i12 != 16) {
                            if (i12 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i12 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i13 = paddingLeft + scrollX;
                            childAt.layout(i13, paddingTop, childAt.getMeasuredWidth() + i13, paddingTop + childAt.getMeasuredHeight());
                            i8++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i14 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i14;
                        int i15 = paddingLeft + scrollX;
                        childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, paddingTop + childAt.getMeasuredHeight());
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i16;
                    if (i12 != 16) {
                        if (i12 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i12 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i17 = paddingLeft + scrollX;
                        childAt.layout(i17, paddingTop, childAt.getMeasuredWidth() + i17, paddingTop + childAt.getMeasuredHeight());
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i18 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i18;
                    int i19 = paddingLeft + scrollX;
                    childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, paddingTop + childAt.getMeasuredHeight());
                    i8++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i6 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.a && (fVarS = s(childAt2)) != null) {
                    float f3 = i20;
                    int i22 = ((int) (fVarS.f1723e * f3)) + paddingLeft;
                    if (gVar2.d) {
                        gVar2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f3 * gVar2.c), 1073741824), View.MeasureSpec.makeMeasureSpec((i7 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.o = paddingTop;
        this.p = i7 - paddingBottom;
        this.j0 = i8;
        if (this.h0) {
            z2 = false;
            M(this.f, false, 0, false);
        } else {
            z2 = false;
        }
        this.h0 = z2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af A[SYNTHETIC] */
    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        g gVar;
        g gVar2;
        int i4;
        int i5;
        int i6;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i2), ViewGroup.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.A = Math.min(measuredWidth / 10, this.z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            boolean z = true;
            int i8 = 1073741824;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.a) {
                int i9 = gVar2.f1724b;
                int i10 = i9 & 7;
                int i11 = i9 & 112;
                boolean z2 = i11 == 48 || i11 == 80;
                if (i10 != 3 && i10 != 5) {
                    z = false;
                }
                int i12 = RecyclerView.UNDEFINED_DURATION;
                if (z2) {
                    i12 = 1073741824;
                } else {
                    if (z) {
                        i4 = 1073741824;
                    }
                    i5 = ((ViewGroup.LayoutParams) gVar2).width;
                    if (i5 != -2) {
                        if (i5 == -1) {
                            i5 = paddingLeft;
                        }
                        i12 = 1073741824;
                    } else {
                        i5 = paddingLeft;
                    }
                    i6 = ((ViewGroup.LayoutParams) gVar2).height;
                    if (i6 != -2) {
                        i6 = measuredHeight;
                        i8 = i4;
                    } else if (i6 == -1) {
                        i6 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, i12), View.MeasureSpec.makeMeasureSpec(i6, i8));
                    if (z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i4 = RecyclerView.UNDEFINED_DURATION;
                i5 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i5 != -2) {
                    if (i5 == -1) {
                        i5 = paddingLeft;
                    }
                    i12 = 1073741824;
                } else {
                    i5 = paddingLeft;
                }
                i6 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i6 != -2) {
                    i6 = measuredHeight;
                    i8 = i4;
                } else if (i6 == -1) {
                    i6 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, i12), View.MeasureSpec.makeMeasureSpec(i6, i8));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i7++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.s = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f1719t = true;
        E();
        this.f1719t = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.c), 1073741824), this.s);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        f fVarS;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
        }
        while (i3 != i5) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (fVarS = s(childAt)) != null && fVarS.f1722b == this.f && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m mVar = (m) parcelable;
        super.onRestoreInstanceState(mVar.a());
        androidx.viewpager.widget.a aVar = this.f1718e;
        if (aVar != null) {
            aVar.l(mVar.d, mVar.f1726e);
            O(mVar.c, false, true);
        } else {
            this.g = mVar.c;
            this.h = mVar.d;
            this.i = mVar.f1726e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        m mVar = new m(super.onSaveInstanceState());
        mVar.c = this.f;
        androidx.viewpager.widget.a aVar = this.f1718e;
        if (aVar != null) {
            mVar.d = aVar.m();
        }
        return mVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.m;
            G(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        if (this.e0) {
            return true;
        }
        boolean zL = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f1718e) == null || aVar.d() == 0) {
            return false;
        }
        if (this.W == null) {
            this.W = VelocityTracker.obtain();
        }
        this.W.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.j.abortAnimation();
            this.v = false;
            E();
            float x = motionEvent.getX();
            this.T = x;
            this.C = x;
            float y = motionEvent.getY();
            this.U = y;
            this.S = y;
            this.V = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.C = motionEvent.getX(actionIndex);
                        this.V = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        z(motionEvent);
                        this.C = motionEvent.getX(motionEvent.findPointerIndex(this.V));
                    }
                } else if (this.x) {
                    M(this.f, true, 0, false);
                    zL = L();
                }
            } else if (!this.x) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.V);
                if (iFindPointerIndex == -1) {
                    zL = L();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.C);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.S);
                    if (fAbs > this.B && fAbs > fAbs2) {
                        this.x = true;
                        K(true);
                        float f3 = this.T;
                        this.C = x2 - f3 > 0.0f ? f3 + this.B : f3 - this.B;
                        this.S = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.x) {
                        zL = false | D(motionEvent.getX(motionEvent.findPointerIndex(this.V)));
                    }
                }
            } else if (this.x) {
                zL = false | D(motionEvent.getX(motionEvent.findPointerIndex(this.V)));
            }
        } else if (this.x) {
            VelocityTracker velocityTracker = this.W;
            velocityTracker.computeCurrentVelocity(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, this.b0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.V);
            this.v = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f fVarT = t();
            float f4 = clientWidth;
            P(i(fVarT.f1722b, ((scrollX / f4) - fVarT.f1723e) / (fVarT.d + (this.m / f4)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.V)) - this.T)), true, true, xVelocity);
            zL = L();
        }
        if (zL) {
            w.g0(this);
        }
        return true;
    }

    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? A() : d(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? B() : d(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return d(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return d(1);
                }
            }
        }
        return false;
    }

    f r(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return s(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f1719t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    f s(View view) {
        for (int i2 = 0; i2 < this.f1717b.size(); i2++) {
            f fVar = this.f1717b.get(i2);
            if (this.f1718e.i(view, fVar.a)) {
                return fVar;
            }
        }
        return null;
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f1718e;
        if (aVar2 != null) {
            aVar2.p(null);
            this.f1718e.r(this);
            for (int i2 = 0; i2 < this.f1717b.size(); i2++) {
                f fVar = this.f1717b.get(i2);
                this.f1718e.a(this, fVar.f1722b, fVar.a);
            }
            this.f1718e.c(this);
            this.f1717b.clear();
            H();
            this.f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f1718e;
        this.f1718e = aVar;
        this.a = 0;
        if (aVar != null) {
            if (this.l == null) {
                this.l = new l();
            }
            this.f1718e.p(this.l);
            this.v = false;
            boolean z = this.h0;
            this.h0 = true;
            this.a = this.f1718e.d();
            if (this.g >= 0) {
                this.f1718e.l(this.h, this.i);
                O(this.g, false, true);
                this.g = -1;
                this.h = null;
                this.i = null;
            } else if (z) {
                requestLayout();
            } else {
                E();
            }
        }
        List<i> list = this.n0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.n0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.n0.get(i3).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i2) {
        this.v = false;
        O(i2, !this.h0, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.w) {
            this.w = i2;
            E();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.l0 = jVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.m;
        this.m = i2;
        int width = getWidth();
        G(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i2) {
        if (this.t0 == i2) {
            return;
        }
        this.t0 = i2;
        if (this.o0 != null) {
            n(i2 != 0);
        }
        l(i2);
    }

    f u(int i2) {
        for (int i3 = 0; i3 < this.f1717b.size(); i3++) {
            f fVar = this.f1717b.get(i3);
            if (fVar.f1722b == i2) {
                return fVar;
            }
        }
        return null;
    }

    void v() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.j = new Scroller(context, w0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.B = viewConfiguration.getScaledPagingTouchSlop();
        this.a0 = (int) (400.0f * f3);
        this.b0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f0 = new EdgeEffect(context);
        this.g0 = new EdgeEffect(context);
        this.c0 = (int) (25.0f * f3);
        this.d0 = (int) (2.0f * f3);
        this.z = (int) (f3 * 16.0f);
        w.p0(this, new h());
        if (w.y(this) == 0) {
            w.y0(this, 1);
        }
        w.B0(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    protected void y(int i2, float f3, int i3) {
        int iMax;
        int width;
        int left;
        if (this.j0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.a) {
                    int i5 = gVar.f1724b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = iMax;
                    width = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j(i2, f3, i3);
        if (this.o0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((g) childAt2.getLayoutParams()).a) {
                    this.o0.a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.i0 = true;
    }

    public static class g extends ViewGroup.LayoutParams {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1724b;
        float c;
        boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1725e;
        int f;

        public g() {
            super(-1, -1);
            this.c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.u0);
            this.f1724b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(androidx.core.content.b.f(getContext(), i2));
    }
}
