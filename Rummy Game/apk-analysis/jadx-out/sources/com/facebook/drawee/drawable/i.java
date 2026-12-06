package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: OrientedDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends g {
    final Matrix a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2748b;
    private int c;
    private final Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f2749e;

    public i(Drawable drawable, int i, int i2) {
        super(drawable);
        this.d = new Matrix();
        this.f2749e = new RectF();
        this.a = new Matrix();
        this.f2748b = i - (i % 90);
        this.c = (i2 < 0 || i2 > 8) ? 0 : i2;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        if (this.f2748b <= 0 && ((i = this.c) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.a);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.c;
        return (i == 5 || i == 7 || this.f2748b % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.c;
        return (i == 5 || i == 7 || this.f2748b % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.r
    public void getTransform(Matrix matrix) {
        getParentTransform(matrix);
        if (this.a.isIdentity()) {
            return;
        }
        matrix.preConcat(this.a);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i;
        Drawable current = getCurrent();
        if (this.f2748b <= 0 && ((i = this.c) == 0 || i == 1)) {
            current.setBounds(rect);
            return;
        }
        int i2 = this.c;
        if (i2 == 2) {
            this.a.setScale(-1.0f, 1.0f);
        } else if (i2 == 7) {
            this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.a.postScale(-1.0f, 1.0f);
        } else if (i2 == 4) {
            this.a.setScale(1.0f, -1.0f);
        } else if (i2 != 5) {
            this.a.setRotate(this.f2748b, rect.centerX(), rect.centerY());
        } else {
            this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.a.postScale(1.0f, -1.0f);
        }
        this.d.reset();
        this.a.invert(this.d);
        this.f2749e.set(rect);
        this.d.mapRect(this.f2749e);
        RectF rectF = this.f2749e;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
