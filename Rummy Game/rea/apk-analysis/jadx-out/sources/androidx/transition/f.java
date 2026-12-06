package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends u0 {

    /* JADX INFO: compiled from: Fade.java */
    class a extends x {
        final /* synthetic */ View a;

        a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            n0.h(this.a, 1.0f);
            n0.a(this.a);
            wVar.V(this);
        }
    }

    /* JADX INFO: compiled from: Fade.java */
    private static class b extends AnimatorListenerAdapter {
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1662b = false;

        b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n0.h(this.a, 1.0f);
            if (this.f1662b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (androidx.core.view.w.Q(this.a) && this.a.getLayerType() == 0) {
                this.f1662b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public f(int i) {
        s0(i);
    }

    private Animator t0(View view, float f, float f3) {
        if (f == f3) {
            return null;
        }
        n0.h(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, n0.f1676b, f3);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float u0(c0 c0Var, float f) {
        Float f3;
        return (c0Var == null || (f3 = (Float) c0Var.a.get("android:fade:transitionAlpha")) == null) ? f : f3.floatValue();
    }

    @Override // androidx.transition.u0, androidx.transition.w
    public void i(c0 c0Var) {
        super.i(c0Var);
        c0Var.a.put("android:fade:transitionAlpha", Float.valueOf(n0.c(c0Var.f1642b)));
    }

    @Override // androidx.transition.u0
    public Animator o0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        float fU0 = u0(c0Var, 0.0f);
        return t0(view, fU0 != 1.0f ? fU0 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.u0
    public Animator q0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        n0.e(view);
        return t0(view, u0(c0Var, 1.0f), 0.0f);
    }
}
