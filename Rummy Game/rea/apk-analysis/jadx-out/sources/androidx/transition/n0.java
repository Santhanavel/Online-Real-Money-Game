package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
class n0 {
    private static final t0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f1676b;

    /* JADX INFO: compiled from: ViewUtils.java */
    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(n0.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            n0.h(view, f.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return androidx.core.view.w.s(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            androidx.core.view.w.v0(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new s0();
        } else if (i >= 23) {
            a = new r0();
        } else if (i >= 22) {
            a = new q0();
        } else if (i >= 21) {
            a = new p0();
        } else if (i >= 19) {
            a = new o0();
        } else {
            a = new t0();
        }
        f1676b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        a.a(view);
    }

    static m0 b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new l0(view) : k0.e(view);
    }

    static float c(View view) {
        return a.c(view);
    }

    static y0 d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new x0(view) : new w0(view.getWindowToken());
    }

    static void e(View view) {
        a.d(view);
    }

    static void f(View view, Matrix matrix) {
        a.e(view, matrix);
    }

    static void g(View view, int i, int i2, int i3, int i4) {
        a.f(view, i, i2, i3, i4);
    }

    static void h(View view, float f) {
        a.g(view, f);
    }

    static void i(View view, int i) {
        a.h(view, i);
    }

    static void j(View view, Matrix matrix) {
        a.i(view, matrix);
    }

    static void k(View view, Matrix matrix) {
        a.j(view, matrix);
    }
}
