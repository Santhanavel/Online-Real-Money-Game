package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi19.java */
/* JADX INFO: loaded from: classes.dex */
class o0 extends t0 {
    private static boolean f = true;

    o0() {
    }

    @Override // androidx.transition.t0
    public void a(View view) {
    }

    @Override // androidx.transition.t0
    @SuppressLint({"NewApi"})
    public float c(View view) {
        if (f) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.t0
    public void d(View view) {
    }

    @Override // androidx.transition.t0
    @SuppressLint({"NewApi"})
    public void g(View view, float f3) {
        if (f) {
            try {
                view.setTransitionAlpha(f3);
                return;
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        view.setAlpha(f3);
    }
}
