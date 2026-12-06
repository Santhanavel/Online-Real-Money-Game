package androidx.customview.b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a0;
import androidx.core.view.i0.d;
import androidx.core.view.i0.e;
import androidx.core.view.w;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import u.b.h;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {
    private static final Rect k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    private static final androidx.customview.b.b.a<androidx.core.view.i0.c> l = new C0050a();
    private static final androidx.customview.b.b.InterfaceC0051b<h<androidx.core.view.i0.c>, androidx.core.view.i0.c> m = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AccessibilityManager f1309e;
    private final View f;
    private c g;
    private final Rect a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f1308b = new Rect();
    private final Rect c = new Rect();
    private final int[] d = new int[2];
    int h = RecyclerView.UNDEFINED_DURATION;
    int i = RecyclerView.UNDEFINED_DURATION;
    private int j = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: androidx.customview.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    static class C0050a implements androidx.customview.b.b.a<androidx.core.view.i0.c> {
        C0050a() {
        }

        @Override // androidx.customview.b.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.core.view.i0.c cVar, Rect rect) {
            cVar.m(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    static class b implements androidx.customview.b.b.InterfaceC0051b<h<androidx.core.view.i0.c>, androidx.core.view.i0.c> {
        b() {
        }

        @Override // androidx.customview.b.b.InterfaceC0051b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.core.view.i0.c a(h<androidx.core.view.i0.c> hVar, int i) {
            return hVar.k(i);
        }

        @Override // androidx.customview.b.b.InterfaceC0051b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(h<androidx.core.view.i0.c> hVar) {
            return hVar.j();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends d {
        c() {
        }

        @Override // androidx.core.view.i0.d
        public androidx.core.view.i0.c b(int i) {
            return androidx.core.view.i0.c.P(a.this.u(i));
        }

        @Override // androidx.core.view.i0.d
        public androidx.core.view.i0.c d(int i) {
            int i2 = i == 2 ? a.this.h : a.this.i;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i2);
        }

        @Override // androidx.core.view.i0.d
        public boolean f(int i, int i2, Bundle bundle) {
            return a.this.C(i, i2, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f = view;
        this.f1309e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (w.y(view) == 0) {
            w.y0(view, 1);
        }
    }

    private boolean D(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return G(i);
        }
        if (i2 == 2) {
            return b(i);
        }
        if (i2 != 64) {
            return i2 != 128 ? w(i, i2, bundle) : a(i);
        }
        return F(i);
    }

    private boolean E(int i, Bundle bundle) {
        return w.e0(this.f, i, bundle);
    }

    private boolean F(int i) {
        int i2;
        if (!this.f1309e.isEnabled() || !this.f1309e.isTouchExplorationEnabled() || (i2 = this.h) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            a(i2);
        }
        this.h = i;
        this.f.invalidate();
        H(i, 32768);
        return true;
    }

    private void I(int i) {
        int i2 = this.j;
        if (i2 == i) {
            return;
        }
        this.j = i;
        H(i, 128);
        H(i2, 256);
    }

    private boolean a(int i) {
        if (this.h != i) {
            return false;
        }
        this.h = RecyclerView.UNDEFINED_DURATION;
        this.f.invalidate();
        H(i, 65536);
        return true;
    }

    private boolean c() {
        int i = this.i;
        return i != Integer.MIN_VALUE && w(i, 16, null);
    }

    private AccessibilityEvent d(int i, int i2) {
        return i != -1 ? e(i, i2) : f(i2);
    }

    private AccessibilityEvent e(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        androidx.core.view.i0.c cVarU = u(i);
        accessibilityEventObtain.getText().add(cVarU.w());
        accessibilityEventObtain.setContentDescription(cVarU.r());
        accessibilityEventObtain.setScrollable(cVarU.J());
        accessibilityEventObtain.setPassword(cVarU.I());
        accessibilityEventObtain.setEnabled(cVarU.E());
        accessibilityEventObtain.setChecked(cVarU.C());
        y(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(cVarU.p());
        e.c(accessibilityEventObtain, this.f, i);
        accessibilityEventObtain.setPackageName(this.f.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent f(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.f.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private androidx.core.view.i0.c g(int i) {
        androidx.core.view.i0.c cVarN = androidx.core.view.i0.c.N();
        cVarN.g0(true);
        cVarN.i0(true);
        cVarN.a0("android.view.View");
        cVarN.W(k);
        cVarN.X(k);
        cVarN.p0(this.f);
        A(i, cVarN);
        if (cVarN.w() == null && cVarN.r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        cVarN.m(this.f1308b);
        if (this.f1308b.equals(k)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iK = cVarN.k();
        if ((iK & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iK & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        cVarN.n0(this.f.getContext().getPackageName());
        cVarN.y0(this.f, i);
        if (this.h == i) {
            cVarN.U(true);
            cVarN.a(128);
        } else {
            cVarN.U(false);
            cVarN.a(64);
        }
        boolean z = this.i == i;
        if (z) {
            cVarN.a(2);
        } else if (cVarN.F()) {
            cVarN.a(1);
        }
        cVarN.j0(z);
        this.f.getLocationOnScreen(this.d);
        cVarN.n(this.a);
        if (this.a.equals(k)) {
            cVarN.m(this.a);
            if (cVarN.f1279b != -1) {
                androidx.core.view.i0.c cVarN2 = androidx.core.view.i0.c.N();
                for (int i2 = cVarN.f1279b; i2 != -1; i2 = cVarN2.f1279b) {
                    cVarN2.q0(this.f, -1);
                    cVarN2.W(k);
                    A(i2, cVarN2);
                    cVarN2.m(this.f1308b);
                    Rect rect = this.a;
                    Rect rect2 = this.f1308b;
                    rect.offset(rect2.left, rect2.top);
                }
                cVarN2.R();
            }
            this.a.offset(this.d[0] - this.f.getScrollX(), this.d[1] - this.f.getScrollY());
        }
        if (this.f.getLocalVisibleRect(this.c)) {
            this.c.offset(this.d[0] - this.f.getScrollX(), this.d[1] - this.f.getScrollY());
            if (this.a.intersect(this.c)) {
                cVarN.X(this.a);
                if (r(this.a)) {
                    cVarN.C0(true);
                }
            }
        }
        return cVarN;
    }

    private androidx.core.view.i0.c h() {
        androidx.core.view.i0.c cVarO = androidx.core.view.i0.c.O(this.f);
        w.c0(this.f, cVarO);
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        if (cVarO.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cVarO.d(this.f, ((Integer) arrayList.get(i)).intValue());
        }
        return cVarO;
    }

    private h<androidx.core.view.i0.c> l() {
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        h<androidx.core.view.i0.c> hVar = new h<>();
        for (int i = 0; i < arrayList.size(); i++) {
            hVar.i(i, g(i));
        }
        return hVar;
    }

    private void m(int i, Rect rect) {
        u(i).m(rect);
    }

    private static Rect q(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean r(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int s(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean t(int i, Rect rect) {
        androidx.core.view.i0.c cVar;
        h<androidx.core.view.i0.c> hVarL = l();
        int i2 = this.i;
        int iH = RecyclerView.UNDEFINED_DURATION;
        androidx.core.view.i0.c cVarE = i2 == Integer.MIN_VALUE ? null : hVarL.e(i2);
        if (i == 1 || i == 2) {
            cVar = (androidx.core.view.i0.c) androidx.customview.b.b.d(hVarL, m, l, cVarE, i, w.A(this.f) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.i;
            if (i3 != Integer.MIN_VALUE) {
                m(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                q(this.f, i, rect2);
            }
            cVar = (androidx.core.view.i0.c) androidx.customview.b.b.c(hVarL, m, l, cVarE, rect2, i);
        }
        if (cVar != null) {
            iH = hVarL.h(hVarL.g(cVar));
        }
        return G(iH);
    }

    protected abstract void A(int i, androidx.core.view.i0.c cVar);

    protected void B(int i, boolean z) {
    }

    boolean C(int i, int i2, Bundle bundle) {
        return i != -1 ? D(i, i2, bundle) : E(i2, bundle);
    }

    public final boolean G(int i) {
        int i2;
        if ((!this.f.isFocused() && !this.f.requestFocus()) || (i2 = this.i) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            b(i2);
        }
        this.i = i;
        B(i, true);
        H(i, 8);
        return true;
    }

    public final boolean H(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f1309e.isEnabled() || (parent = this.f.getParent()) == null) {
            return false;
        }
        return a0.h(parent, this.f, d(i, i2));
    }

    public final boolean b(int i) {
        if (this.i != i) {
            return false;
        }
        this.i = RecyclerView.UNDEFINED_DURATION;
        B(i, false);
        H(i, 8);
        return true;
    }

    @Override // androidx.core.view.a
    public d getAccessibilityNodeProvider(View view) {
        if (this.g == null) {
            this.g = new c();
        }
        return this.g;
    }

    public final boolean i(MotionEvent motionEvent) {
        if (!this.f1309e.isEnabled() || !this.f1309e.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iO = o(motionEvent.getX(), motionEvent.getY());
            I(iO);
            return iO != Integer.MIN_VALUE;
        }
        if (action != 10 || this.j == Integer.MIN_VALUE) {
            return false;
        }
        I(RecyclerView.UNDEFINED_DURATION);
        return true;
    }

    public final boolean j(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return t(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return t(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iS = s(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i < repeatCount && t(iS, null)) {
                        i++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        c();
        return true;
    }

    public final int k() {
        return this.h;
    }

    public final int n() {
        return this.i;
    }

    protected abstract int o(float f, float f3);

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        x(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
        super.onInitializeAccessibilityNodeInfo(view, cVar);
        z(cVar);
    }

    protected abstract void p(List<Integer> list);

    androidx.core.view.i0.c u(int i) {
        return i == -1 ? h() : g(i);
    }

    public final void v(boolean z, int i, Rect rect) {
        int i2 = this.i;
        if (i2 != Integer.MIN_VALUE) {
            b(i2);
        }
        if (z) {
            t(i, rect);
        }
    }

    protected abstract boolean w(int i, int i2, Bundle bundle);

    protected void x(AccessibilityEvent accessibilityEvent) {
    }

    protected void y(int i, AccessibilityEvent accessibilityEvent) {
    }

    protected void z(androidx.core.view.i0.c cVar) {
    }
}
