package com.swmansion.gesturehandler;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final a o = new a(null);
    private static final PointF p = new PointF();
    private static final float[] q = new float[2];
    private static final Matrix r = new Matrix();
    private static final float[] s = new float[2];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Comparator<GestureHandler<?>> f5230t = new Comparator() { // from class: com.swmansion.gesturehandler.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j.n((GestureHandler) obj, (GestureHandler) obj2);
        }
    };
    private final ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f5231b;
    private final y c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureHandler<?>[] f5232e;
    private final GestureHandler<?>[] f;
    private final GestureHandler<?>[] g;
    private final GestureHandler<?>[] h;
    private int i;
    private int j;
    private boolean k;
    private int l;
    private boolean m;
    private int n;

    /* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        private final boolean g(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
            return gestureHandler == gestureHandler2 || gestureHandler.C0(gestureHandler2) || gestureHandler2.C0(gestureHandler);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(int i) {
            return i == 3 || i == 1 || i == 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(float f, float f3, View view) {
            if (0.0f <= f && f <= ((float) view.getWidth())) {
                if (0.0f <= f3 && f3 <= ((float) view.getHeight())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
            if (!gestureHandler.U(gestureHandler2) || g(gestureHandler, gestureHandler2)) {
                return false;
            }
            if (gestureHandler == gestureHandler2 || !(gestureHandler.W() || gestureHandler.N() == 4)) {
                return true;
            }
            return gestureHandler.B0(gestureHandler2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
            return gestureHandler != gestureHandler2 && (gestureHandler.E0(gestureHandler2) || gestureHandler2.D0(gestureHandler));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l(View view, float[] fArr) {
            return (!(view instanceof ViewGroup) || view.getBackground() != null) && i(fArr[0], fArr[1], view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void m(float f, float f3, ViewGroup viewGroup, View view, PointF pointF) {
            float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
            float scrollY = (f3 + viewGroup.getScrollY()) - view.getTop();
            Matrix matrix = view.getMatrix();
            if (!matrix.isIdentity()) {
                float[] fArr = j.q;
                fArr[0] = scrollX;
                fArr[1] = scrollY;
                matrix.invert(j.r);
                j.r.mapPoints(fArr);
                float f4 = fArr[0];
                scrollY = fArr[1];
                scrollX = f4;
            }
            pointF.set(scrollX, scrollY);
        }
    }

    /* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PointerEventsConfig.values().length];
            iArr[PointerEventsConfig.NONE.ordinal()] = 1;
            iArr[PointerEventsConfig.BOX_ONLY.ordinal()] = 2;
            iArr[PointerEventsConfig.BOX_NONE.ordinal()] = 3;
            iArr[PointerEventsConfig.AUTO.ordinal()] = 4;
            a = iArr;
        }
    }

    public j(ViewGroup viewGroup, k kVar, y yVar) {
        kotlin.u.d.l.e(viewGroup, "wrapperView");
        kotlin.u.d.l.e(kVar, "handlerRegistry");
        kotlin.u.d.l.e(yVar, "viewConfigHelper");
        this.a = viewGroup;
        this.f5231b = kVar;
        this.c = yVar;
        this.f5232e = new GestureHandler[20];
        this.f = new GestureHandler[20];
        this.g = new GestureHandler[20];
        this.h = new GestureHandler[20];
    }

    private final boolean A(View view, float[] fArr, int i) {
        int i2 = b.a[this.c.a(view).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    boolean zM = view instanceof ViewGroup ? m((ViewGroup) view, fArr, i) : false;
                    if (x(view, fArr, i) || zM || o.l(view, fArr)) {
                        return true;
                    }
                } else if (view instanceof ViewGroup) {
                    boolean zM2 = m((ViewGroup) view, fArr, i);
                    if (!zM2) {
                        return zM2;
                    }
                    x(view, fArr, i);
                    return zM2;
                }
            } else if (x(view, fArr, i) || o.l(view, fArr)) {
                return true;
            }
        }
        return false;
    }

    private final void B(GestureHandler<?> gestureHandler) {
        if (o(gestureHandler)) {
            c(gestureHandler);
        } else {
            t(gestureHandler);
            gestureHandler.q0(false);
        }
    }

    private final void c(GestureHandler<?> gestureHandler) {
        int i = this.j;
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (this.f[i2] == gestureHandler) {
                    return;
                }
                if (i3 >= i) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        if (!(this.j < this.f.length)) {
            throw new IllegalStateException("Too many recognizers".toString());
        }
        GestureHandler<?>[] gestureHandlerArr = this.f;
        int i4 = this.j;
        this.j = i4 + 1;
        gestureHandlerArr[i4] = gestureHandler;
        gestureHandler.q0(true);
        int i5 = this.n;
        this.n = i5 + 1;
        gestureHandler.o0(i5);
    }

    private final boolean d(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.d;
    }

    private final void e() {
        int i = this.j - 1;
        if (i >= 0) {
            while (true) {
                int i2 = i - 1;
                GestureHandler<?> gestureHandler = this.f[i];
                kotlin.u.d.l.c(gestureHandler);
                gestureHandler.o();
                if (i2 < 0) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        int i3 = this.i;
        int i4 = 0;
        if (i3 > 0) {
            while (true) {
                int i5 = i4 + 1;
                this.g[i4] = this.f5232e[i4];
                if (i5 >= i3) {
                    break;
                } else {
                    i4 = i5;
                }
            }
        }
        int i6 = i3 - 1;
        if (i6 < 0) {
            return;
        }
        while (true) {
            int i7 = i6 - 1;
            GestureHandler<?> gestureHandler2 = this.g[i6];
            kotlin.u.d.l.c(gestureHandler2);
            gestureHandler2.o();
            if (i7 < 0) {
                return;
            } else {
                i6 = i7;
            }
        }
    }

    private final void f() {
        GestureHandler<?>[] gestureHandlerArr = this.f;
        int i = this.j;
        int i2 = 0;
        if (i > 0) {
            int i3 = 0;
            while (true) {
                int i4 = i2 + 1;
                GestureHandler<?> gestureHandler = gestureHandlerArr[i2];
                kotlin.u.d.l.c(gestureHandler);
                if (gestureHandler.W()) {
                    gestureHandlerArr[i3] = gestureHandlerArr[i2];
                    i3++;
                }
                if (i4 >= i) {
                    break;
                } else {
                    i2 = i4;
                }
            }
            i2 = i3;
        }
        this.j = i2;
    }

    private final void g() {
        int i;
        int i2 = this.i - 1;
        boolean z = false;
        if (i2 >= 0) {
            while (true) {
                int i3 = i2 - 1;
                GestureHandler<?> gestureHandler = this.f5232e[i2];
                kotlin.u.d.l.c(gestureHandler);
                if (o.h(gestureHandler.N()) && !gestureHandler.W()) {
                    this.f5232e[i2] = null;
                    gestureHandler.j0();
                    gestureHandler.p0(false);
                    gestureHandler.q0(false);
                    gestureHandler.o0(Integer.MAX_VALUE);
                    z = true;
                }
                if (i3 < 0) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        if (z) {
            GestureHandler<?>[] gestureHandlerArr = this.f5232e;
            int i4 = this.i;
            if (i4 > 0) {
                int i5 = 0;
                i = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (gestureHandlerArr[i5] != null) {
                        gestureHandlerArr[i] = gestureHandlerArr[i5];
                        i++;
                    }
                    if (i6 >= i4) {
                        break;
                    } else {
                        i5 = i6;
                    }
                }
            } else {
                i = 0;
            }
            this.i = i;
        }
        this.m = false;
    }

    private final void h(GestureHandler<?> gestureHandler, MotionEvent motionEvent) {
        if (!q(gestureHandler.R())) {
            gestureHandler.o();
            return;
        }
        if (gestureHandler.I0()) {
            int actionMasked = motionEvent.getActionMasked();
            float[] fArr = s;
            k(gestureHandler.R(), motionEvent, fArr);
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            motionEvent.setLocation(fArr[0], fArr[1]);
            if (gestureHandler.K() && gestureHandler.N() != 0) {
                gestureHandler.H0(motionEvent);
            }
            if (!gestureHandler.W() || actionMasked != 2) {
                boolean z = gestureHandler.N() == 0;
                gestureHandler.T(motionEvent);
                if (gestureHandler.V()) {
                    if (gestureHandler.M()) {
                        gestureHandler.z0(false);
                        gestureHandler.l0();
                    }
                    gestureHandler.t(motionEvent);
                }
                if (gestureHandler.K() && z) {
                    gestureHandler.H0(motionEvent);
                }
                if (actionMasked == 1 || actionMasked == 6) {
                    gestureHandler.G0(motionEvent.getPointerId(motionEvent.getActionIndex()));
                }
            }
            motionEvent.setLocation(x, y);
        }
    }

    private final void i(MotionEvent motionEvent) {
        int i = this.i;
        int i2 = 0;
        kotlin.collections.f.d(this.f5232e, this.g, 0, 0, i);
        kotlin.collections.i.l(this.g, f5230t, 0, i);
        if (i <= 0) {
            return;
        }
        while (true) {
            int i3 = i2 + 1;
            GestureHandler<?> gestureHandler = this.g[i2];
            kotlin.u.d.l.c(gestureHandler);
            h(gestureHandler, motionEvent);
            if (i3 >= i) {
                return;
            } else {
                i2 = i3;
            }
        }
    }

    private final boolean j(View view, float[] fArr, int i) {
        boolean z = false;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ArrayList<GestureHandler<?>> arrayListA = this.f5231b.a((View) parent);
                if (arrayListA == null) {
                    continue;
                } else {
                    synchronized (arrayListA) {
                        for (GestureHandler<?> gestureHandler : arrayListA) {
                            if (gestureHandler.X() && gestureHandler.Z(view, fArr[0], fArr[1])) {
                                kotlin.u.d.l.d(gestureHandler, "handler");
                                w(gestureHandler, viewGroup);
                                gestureHandler.F0(i);
                                z = true;
                            }
                        }
                        kotlin.q qVar = kotlin.q.a;
                    }
                }
            }
        }
        return z;
    }

    private final void k(View view, MotionEvent motionEvent, float[] fArr) {
        if (view == this.a) {
            fArr[0] = motionEvent.getX();
            fArr[1] = motionEvent.getY();
            return;
        }
        if (!(view != null && (view.getParent() instanceof ViewGroup))) {
            throw new IllegalArgumentException("Parent is null? View is no longer in the tree".toString());
        }
        ViewParent parent = view.getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        k(viewGroup, motionEvent, fArr);
        PointF pointF = p;
        o.m(fArr[0], fArr[1], viewGroup, view, pointF);
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
    }

    private final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        s[0] = motionEvent.getX(actionIndex);
        s[1] = motionEvent.getY(actionIndex);
        A(this.a, s, pointerId);
        m(this.a, s, pointerId);
    }

    private final boolean m(ViewGroup viewGroup, float[] fArr, int i) {
        int childCount = viewGroup.getChildCount() - 1;
        if (childCount >= 0) {
            while (true) {
                int i2 = childCount - 1;
                View viewC = this.c.c(viewGroup, childCount);
                if (d(viewC)) {
                    PointF pointF = p;
                    o.m(fArr[0], fArr[1], viewGroup, viewC, pointF);
                    float f = fArr[0];
                    float f3 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    boolean zA = (!p(viewC) || o.i(fArr[0], fArr[1], viewC)) ? A(viewC, fArr, i) : false;
                    fArr[0] = f;
                    fArr[1] = f3;
                    if (zA) {
                        return true;
                    }
                }
                if (i2 < 0) {
                    break;
                }
                childCount = i2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(GestureHandler gestureHandler, GestureHandler gestureHandler2) {
        if ((gestureHandler.V() && gestureHandler2.V()) || (gestureHandler.W() && gestureHandler2.W())) {
            return Integer.signum(gestureHandler2.E() - gestureHandler.E());
        }
        if (!gestureHandler.V()) {
            if (gestureHandler2.V()) {
                return 1;
            }
            if (!gestureHandler.W()) {
                return gestureHandler2.W() ? 1 : 0;
            }
        }
        return -1;
    }

    private final boolean o(GestureHandler<?> gestureHandler) {
        int i = this.i;
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                GestureHandler<?> gestureHandler2 = this.f5232e[i2];
                kotlin.u.d.l.c(gestureHandler2);
                if (!o.h(gestureHandler2.N()) && o.k(gestureHandler, gestureHandler2)) {
                    return true;
                }
                if (i3 < i) {
                    i2 = i3;
                }
            }
        }
        return false;
    }

    private final boolean p(View view) {
        return !(view instanceof ViewGroup) || this.c.b((ViewGroup) view);
    }

    private final boolean q(View view) {
        if (view == null) {
            return false;
        }
        if (view == this.a) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (parent != null && parent != this.a) {
            parent = parent.getParent();
        }
        return parent == this.a;
    }

    private final boolean r(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return false;
        }
        Matrix matrix = view.getMatrix();
        float[] fArr = q;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        matrix.mapPoints(fArr);
        float left = fArr[0] + view.getLeft();
        float top = fArr[1] + view.getTop();
        return left < 0.0f || left + ((float) view.getWidth()) > ((float) viewGroup.getWidth()) || top < 0.0f || top + ((float) view.getHeight()) > ((float) viewGroup.getHeight());
    }

    private final void t(GestureHandler<?> gestureHandler) {
        int i;
        int iN = gestureHandler.N();
        gestureHandler.q0(false);
        gestureHandler.p0(true);
        gestureHandler.z0(true);
        int i2 = this.n;
        this.n = i2 + 1;
        gestureHandler.o0(i2);
        int i3 = this.i;
        if (i3 > 0) {
            int i4 = 0;
            i = 0;
            while (true) {
                int i5 = i4 + 1;
                GestureHandler<?> gestureHandler2 = this.f5232e[i4];
                kotlin.u.d.l.c(gestureHandler2);
                if (o.j(gestureHandler2, gestureHandler)) {
                    this.h[i] = gestureHandler2;
                    i++;
                }
                if (i5 >= i3) {
                    break;
                } else {
                    i4 = i5;
                }
            }
        } else {
            i = 0;
        }
        int i6 = i - 1;
        if (i6 >= 0) {
            while (true) {
                int i7 = i6 - 1;
                GestureHandler<?> gestureHandler3 = this.h[i6];
                kotlin.u.d.l.c(gestureHandler3);
                gestureHandler3.o();
                if (i7 < 0) {
                    break;
                } else {
                    i6 = i7;
                }
            }
        }
        int i8 = this.j - 1;
        if (i8 >= 0) {
            while (true) {
                int i9 = i8 - 1;
                GestureHandler<?> gestureHandler4 = this.f[i8];
                kotlin.u.d.l.c(gestureHandler4);
                if (o.j(gestureHandler4, gestureHandler)) {
                    gestureHandler4.o();
                    gestureHandler4.q0(false);
                }
                if (i9 < 0) {
                    break;
                } else {
                    i8 = i9;
                }
            }
        }
        f();
        gestureHandler.u(4, 2);
        if (iN != 4) {
            gestureHandler.u(5, 4);
            if (iN != 5) {
                gestureHandler.u(0, 5);
            }
        }
    }

    private final void w(GestureHandler<?> gestureHandler, View view) {
        int i = this.i;
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (this.f5232e[i2] == gestureHandler) {
                    return;
                }
                if (i3 >= i) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        if (!(this.i < this.f5232e.length)) {
            throw new IllegalStateException("Too many recognizers".toString());
        }
        GestureHandler<?>[] gestureHandlerArr = this.f5232e;
        int i4 = this.i;
        this.i = i4 + 1;
        gestureHandlerArr[i4] = gestureHandler;
        gestureHandler.p0(false);
        gestureHandler.q0(false);
        gestureHandler.o0(Integer.MAX_VALUE);
        gestureHandler.i0(view, this);
    }

    private final boolean x(View view, float[] fArr, int i) {
        boolean z;
        ArrayList<GestureHandler<?>> arrayListA = this.f5231b.a(view);
        boolean z2 = false;
        if (arrayListA == null) {
            z = false;
        } else {
            synchronized (arrayListA) {
                z = false;
                for (GestureHandler<?> gestureHandler : arrayListA) {
                    if (gestureHandler.X() && gestureHandler.Z(view, fArr[0], fArr[1])) {
                        kotlin.u.d.l.d(gestureHandler, "handler");
                        w(gestureHandler, view);
                        gestureHandler.F0(i);
                        z = true;
                    }
                }
                kotlin.q qVar = kotlin.q.a;
            }
        }
        float width = view.getWidth();
        float f = fArr[0];
        if (0.0f <= f && f <= width) {
            float height = view.getHeight();
            float f3 = fArr[1];
            if (0.0f <= f3 && f3 <= height) {
                z2 = true;
            }
            if (z2 && r(view) && j(view, fArr, i)) {
                return true;
            }
        }
        return z;
    }

    private final void y() {
        if (this.k || this.l != 0) {
            this.m = true;
        } else {
            g();
        }
    }

    public final void u(GestureHandler<?> gestureHandler, int i, int i2) {
        kotlin.u.d.l.e(gestureHandler, "handler");
        this.l++;
        if (o.h(i)) {
            int i3 = this.j;
            if (i3 > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    GestureHandler<?> gestureHandler2 = this.f[i4];
                    a aVar = o;
                    kotlin.u.d.l.c(gestureHandler2);
                    if (aVar.k(gestureHandler2, gestureHandler)) {
                        if (i == 5) {
                            gestureHandler2.o();
                            gestureHandler2.q0(false);
                        } else {
                            B(gestureHandler2);
                        }
                    }
                    if (i5 >= i3) {
                        break;
                    } else {
                        i4 = i5;
                    }
                }
            }
            f();
        }
        if (i == 4) {
            B(gestureHandler);
        } else if (i2 == 4 || i2 == 5) {
            if (gestureHandler.V()) {
                gestureHandler.u(i, i2);
            } else if (i2 == 4) {
                gestureHandler.u(i, 2);
            }
        } else if (i2 != 0 || i != 3) {
            gestureHandler.u(i, i2);
        }
        this.l--;
        y();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public final boolean v(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        this.k = true;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            l(motionEvent);
        } else if (actionMasked == 3) {
            e();
        } else if (actionMasked == 5) {
            l(motionEvent);
        }
        i(motionEvent);
        this.k = false;
        if (this.m && this.l == 0) {
            g();
        }
        return true;
    }

    public final void z(float f) {
        this.d = f;
    }
}
