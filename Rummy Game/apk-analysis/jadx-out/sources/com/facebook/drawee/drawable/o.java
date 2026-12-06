package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: ScaleTypeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends g {
    p.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f2756b;
    PointF c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2757e;
    Matrix f;
    private Matrix g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Drawable drawable, p.b bVar) {
        super(drawable);
        p1.b.d.c.k.g(drawable);
        this.c = null;
        this.d = 0;
        this.f2757e = 0;
        this.g = new Matrix();
        this.a = bVar;
    }

    private void j() {
        boolean z;
        p.b bVar = this.a;
        boolean z2 = true;
        if (bVar instanceof p.n) {
            Object state = ((p.n) bVar).getState();
            z = state == null || !state.equals(this.f2756b);
            this.f2756b = state;
        } else {
            z = false;
        }
        if (this.d == getCurrent().getIntrinsicWidth() && this.f2757e == getCurrent().getIntrinsicHeight()) {
            z2 = false;
        }
        if (z2 || z) {
            i();
        }
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        j();
        if (this.f == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.r
    public void getTransform(Matrix matrix) {
        getParentTransform(matrix);
        j();
        Matrix matrix2 = this.f;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    void i() {
        Drawable current = getCurrent();
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.d = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f2757e = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f = null;
            return;
        }
        if (this.a == p.b.a) {
            current.setBounds(bounds);
            this.f = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        p.b bVar = this.a;
        Matrix matrix = this.g;
        PointF pointF = this.c;
        float f = pointF != null ? pointF.x : 0.5f;
        PointF pointF2 = this.c;
        bVar.getTransform(matrix, bounds, intrinsicWidth, intrinsicHeight, f, pointF2 != null ? pointF2.y : 0.5f);
        this.f = this.g;
    }

    public PointF k() {
        return this.c;
    }

    public p.b l() {
        return this.a;
    }

    public void m(PointF pointF) {
        if (p1.b.d.c.j.a(this.c, pointF)) {
            return;
        }
        if (pointF == null) {
            this.c = null;
        } else {
            if (this.c == null) {
                this.c = new PointF();
            }
            this.c.set(pointF);
        }
        i();
        invalidateSelf();
    }

    public void n(p.b bVar) {
        if (p1.b.d.c.j.a(this.a, bVar)) {
            return;
        }
        this.a = bVar;
        this.f2756b = null;
        i();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        i();
    }

    @Override // com.facebook.drawee.drawable.g
    public Drawable setCurrent(Drawable drawable) {
        Drawable current = super.setCurrent(drawable);
        i();
        return current;
    }
}
