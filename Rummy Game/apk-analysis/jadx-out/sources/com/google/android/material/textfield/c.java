package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.q.k;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
class c extends com.google.android.material.q.g {
    private final Paint w;
    private final RectF x;
    private int y;

    c() {
        this(null);
    }

    private void h0(Canvas canvas) {
        if (o0(getCallback())) {
            return;
        }
        canvas.restoreToCount(this.y);
    }

    private void i0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!o0(callback)) {
            k0(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() != 2) {
            view.setLayerType(2, null);
        }
    }

    private void k0(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.y = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.y = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    private void n0() {
        this.w.setStyle(Paint.Style.FILL_AND_STROKE);
        this.w.setColor(-1);
        this.w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    private boolean o0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        i0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.x, this.w);
        h0(canvas);
    }

    boolean g0() {
        return !this.x.isEmpty();
    }

    void j0() {
        l0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void l0(float f, float f3, float f4, float f5) {
        RectF rectF = this.x;
        if (f == rectF.left && f3 == rectF.top && f4 == rectF.right && f5 == rectF.bottom) {
            return;
        }
        this.x.set(f, f3, f4, f5);
        invalidateSelf();
    }

    void m0(RectF rectF) {
        l0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    c(k kVar) {
        super(kVar == null ? new k() : kVar);
        this.w = new Paint(1);
        n0();
        this.x = new RectF();
    }
}
