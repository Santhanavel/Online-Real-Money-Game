package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class RoundedCornersDrawable extends g implements j {
    Type a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f2737b;
    private RectF c;
    private Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f2738e;
    final float[] f;
    final Paint g;
    private boolean h;
    private float i;
    private int j;
    private int k;
    private float l;
    private boolean m;
    private boolean n;
    private final Path o;
    private final Path p;
    private final RectF q;

    public enum Type {
        OVERLAY_COLOR,
        CLIPPING
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.values().length];
            a = iArr;
            try {
                iArr[Type.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Type.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedCornersDrawable(Drawable drawable) {
        super(drawable);
        p1.b.d.c.k.g(drawable);
        this.a = Type.OVERLAY_COLOR;
        this.f2737b = new RectF();
        this.f2738e = new float[8];
        this.f = new float[8];
        this.g = new Paint(1);
        this.h = false;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0;
        this.l = 0.0f;
        this.m = false;
        this.n = false;
        this.o = new Path();
        this.p = new Path();
        this.q = new RectF();
    }

    private void k() {
        float[] fArr;
        this.o.reset();
        this.p.reset();
        this.q.set(getBounds());
        RectF rectF = this.q;
        float f = this.l;
        rectF.inset(f, f);
        if (this.a == Type.OVERLAY_COLOR) {
            this.o.addRect(this.q, Path.Direction.CW);
        }
        if (this.h) {
            this.o.addCircle(this.q.centerX(), this.q.centerY(), Math.min(this.q.width(), this.q.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.o.addRoundRect(this.q, this.f2738e, Path.Direction.CW);
        }
        RectF rectF2 = this.q;
        float f3 = this.l;
        rectF2.inset(-f3, -f3);
        RectF rectF3 = this.q;
        float f4 = this.i;
        rectF3.inset(f4 / 2.0f, f4 / 2.0f);
        if (this.h) {
            this.p.addCircle(this.q.centerX(), this.q.centerY(), Math.min(this.q.width(), this.q.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i = 0;
            while (true) {
                fArr = this.f;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = (this.f2738e[i] + this.l) - (this.i / 2.0f);
                i++;
            }
            this.p.addRoundRect(this.q, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.q;
        float f5 = this.i;
        rectF4.inset((-f5) / 2.0f, (-f5) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.j
    public void a(int i, float f) {
        this.j = i;
        this.i = f;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.j
    public void b(boolean z) {
        this.h = z;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.j
    public void c(boolean z) {
        if (this.n != z) {
            this.n = z;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.j
    public void d(boolean z) {
        this.m = z;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f2737b.set(getBounds());
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.o);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i == 2) {
            if (this.m) {
                RectF rectF = this.c;
                if (rectF == null) {
                    this.c = new RectF(this.f2737b);
                    this.d = new Matrix();
                } else {
                    rectF.set(this.f2737b);
                }
                RectF rectF2 = this.c;
                float f = this.i;
                rectF2.inset(f, f);
                this.d.setRectToRect(this.f2737b, this.c, Matrix.ScaleToFit.FILL);
                int iSave2 = canvas.save();
                canvas.clipRect(this.f2737b);
                canvas.concat(this.d);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.g.setStyle(Paint.Style.FILL);
            this.g.setColor(this.k);
            this.g.setStrokeWidth(0.0f);
            this.g.setFilterBitmap(i());
            this.o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.o, this.g);
            if (this.h) {
                float fWidth = ((this.f2737b.width() - this.f2737b.height()) + this.i) / 2.0f;
                float fHeight = ((this.f2737b.height() - this.f2737b.width()) + this.i) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f2737b;
                    float f3 = rectF3.left;
                    canvas.drawRect(f3, rectF3.top, f3 + fWidth, rectF3.bottom, this.g);
                    RectF rectF4 = this.f2737b;
                    float f4 = rectF4.right;
                    canvas.drawRect(f4 - fWidth, rectF4.top, f4, rectF4.bottom, this.g);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f2737b;
                    float f5 = rectF5.left;
                    float f6 = rectF5.top;
                    canvas.drawRect(f5, f6, rectF5.right, f6 + fHeight, this.g);
                    RectF rectF6 = this.f2737b;
                    float f7 = rectF6.left;
                    float f8 = rectF6.bottom;
                    canvas.drawRect(f7, f8 - fHeight, rectF6.right, f8, this.g);
                }
            }
        }
        if (this.j != 0) {
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setColor(this.j);
            this.g.setStrokeWidth(this.i);
            this.o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.p, this.g);
        }
    }

    @Override // com.facebook.drawee.drawable.j
    public void e(float f) {
        this.l = f;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.j
    public void f(float f) {
        Arrays.fill(this.f2738e, f);
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.j
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f2738e, 0.0f);
        } else {
            p1.b.d.c.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f2738e, 0, 8);
        }
        k();
        invalidateSelf();
    }

    public boolean i() {
        return this.n;
    }

    public void j(int i) {
        this.k = i;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k();
    }
}
