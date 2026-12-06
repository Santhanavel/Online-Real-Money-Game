package com.facebook.drawee.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: RoundedBitmapDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends m {
    private final Paint S;
    private final Paint T;
    private final Bitmap U;
    private WeakReference<Bitmap> V;

    public k(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        this.S = new Paint();
        this.T = new Paint(1);
        this.U = bitmap;
        if (paint != null) {
            this.S.set(paint);
        }
        this.S.setFlags(1);
        this.T.setStyle(Paint.Style.STROKE);
    }

    private void l() {
        WeakReference<Bitmap> weakReference = this.V;
        if (weakReference == null || weakReference.get() != this.U) {
            this.V = new WeakReference<>(this.U);
            Paint paint = this.S;
            Bitmap bitmap = this.U;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            this.f = true;
        }
        if (this.f) {
            this.S.getShader().setLocalMatrix(this.x);
            this.f = false;
        }
        this.S.setFilterBitmap(g());
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("RoundedBitmapDrawable#draw");
        }
        if (!i()) {
            super.draw(canvas);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
                return;
            }
            return;
        }
        k();
        j();
        l();
        int iSave = canvas.save();
        canvas.concat(this.f2755u);
        canvas.drawPath(this.f2753e, this.S);
        float f = this.d;
        if (f > 0.0f) {
            this.T.setStrokeWidth(f);
            this.T.setColor(e.c(this.g, this.S.getAlpha()));
            canvas.drawPath(this.h, this.T);
        }
        canvas.restoreToCount(iSave);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    @Override // com.facebook.drawee.drawable.m
    boolean i() {
        return super.i() && this.U != null;
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        if (i != this.S.getAlpha()) {
            this.S.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.S.setColorFilter(colorFilter);
    }
}
