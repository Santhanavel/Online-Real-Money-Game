package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: PositionAndSizeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends Animation implements g {
    private final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3162b;
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3163e;
    private int f;
    private int g;
    private int h;
    private int i;

    public j(View view, int i, int i2, int i3, int i4) {
        this.a = view;
        b(i, i2, i3, i4);
    }

    private void b(int i, int i2, int i3, int i4) {
        this.f3162b = this.a.getX() - this.a.getTranslationX();
        this.c = this.a.getY() - this.a.getTranslationY();
        this.f = this.a.getWidth();
        int height = this.a.getHeight();
        this.g = height;
        this.d = i - this.f3162b;
        this.f3163e = i2 - this.c;
        this.h = i3 - this.f;
        this.i = i4 - height;
    }

    @Override // com.facebook.react.uimanager.layoutanimation.g
    public void a(int i, int i2, int i3, int i4) {
        b(i, i2, i3, i4);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        float f3 = this.f3162b + (this.d * f);
        float f4 = this.c + (this.f3163e * f);
        this.a.layout(Math.round(f3), Math.round(f4), Math.round(f3 + this.f + (this.h * f)), Math.round(f4 + this.g + (this.i * f)));
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
