package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: OpacityAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class i extends Animation {
    private final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3160b;
    private final float c;

    /* JADX INFO: compiled from: OpacityAnimation.java */
    static class a implements Animation.AnimationListener {
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3161b = false;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.f3161b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (this.a.hasOverlappingRendering() && this.a.getLayerType() == 0) {
                this.f3161b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public i(View view, float f, float f3) {
        this.a = view;
        this.f3160b = f;
        this.c = f3 - f;
        setAnimationListener(new a(view));
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        this.a.setAlpha(this.f3160b + (this.c * f));
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return false;
    }
}
