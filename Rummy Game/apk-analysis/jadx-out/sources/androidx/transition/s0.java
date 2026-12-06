package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: classes.dex */
class s0 extends r0 {
    s0() {
    }

    @Override // androidx.transition.o0, androidx.transition.t0
    public float c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.p0, androidx.transition.t0
    public void e(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.q0, androidx.transition.t0
    public void f(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.transition.o0, androidx.transition.t0
    public void g(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // androidx.transition.r0, androidx.transition.t0
    public void h(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // androidx.transition.p0, androidx.transition.t0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.p0, androidx.transition.t0
    public void j(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
