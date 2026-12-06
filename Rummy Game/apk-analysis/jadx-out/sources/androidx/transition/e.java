package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ChangeTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends w {
    private static final String[] b0 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    private static final Property<C0080e, float[]> c0 = new a(float[].class, "nonTranslations");
    private static final Property<C0080e, PointF> d0 = new b(PointF.class, "translations");
    private static final boolean e0;
    boolean Y = true;
    private boolean Z = true;
    private Matrix a0 = new Matrix();

    /* JADX INFO: compiled from: ChangeTransform.java */
    static class a extends Property<C0080e, float[]> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(C0080e c0080e) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C0080e c0080e, float[] fArr) {
            c0080e.d(fArr);
        }
    }

    /* JADX INFO: compiled from: ChangeTransform.java */
    static class b extends Property<C0080e, PointF> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(C0080e c0080e) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C0080e c0080e, PointF pointF) {
            c0080e.c(pointF);
        }
    }

    /* JADX INFO: compiled from: ChangeTransform.java */
    class c extends AnimatorListenerAdapter {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Matrix f1652b = new Matrix();
        final /* synthetic */ boolean c;
        final /* synthetic */ Matrix d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f1653e;
        final /* synthetic */ f f;
        final /* synthetic */ C0080e g;

        c(boolean z, Matrix matrix, View view, f fVar, C0080e c0080e) {
            this.c = z;
            this.d = matrix;
            this.f1653e = view;
            this.f = fVar;
            this.g = c0080e;
        }

        private void a(Matrix matrix) {
            this.f1652b.set(matrix);
            this.f1653e.setTag(R$id.transition_transform, this.f1652b);
            this.f.a(this.f1653e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                if (this.c && e.this.Y) {
                    a(this.d);
                } else {
                    this.f1653e.setTag(R$id.transition_transform, null);
                    this.f1653e.setTag(R$id.parent_matrix, null);
                }
            }
            n0.f(this.f1653e, null);
            this.f.a(this.f1653e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a(this.g.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            e.q0(this.f1653e);
        }
    }

    /* JADX INFO: compiled from: ChangeTransform.java */
    private static class d extends x {
        private View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i f1654b;

        d(View view, i iVar) {
            this.a = view;
            this.f1654b = iVar;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void b(w wVar) {
            this.f1654b.setVisibility(4);
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            wVar.V(this);
            m.b(this.a);
            this.a.setTag(R$id.transition_transform, null);
            this.a.setTag(R$id.parent_matrix, null);
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void e(w wVar) {
            this.f1654b.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeTransform.java */
    private static class C0080e {
        private final Matrix a = new Matrix();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f1655b;
        private final float[] c;
        private float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f1656e;

        C0080e(View view, float[] fArr) {
            this.f1655b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.c = fArr2;
            this.d = fArr2[2];
            this.f1656e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.c;
            fArr[2] = this.d;
            fArr[5] = this.f1656e;
            this.a.setValues(fArr);
            n0.f(this.f1655b, this.a);
        }

        Matrix a() {
            return this.a;
        }

        void c(PointF pointF) {
            this.d = pointF.x;
            this.f1656e = pointF.y;
            b();
        }

        void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.c, 0, fArr.length);
            b();
        }
    }

    /* JADX INFO: compiled from: ChangeTransform.java */
    private static class f {
        final float a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f1657b;
        final float c;
        final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final float f1658e;
        final float f;
        final float g;
        final float h;

        f(View view) {
            this.a = view.getTranslationX();
            this.f1657b = view.getTranslationY();
            this.c = androidx.core.view.w.L(view);
            this.d = view.getScaleX();
            this.f1658e = view.getScaleY();
            this.f = view.getRotationX();
            this.g = view.getRotationY();
            this.h = view.getRotation();
        }

        public void a(View view) {
            e.s0(view, this.a, this.f1657b, this.c, this.d, this.f1658e, this.f, this.g, this.h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.a == this.a && fVar.f1657b == this.f1657b && fVar.c == this.c && fVar.d == this.d && fVar.f1658e == this.f1658e && fVar.f == this.f && fVar.g == this.g && fVar.h == this.h;
        }

        public int hashCode() {
            float f = this.a;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f3 = this.f1657b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f1658e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
            float f9 = this.h;
            return iFloatToIntBits7 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0);
        }
    }

    static {
        e0 = Build.VERSION.SDK_INT >= 21;
    }

    private void l0(c0 c0Var) {
        View view = c0Var.f1642b;
        if (view.getVisibility() == 8) {
            return;
        }
        c0Var.a.put("android:changeTransform:parent", view.getParent());
        c0Var.a.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        c0Var.a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.Z) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            n0.j(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            c0Var.a.put("android:changeTransform:parentMatrix", matrix2);
            c0Var.a.put("android:changeTransform:intermediateMatrix", view.getTag(R$id.transition_transform));
            c0Var.a.put("android:changeTransform:intermediateParentMatrix", view.getTag(R$id.parent_matrix));
        }
    }

    private void n0(ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        View view = c0Var2.f1642b;
        Matrix matrix = new Matrix((Matrix) c0Var2.a.get("android:changeTransform:parentMatrix"));
        n0.k(viewGroup, matrix);
        i iVarA = m.a(view, viewGroup, matrix);
        if (iVarA == null) {
            return;
        }
        iVarA.a((ViewGroup) c0Var.a.get("android:changeTransform:parent"), c0Var.f1642b);
        w wVar = this;
        while (true) {
            a0 a0Var = wVar.r;
            if (a0Var == null) {
                break;
            } else {
                wVar = a0Var;
            }
        }
        wVar.a(new d(view, iVarA));
        if (e0) {
            View view2 = c0Var.f1642b;
            if (view2 != c0Var2.f1642b) {
                n0.h(view2, 0.0f);
            }
            n0.h(view, 1.0f);
        }
    }

    private ObjectAnimator o0(c0 c0Var, c0 c0Var2, boolean z) {
        Matrix matrix = (Matrix) c0Var.a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) c0Var2.a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = n.a;
        }
        if (matrix2 == null) {
            matrix2 = n.a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        f fVar = (f) c0Var2.a.get("android:changeTransform:transforms");
        View view = c0Var2.f1642b;
        q0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        C0080e c0080e = new C0080e(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c0080e, PropertyValuesHolder.ofObject(c0, new g(new float[9]), fArr, fArr2), r.a(d0, v().a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        c cVar = new c(z, matrix3, view, fVar, c0080e);
        objectAnimatorOfPropertyValuesHolder.addListener(cVar);
        androidx.transition.a.a(objectAnimatorOfPropertyValuesHolder, cVar);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001d  */
    private boolean p0(ViewGroup viewGroup, ViewGroup viewGroup2) {
        boolean z = true;
        if (K(viewGroup) && K(viewGroup2)) {
            c0 c0VarT = t(viewGroup, true);
            if (c0VarT == null) {
                return false;
            }
            if (viewGroup2 != c0VarT.f1642b) {
                z = false;
            }
        } else if (viewGroup != viewGroup2) {
            z = false;
        }
        return z;
    }

    static void q0(View view) {
        s0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void r0(c0 c0Var, c0 c0Var2) {
        Matrix matrix = (Matrix) c0Var2.a.get("android:changeTransform:parentMatrix");
        c0Var2.f1642b.setTag(R$id.parent_matrix, matrix);
        Matrix matrix2 = this.a0;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) c0Var.a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            c0Var.a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) c0Var.a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    static void s0(View view, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        view.setTranslationX(f3);
        view.setTranslationY(f4);
        androidx.core.view.w.H0(view, f5);
        view.setScaleX(f6);
        view.setScaleY(f7);
        view.setRotationX(f8);
        view.setRotationY(f9);
        view.setRotation(f10);
    }

    @Override // androidx.transition.w
    public String[] E() {
        return b0;
    }

    @Override // androidx.transition.w
    public void f(c0 c0Var) {
        l0(c0Var);
    }

    @Override // androidx.transition.w
    public void i(c0 c0Var) {
        l0(c0Var);
        if (e0) {
            return;
        }
        ((ViewGroup) c0Var.f1642b.getParent()).startViewTransition(c0Var.f1642b);
    }

    @Override // androidx.transition.w
    public Animator m(ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        if (c0Var == null || c0Var2 == null || !c0Var.a.containsKey("android:changeTransform:parent") || !c0Var2.a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) c0Var.a.get("android:changeTransform:parent");
        boolean z = this.Z && !p0(viewGroup2, (ViewGroup) c0Var2.a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) c0Var.a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            c0Var.a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) c0Var.a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            c0Var.a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            r0(c0Var, c0Var2);
        }
        ObjectAnimator objectAnimatorO0 = o0(c0Var, c0Var2, z);
        if (z && objectAnimatorO0 != null && this.Y) {
            n0(viewGroup, c0Var, c0Var2);
        } else if (!e0) {
            viewGroup2.endViewTransition(c0Var.f1642b);
        }
        return objectAnimatorO0;
    }
}
