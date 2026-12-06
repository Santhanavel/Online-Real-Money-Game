package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: TranslationAnimationCreator.java */
/* JADX INFO: loaded from: classes.dex */
class e0 {

    /* JADX INFO: compiled from: TranslationAnimationCreator.java */
    private static class a extends AnimatorListenerAdapter implements w.f {
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f1659b;
        private final int c;
        private final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f1660e;
        private float f;
        private float g;
        private final float h;
        private final float i;

        a(View view, View view2, int i, int i2, float f, float f3) {
            this.f1659b = view;
            this.a = view2;
            this.c = i - Math.round(view.getTranslationX());
            this.d = i2 - Math.round(this.f1659b.getTranslationY());
            this.h = f;
            this.i = f3;
            int[] iArr = (int[]) this.a.getTag(R$id.transition_position);
            this.f1660e = iArr;
            if (iArr != null) {
                this.a.setTag(R$id.transition_position, null);
            }
        }

        @Override // androidx.transition.w.f
        public void a(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void b(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            this.f1659b.setTranslationX(this.h);
            this.f1659b.setTranslationY(this.i);
            wVar.V(this);
        }

        @Override // androidx.transition.w.f
        public void d(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void e(w wVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f1660e == null) {
                this.f1660e = new int[2];
            }
            this.f1660e[0] = Math.round(this.c + this.f1659b.getTranslationX());
            this.f1660e[1] = Math.round(this.d + this.f1659b.getTranslationY());
            this.a.setTag(R$id.transition_position, this.f1660e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f = this.f1659b.getTranslationX();
            this.g = this.f1659b.getTranslationY();
            this.f1659b.setTranslationX(this.h);
            this.f1659b.setTranslationY(this.i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f1659b.setTranslationX(this.f);
            this.f1659b.setTranslationY(this.g);
        }
    }

    static Animator a(View view, c0 c0Var, int i, int i2, float f, float f3, float f4, float f5, TimeInterpolator timeInterpolator, w wVar) {
        float f6;
        float f7;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) c0Var.f1642b.getTag(R$id.transition_position);
        if (iArr != null) {
            f6 = (iArr[0] - i) + translationX;
            f7 = (iArr[1] - i2) + translationY;
        } else {
            f6 = f;
            f7 = f3;
        }
        int iRound = i + Math.round(f6 - translationX);
        int iRound2 = i2 + Math.round(f7 - translationY);
        view.setTranslationX(f6);
        view.setTranslationY(f7);
        if (f6 == f4 && f7 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f6, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f7, f5));
        a aVar = new a(view, c0Var.f1642b, iRound, iRound2, translationX, translationY);
        wVar.a(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        androidx.transition.a.a(objectAnimatorOfPropertyValuesHolder, aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
