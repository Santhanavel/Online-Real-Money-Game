package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
class v extends q {
    private final SeekBar d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1091e;
    private ColorStateList f;
    private PorterDuff.Mode g;
    private boolean h;
    private boolean i;

    v(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.d = seekBar;
    }

    private void f() {
        if (this.f1091e != null) {
            if (this.h || this.i) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(this.f1091e.mutate());
                this.f1091e = drawableR;
                if (this.h) {
                    androidx.core.graphics.drawable.a.o(drawableR, this.f);
                }
                if (this.i) {
                    androidx.core.graphics.drawable.a.p(this.f1091e, this.g);
                }
                if (this.f1091e.isStateful()) {
                    this.f1091e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.q
    void c(AttributeSet attributeSet, int i) {
        super.c(attributeSet, i);
        x0 x0VarV = x0.v(this.d.getContext(), attributeSet, R$styleable.AppCompatSeekBar, i, 0);
        SeekBar seekBar = this.d;
        androidx.core.view.w.n0(seekBar, seekBar.getContext(), R$styleable.AppCompatSeekBar, attributeSet, x0VarV.r(), i, 0);
        Drawable drawableH = x0VarV.h(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableH != null) {
            this.d.setThumb(drawableH);
        }
        j(x0VarV.g(R$styleable.AppCompatSeekBar_tickMark));
        if (x0VarV.s(R$styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.g = e0.e(x0VarV.k(R$styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.g);
            this.i = true;
        }
        if (x0VarV.s(R$styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f = x0VarV.c(R$styleable.AppCompatSeekBar_tickMarkTint);
            this.h = true;
        }
        x0VarV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1091e != null) {
            int max = this.d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1091e.getIntrinsicWidth();
                int intrinsicHeight = this.f1091e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1091e.setBounds(-i, -i2, i, i2);
                float width = ((this.d.getWidth() - this.d.getPaddingLeft()) - this.d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.d.getPaddingLeft(), this.d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1091e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1091e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.d.getDrawableState())) {
            this.d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1091e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1091e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1091e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.d);
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.view.w.A(this.d));
            if (drawable.isStateful()) {
                drawable.setState(this.d.getDrawableState());
            }
            f();
        }
        this.d.invalidate();
    }
}
