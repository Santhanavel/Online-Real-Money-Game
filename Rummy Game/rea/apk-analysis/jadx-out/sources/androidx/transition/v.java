package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: Slide.java */
/* JADX INFO: loaded from: classes.dex */
public class v extends u0 {
    private static final TimeInterpolator b0 = new DecelerateInterpolator();
    private static final TimeInterpolator c0 = new AccelerateInterpolator();
    private static final g d0 = new a();
    private static final g e0 = new b();
    private static final g f0 = new c();
    private static final g g0 = new d();
    private static final g h0 = new e();
    private static final g i0 = new f();
    private g a0 = i0;

    /* JADX INFO: compiled from: Slide.java */
    static class a extends h {
        a() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    static class b extends h {
        b() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float b(ViewGroup viewGroup, View view) {
            return androidx.core.view.w.A(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    static class c extends i {
        c() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    static class d extends h {
        d() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    static class e extends h {
        e() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float b(ViewGroup viewGroup, View view) {
            return androidx.core.view.w.A(viewGroup) == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    static class f extends i {
        f() {
            super(null);
        }

        @Override // androidx.transition.v.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    private interface g {
        float a(ViewGroup viewGroup, View view);

        float b(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: compiled from: Slide.java */
    private static abstract class h implements g {
        private h() {
        }

        @Override // androidx.transition.v.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    private static abstract class i implements g {
        private i() {
        }

        @Override // androidx.transition.v.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    public v(int i2) {
        t0(i2);
    }

    private void l0(c0 c0Var) {
        int[] iArr = new int[2];
        c0Var.f1642b.getLocationOnScreen(iArr);
        c0Var.a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.u0, androidx.transition.w
    public void f(c0 c0Var) {
        super.f(c0Var);
        l0(c0Var);
    }

    @Override // androidx.transition.u0, androidx.transition.w
    public void i(c0 c0Var) {
        super.i(c0Var);
        l0(c0Var);
    }

    @Override // androidx.transition.u0
    public Animator o0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        if (c0Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) c0Var2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return e0.a(view, c0Var2, iArr[0], iArr[1], this.a0.b(viewGroup, view), this.a0.a(viewGroup, view), translationX, translationY, b0, this);
    }

    @Override // androidx.transition.u0
    public Animator q0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        if (c0Var == null) {
            return null;
        }
        int[] iArr = (int[]) c0Var.a.get("android:slide:screenPosition");
        return e0.a(view, c0Var, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.a0.b(viewGroup, view), this.a0.a(viewGroup, view), c0, this);
    }

    public void t0(int i2) {
        if (i2 == 3) {
            this.a0 = d0;
        } else if (i2 == 5) {
            this.a0 = g0;
        } else if (i2 == 48) {
            this.a0 = f0;
        } else if (i2 == 80) {
            this.a0 = i0;
        } else if (i2 == 8388611) {
            this.a0 = e0;
        } else {
            if (i2 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.a0 = h0;
        }
        u uVar = new u();
        uVar.j(i2);
        f0(uVar);
    }
}
