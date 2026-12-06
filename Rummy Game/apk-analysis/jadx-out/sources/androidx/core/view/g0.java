package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f1271b;
    private final l a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    static class a {
        private static Field a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f1272b;
        private static Field c;
        private static boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f1272b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e2) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
            }
        }

        public static g0 a(View view) {
            if (d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f1272b.get(obj);
                        Rect rect2 = (Rect) c.get(obj);
                        if (rect != null && rect2 != null) {
                            b bVar = new b();
                            bVar.b(androidx.core.graphics.b.c(rect));
                            bVar.c(androidx.core.graphics.b.c(rect2));
                            g0 g0VarA = bVar.a();
                            g0VarA.r(g0VarA);
                            g0VarA.d(view.getRootView());
                            return g0VarA;
                        }
                    }
                } catch (IllegalAccessException e2) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e2.getMessage(), e2);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class e extends d {
        e() {
        }

        e(g0 g0Var) {
            super(g0Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class f {
        private final g0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.core.graphics.b[] f1274b;

        f() {
            this(new g0((g0) null));
        }

        protected final void a() {
            androidx.core.graphics.b[] bVarArr = this.f1274b;
            if (bVarArr != null) {
                androidx.core.graphics.b bVarF = bVarArr[m.a(1)];
                androidx.core.graphics.b bVarF2 = this.f1274b[m.a(2)];
                if (bVarF2 == null) {
                    bVarF2 = this.a.f(2);
                }
                if (bVarF == null) {
                    bVarF = this.a.f(1);
                }
                f(androidx.core.graphics.b.a(bVarF, bVarF2));
                androidx.core.graphics.b bVar = this.f1274b[m.a(16)];
                if (bVar != null) {
                    e(bVar);
                }
                androidx.core.graphics.b bVar2 = this.f1274b[m.a(32)];
                if (bVar2 != null) {
                    c(bVar2);
                }
                androidx.core.graphics.b bVar3 = this.f1274b[m.a(64)];
                if (bVar3 != null) {
                    g(bVar3);
                }
            }
        }

        g0 b() {
            a();
            return this.a;
        }

        void c(androidx.core.graphics.b bVar) {
        }

        void d(androidx.core.graphics.b bVar) {
        }

        void e(androidx.core.graphics.b bVar) {
        }

        void f(androidx.core.graphics.b bVar) {
        }

        void g(androidx.core.graphics.b bVar) {
        }

        f(g0 g0Var) {
            this.a = g0Var;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class i extends h {
        i(g0 g0Var, WindowInsets windowInsets) {
            super(g0Var, windowInsets);
        }

        @Override // androidx.core.view.g0.l
        g0 a() {
            return g0.u(this.c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.g0.g, androidx.core.view.g0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.c, iVar.c) && Objects.equals(this.g, iVar.g);
        }

        @Override // androidx.core.view.g0.l
        androidx.core.view.d f() {
            return androidx.core.view.d.e(this.c.getDisplayCutout());
        }

        @Override // androidx.core.view.g0.l
        public int hashCode() {
            return this.c.hashCode();
        }

        i(g0 g0Var, i iVar) {
            super(g0Var, iVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class k extends j {
        static final g0 r = g0.u(WindowInsets.CONSUMED);

        k(g0 g0Var, WindowInsets windowInsets) {
            super(g0Var, windowInsets);
        }

        @Override // androidx.core.view.g0.g, androidx.core.view.g0.l
        final void d(View view) {
        }

        @Override // androidx.core.view.g0.g, androidx.core.view.g0.l
        public androidx.core.graphics.b g(int i) {
            return androidx.core.graphics.b.d(this.c.getInsets(n.a(i)));
        }

        k(g0 g0Var, k kVar) {
            super(g0Var, kVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final g0 f1276b = new b().a().a().b().c();
        final g0 a;

        l(g0 g0Var) {
            this.a = g0Var;
        }

        g0 a() {
            return this.a;
        }

        g0 b() {
            return this.a;
        }

        g0 c() {
            return this.a;
        }

        void d(View view) {
        }

        void e(g0 g0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && androidx.core.util.c.a(k(), lVar.k()) && androidx.core.util.c.a(i(), lVar.i()) && androidx.core.util.c.a(f(), lVar.f());
        }

        androidx.core.view.d f() {
            return null;
        }

        androidx.core.graphics.b g(int i) {
            return androidx.core.graphics.b.f1237e;
        }

        androidx.core.graphics.b h() {
            return k();
        }

        public int hashCode() {
            return androidx.core.util.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.b i() {
            return androidx.core.graphics.b.f1237e;
        }

        androidx.core.graphics.b j() {
            return k();
        }

        androidx.core.graphics.b k() {
            return androidx.core.graphics.b.f1237e;
        }

        androidx.core.graphics.b l() {
            return k();
        }

        g0 m(int i, int i2, int i3, int i4) {
            return f1276b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(androidx.core.graphics.b[] bVarArr) {
        }

        void q(androidx.core.graphics.b bVar) {
        }

        void r(g0 g0Var) {
        }

        public void s(androidx.core.graphics.b bVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class m {
        static int a(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        public static int b() {
            return 2;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static final class n {
        static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f1271b = k.r;
        } else {
            f1271b = l.f1276b;
        }
    }

    private g0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new j(this, windowInsets);
            return;
        }
        if (i2 >= 28) {
            this.a = new i(this, windowInsets);
            return;
        }
        if (i2 >= 21) {
            this.a = new h(this, windowInsets);
        } else if (i2 >= 20) {
            this.a = new g(this, windowInsets);
        } else {
            this.a = new l(this);
        }
    }

    static androidx.core.graphics.b m(androidx.core.graphics.b bVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, bVar.a - i2);
        int iMax2 = Math.max(0, bVar.f1238b - i3);
        int iMax3 = Math.max(0, bVar.c - i4);
        int iMax4 = Math.max(0, bVar.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? bVar : androidx.core.graphics.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static g0 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static g0 v(WindowInsets windowInsets, View view) {
        androidx.core.util.g.e(windowInsets);
        g0 g0Var = new g0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            g0Var.r(w.I(view));
            g0Var.d(view.getRootView());
        }
        return g0Var;
    }

    @Deprecated
    public g0 a() {
        return this.a.a();
    }

    @Deprecated
    public g0 b() {
        return this.a.b();
    }

    @Deprecated
    public g0 c() {
        return this.a.c();
    }

    void d(View view) {
        this.a.d(view);
    }

    public androidx.core.view.d e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return androidx.core.util.c.a(this.a, ((g0) obj).a);
        }
        return false;
    }

    public androidx.core.graphics.b f(int i2) {
        return this.a.g(i2);
    }

    @Deprecated
    public androidx.core.graphics.b g() {
        return this.a.i();
    }

    @Deprecated
    public int h() {
        return this.a.k().d;
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.a.k().a;
    }

    @Deprecated
    public int j() {
        return this.a.k().c;
    }

    @Deprecated
    public int k() {
        return this.a.k().f1238b;
    }

    public g0 l(int i2, int i3, int i4, int i5) {
        return this.a.m(i2, i3, i4, i5);
    }

    public boolean n() {
        return this.a.n();
    }

    @Deprecated
    public g0 o(int i2, int i3, int i4, int i5) {
        b bVar = new b(this);
        bVar.c(androidx.core.graphics.b.b(i2, i3, i4, i5));
        return bVar.a();
    }

    void p(androidx.core.graphics.b[] bVarArr) {
        this.a.p(bVarArr);
    }

    void q(androidx.core.graphics.b bVar) {
        this.a.q(bVar);
    }

    void r(g0 g0Var) {
        this.a.r(g0Var);
    }

    void s(androidx.core.graphics.b bVar) {
        this.a.s(bVar);
    }

    public WindowInsets t() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).c;
        }
        return null;
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f1273e = null;
        private static boolean f = false;
        private static Constructor<WindowInsets> g = null;
        private static boolean h = false;
        private WindowInsets c;
        private androidx.core.graphics.b d;

        c() {
            this.c = h();
        }

        private static WindowInsets h() {
            if (!f) {
                try {
                    f1273e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f = true;
            }
            Field field = f1273e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                h = true;
            }
            Constructor<WindowInsets> constructor = g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // androidx.core.view.g0.f
        g0 b() {
            a();
            g0 g0VarU = g0.u(this.c);
            g0VarU.p(this.f1274b);
            g0VarU.s(this.d);
            return g0VarU;
        }

        @Override // androidx.core.view.g0.f
        void d(androidx.core.graphics.b bVar) {
            this.d = bVar;
        }

        @Override // androidx.core.view.g0.f
        void f(androidx.core.graphics.b bVar) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(bVar.a, bVar.f1238b, bVar.c, bVar.d);
            }
        }

        c(g0 g0Var) {
            super(g0Var);
            this.c = g0Var.t();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class d extends f {
        final WindowInsets.Builder c;

        d() {
            this.c = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.g0.f
        g0 b() {
            a();
            g0 g0VarU = g0.u(this.c.build());
            g0VarU.p(this.f1274b);
            return g0VarU;
        }

        @Override // androidx.core.view.g0.f
        void c(androidx.core.graphics.b bVar) {
            this.c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.g0.f
        void d(androidx.core.graphics.b bVar) {
            this.c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.g0.f
        void e(androidx.core.graphics.b bVar) {
            this.c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.g0.f
        void f(androidx.core.graphics.b bVar) {
            this.c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.g0.f
        void g(androidx.core.graphics.b bVar) {
            this.c.setTappableElementInsets(bVar.e());
        }

        d(g0 g0Var) {
            WindowInsets.Builder builder;
            super(g0Var);
            WindowInsets windowInsetsT = g0Var.t();
            if (windowInsetsT != null) {
                builder = new WindowInsets.Builder(windowInsetsT);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.c = builder;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class h extends g {
        private androidx.core.graphics.b n;

        h(g0 g0Var, WindowInsets windowInsets) {
            super(g0Var, windowInsets);
            this.n = null;
        }

        @Override // androidx.core.view.g0.l
        g0 b() {
            return g0.u(this.c.consumeStableInsets());
        }

        @Override // androidx.core.view.g0.l
        g0 c() {
            return g0.u(this.c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.g0.l
        final androidx.core.graphics.b i() {
            if (this.n == null) {
                this.n = androidx.core.graphics.b.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.n;
        }

        @Override // androidx.core.view.g0.l
        boolean n() {
            return this.c.isConsumed();
        }

        @Override // androidx.core.view.g0.l
        public void s(androidx.core.graphics.b bVar) {
            this.n = bVar;
        }

        h(g0 g0Var, h hVar) {
            super(g0Var, hVar);
            this.n = null;
            this.n = hVar.n;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g extends l {
        private static boolean h = false;
        private static Method i;
        private static Class<?> j;
        private static Class<?> k;
        private static Field l;
        private static Field m;
        final WindowInsets c;
        private androidx.core.graphics.b[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.b f1275e;
        private g0 f;
        androidx.core.graphics.b g;

        g(g0 g0Var, WindowInsets windowInsets) {
            super(g0Var);
            this.f1275e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.b t(int i2, boolean z) {
            androidx.core.graphics.b bVarA = androidx.core.graphics.b.f1237e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    bVarA = androidx.core.graphics.b.a(bVarA, u(i3, z));
                }
            }
            return bVarA;
        }

        private androidx.core.graphics.b v() {
            g0 g0Var = this.f;
            return g0Var != null ? g0Var.g() : androidx.core.graphics.b.f1237e;
        }

        private androidx.core.graphics.b w(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                x();
            }
            Method method = i;
            if (method != null && k != null && l != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) l.get(m.get(objInvoke));
                    if (rect != null) {
                        return androidx.core.graphics.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e2) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                j = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                k = cls;
                l = cls.getDeclaredField("mVisibleInsets");
                m = j.getDeclaredField("mAttachInfo");
                l.setAccessible(true);
                m.setAccessible(true);
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
            h = true;
        }

        @Override // androidx.core.view.g0.l
        void d(View view) {
            androidx.core.graphics.b bVarW = w(view);
            if (bVarW == null) {
                bVarW = androidx.core.graphics.b.f1237e;
            }
            q(bVarW);
        }

        @Override // androidx.core.view.g0.l
        void e(g0 g0Var) {
            g0Var.r(this.f);
            g0Var.q(this.g);
        }

        @Override // androidx.core.view.g0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((g) obj).g);
            }
            return false;
        }

        @Override // androidx.core.view.g0.l
        public androidx.core.graphics.b g(int i2) {
            return t(i2, false);
        }

        @Override // androidx.core.view.g0.l
        final androidx.core.graphics.b k() {
            if (this.f1275e == null) {
                this.f1275e = androidx.core.graphics.b.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.f1275e;
        }

        @Override // androidx.core.view.g0.l
        g0 m(int i2, int i3, int i4, int i5) {
            b bVar = new b(g0.u(this.c));
            bVar.c(g0.m(k(), i2, i3, i4, i5));
            bVar.b(g0.m(i(), i2, i3, i4, i5));
            return bVar.a();
        }

        @Override // androidx.core.view.g0.l
        boolean o() {
            return this.c.isRound();
        }

        @Override // androidx.core.view.g0.l
        public void p(androidx.core.graphics.b[] bVarArr) {
            this.d = bVarArr;
        }

        @Override // androidx.core.view.g0.l
        void q(androidx.core.graphics.b bVar) {
            this.g = bVar;
        }

        @Override // androidx.core.view.g0.l
        void r(g0 g0Var) {
            this.f = g0Var;
        }

        protected androidx.core.graphics.b u(int i2, boolean z) {
            androidx.core.graphics.b bVarG;
            int i3;
            if (i2 == 1) {
                return z ? androidx.core.graphics.b.b(0, Math.max(v().f1238b, k().f1238b), 0, 0) : androidx.core.graphics.b.b(0, k().f1238b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    androidx.core.graphics.b bVarV = v();
                    androidx.core.graphics.b bVarI = i();
                    return androidx.core.graphics.b.b(Math.max(bVarV.a, bVarI.a), 0, Math.max(bVarV.c, bVarI.c), Math.max(bVarV.d, bVarI.d));
                }
                androidx.core.graphics.b bVarK = k();
                g0 g0Var = this.f;
                bVarG = g0Var != null ? g0Var.g() : null;
                int iMin = bVarK.d;
                if (bVarG != null) {
                    iMin = Math.min(iMin, bVarG.d);
                }
                return androidx.core.graphics.b.b(bVarK.a, 0, bVarK.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return j();
                }
                if (i2 == 32) {
                    return h();
                }
                if (i2 == 64) {
                    return l();
                }
                if (i2 != 128) {
                    return androidx.core.graphics.b.f1237e;
                }
                g0 g0Var2 = this.f;
                androidx.core.view.d dVarE = g0Var2 != null ? g0Var2.e() : f();
                return dVarE != null ? androidx.core.graphics.b.b(dVarE.b(), dVarE.d(), dVarE.c(), dVarE.a()) : androidx.core.graphics.b.f1237e;
            }
            androidx.core.graphics.b[] bVarArr = this.d;
            bVarG = bVarArr != null ? bVarArr[m.a(8)] : null;
            if (bVarG != null) {
                return bVarG;
            }
            androidx.core.graphics.b bVarK2 = k();
            androidx.core.graphics.b bVarV2 = v();
            int i4 = bVarK2.d;
            if (i4 > bVarV2.d) {
                return androidx.core.graphics.b.b(0, 0, 0, i4);
            }
            androidx.core.graphics.b bVar = this.g;
            return (bVar == null || bVar.equals(androidx.core.graphics.b.f1237e) || (i3 = this.g.d) <= bVarV2.d) ? androidx.core.graphics.b.f1237e : androidx.core.graphics.b.b(0, 0, 0, i3);
        }

        g(g0 g0Var, g gVar) {
            this(g0Var, new WindowInsets(gVar.c));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class j extends i {
        private androidx.core.graphics.b o;
        private androidx.core.graphics.b p;
        private androidx.core.graphics.b q;

        j(g0 g0Var, WindowInsets windowInsets) {
            super(g0Var, windowInsets);
            this.o = null;
            this.p = null;
            this.q = null;
        }

        @Override // androidx.core.view.g0.l
        androidx.core.graphics.b h() {
            if (this.p == null) {
                this.p = androidx.core.graphics.b.d(this.c.getMandatorySystemGestureInsets());
            }
            return this.p;
        }

        @Override // androidx.core.view.g0.l
        androidx.core.graphics.b j() {
            if (this.o == null) {
                this.o = androidx.core.graphics.b.d(this.c.getSystemGestureInsets());
            }
            return this.o;
        }

        @Override // androidx.core.view.g0.l
        androidx.core.graphics.b l() {
            if (this.q == null) {
                this.q = androidx.core.graphics.b.d(this.c.getTappableElementInsets());
            }
            return this.q;
        }

        @Override // androidx.core.view.g0.g, androidx.core.view.g0.l
        g0 m(int i, int i2, int i3, int i4) {
            return g0.u(this.c.inset(i, i2, i3, i4));
        }

        @Override // androidx.core.view.g0.h, androidx.core.view.g0.l
        public void s(androidx.core.graphics.b bVar) {
        }

        j(g0 g0Var, j jVar) {
            super(g0Var, jVar);
            this.o = null;
            this.p = null;
            this.q = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class b {
        private final f a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e();
                return;
            }
            if (i >= 29) {
                this.a = new d();
            } else if (i >= 20) {
                this.a = new c();
            } else {
                this.a = new f();
            }
        }

        public g0 a() {
            return this.a.b();
        }

        @Deprecated
        public b b(androidx.core.graphics.b bVar) {
            this.a.d(bVar);
            return this;
        }

        @Deprecated
        public b c(androidx.core.graphics.b bVar) {
            this.a.f(bVar);
            return this;
        }

        public b(g0 g0Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e(g0Var);
                return;
            }
            if (i >= 29) {
                this.a = new d(g0Var);
            } else if (i >= 20) {
                this.a = new c(g0Var);
            } else {
                this.a = new f(g0Var);
            }
        }
    }

    public g0(g0 g0Var) {
        if (g0Var != null) {
            l lVar = g0Var.a;
            if (Build.VERSION.SDK_INT >= 30 && (lVar instanceof k)) {
                this.a = new k(this, (k) lVar);
            } else if (Build.VERSION.SDK_INT >= 29 && (lVar instanceof j)) {
                this.a = new j(this, (j) lVar);
            } else if (Build.VERSION.SDK_INT >= 28 && (lVar instanceof i)) {
                this.a = new i(this, (i) lVar);
            } else if (Build.VERSION.SDK_INT >= 21 && (lVar instanceof h)) {
                this.a = new h(this, (h) lVar);
            } else if (Build.VERSION.SDK_INT >= 20 && (lVar instanceof g)) {
                this.a = new g(this, (g) lVar);
            } else {
                this.a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.a = new l(this);
    }
}
