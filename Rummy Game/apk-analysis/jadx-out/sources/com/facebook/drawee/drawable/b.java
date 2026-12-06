package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: compiled from: AutoRotateDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends g implements Runnable {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2742b;
    float c;
    private boolean d;

    public b(Drawable drawable, int i) {
        this(drawable, i, true);
    }

    private int i() {
        return (int) ((20.0f / this.a) * 360.0f);
    }

    private void j() {
        if (this.d) {
            return;
        }
        this.d = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        float f = this.c;
        if (!this.f2742b) {
            f = 360.0f - f;
        }
        canvas.rotate(f, bounds.left + (i / 2), bounds.top + (i2 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        j();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d = false;
        this.c += i();
        invalidateSelf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Drawable drawable, int i, boolean z) {
        super(drawable);
        p1.b.d.c.k.g(drawable);
        this.c = 0.0f;
        this.d = false;
        this.a = i;
        this.f2742b = z;
    }
}
