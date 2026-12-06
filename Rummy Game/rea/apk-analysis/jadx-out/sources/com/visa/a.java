package com.visa;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes3.dex */
class a {
    static Animation a(float f, float f3, float f4, float f5, int i, float f6, int i2, float f7, long j) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f3, f4, f5, i, f6, i2, f7);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(j);
        return scaleAnimation;
    }

    static Animation b(float f, float f3, int i, float f4, int i2, float f5, long j) {
        RotateAnimation rotateAnimation = new RotateAnimation(f, f3, i, f4, i2, f5);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(j);
        return rotateAnimation;
    }

    static Animation c(float f, float f3, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f3);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setDuration(j);
        return alphaAnimation;
    }

    static Animation d(int i, float f, int i2, float f3, int i3, float f4, int i4, float f5, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(i, f, i2, f3, i3, f4, i4, f5);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(j);
        return translateAnimation;
    }
}
