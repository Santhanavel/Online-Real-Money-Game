package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.b.c;
import com.yalantis.ucrop.c.d;
import com.yalantis.ucrop.d.g;
import com.yalantis.ucrop.task.BitmapCropTask;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: CropImageView.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.yalantis.ucrop.view.b {
    private int A;
    private int B;
    private long C;
    private final RectF r;
    private final Matrix s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5562t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5563u;
    private c v;
    private Runnable w;
    private Runnable x;
    private float y;
    private float z;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CropImageView.java */
    private static class RunnableC0316a implements Runnable {
        private final WeakReference<a> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5564b;
        private final long c = System.currentTimeMillis();
        private final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f5565e;
        private final float f;
        private final float g;
        private final float h;
        private final float i;
        private final boolean j;

        public RunnableC0316a(a aVar, long j, float f, float f3, float f4, float f5, float f6, float f7, boolean z) {
            this.a = new WeakReference<>(aVar);
            this.f5564b = j;
            this.d = f;
            this.f5565e = f3;
            this.f = f4;
            this.g = f5;
            this.h = f6;
            this.i = f7;
            this.j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.a.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f5564b, System.currentTimeMillis() - this.c);
            float fB = com.yalantis.ucrop.d.b.b(fMin, 0.0f, this.f, this.f5564b);
            float fB2 = com.yalantis.ucrop.d.b.b(fMin, 0.0f, this.g, this.f5564b);
            float fA = com.yalantis.ucrop.d.b.a(fMin, 0.0f, this.i, this.f5564b);
            if (fMin < this.f5564b) {
                float[] fArr = aVar.d;
                aVar.m(fB - (fArr[0] - this.d), fB2 - (fArr[1] - this.f5565e));
                if (!this.j) {
                    aVar.D(this.h + fA, aVar.r.centerX(), aVar.r.centerY());
                }
                if (aVar.v()) {
                    return;
                }
                aVar.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: CropImageView.java */
    private static class b implements Runnable {
        private final WeakReference<a> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5566b;
        private final long c = System.currentTimeMillis();
        private final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f5567e;
        private final float f;
        private final float g;

        public b(a aVar, long j, float f, float f3, float f4, float f5) {
            this.a = new WeakReference<>(aVar);
            this.f5566b = j;
            this.d = f;
            this.f5567e = f3;
            this.f = f4;
            this.g = f5;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.a.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f5566b, System.currentTimeMillis() - this.c);
            float fA = com.yalantis.ucrop.d.b.a(fMin, 0.0f, this.f5567e, this.f5566b);
            if (fMin >= this.f5566b) {
                aVar.z();
            } else {
                aVar.D(this.d + fA, this.f, this.g);
                aVar.post(this);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(float f, float f3) {
        float fWidth = this.r.width();
        float fHeight = this.r.height();
        float fMax = Math.max(this.r.width() / f, this.r.height() / f3);
        RectF rectF = this.r;
        float f4 = ((fWidth - (f * fMax)) / 2.0f) + rectF.left;
        float f5 = ((fHeight - (f3 * fMax)) / 2.0f) + rectF.top;
        this.f.reset();
        this.f.postScale(fMax, fMax);
        this.f.postTranslate(f4, f5);
        setImageMatrix(this.f);
    }

    private float[] q() {
        this.s.reset();
        this.s.setRotate(-getCurrentAngle());
        float[] fArr = this.c;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrB = g.b(this.r);
        this.s.mapPoints(fArrCopyOf);
        this.s.mapPoints(fArrB);
        RectF rectFD = g.d(fArrCopyOf);
        RectF rectFD2 = g.d(fArrB);
        float f = rectFD.left - rectFD2.left;
        float f3 = rectFD.top - rectFD2.top;
        float f4 = rectFD.right - rectFD2.right;
        float f5 = rectFD.bottom - rectFD2.bottom;
        float[] fArr2 = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr2[0] = f;
        if (f3 <= 0.0f) {
            f3 = 0.0f;
        }
        fArr2[1] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr2[2] = f4;
        if (f5 >= 0.0f) {
            f5 = 0.0f;
        }
        fArr2[3] = f5;
        this.s.reset();
        this.s.setRotate(getCurrentAngle());
        this.s.mapPoints(fArr2);
        return fArr2;
    }

    private void r() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        s(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    private void s(float f, float f3) {
        float fMin = Math.min(Math.min(this.r.width() / f, this.r.width() / f3), Math.min(this.r.height() / f3, this.r.height() / f));
        this.z = fMin;
        this.y = fMin * this.f5563u;
    }

    protected void B(float f, float f3, float f4, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j, currentScale, f - currentScale, f3, f4);
        this.x = bVar;
        post(bVar);
    }

    public void C(float f) {
        D(f, this.r.centerX(), this.r.centerY());
    }

    public void D(float f, float f3, float f4) {
        if (f <= getMaxScale()) {
            l(f / getCurrentScale(), f3, f4);
        }
    }

    public void E(float f) {
        F(f, this.r.centerX(), this.r.centerY());
    }

    public void F(float f, float f3, float f4) {
        if (f >= getMinScale()) {
            l(f / getCurrentScale(), f3, f4);
        }
    }

    public c getCropBoundsChangeListener() {
        return this.v;
    }

    public float getMaxScale() {
        return this.y;
    }

    public float getMinScale() {
        return this.z;
    }

    public float getTargetAspectRatio() {
        return this.f5562t;
    }

    @Override // com.yalantis.ucrop.view.b
    protected void j() {
        super.j();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f5562t == 0.0f) {
            this.f5562t = intrinsicWidth / intrinsicHeight;
        }
        int i = this.g;
        float f = this.f5562t;
        int i2 = (int) (i / f);
        int i3 = this.h;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.r.set(i5, 0.0f, i4 + i5, i3);
        } else {
            int i6 = (i3 - i2) / 2;
            this.r.set(0.0f, i6, i, i2 + i6);
        }
        s(intrinsicWidth, intrinsicHeight);
        A(intrinsicWidth, intrinsicHeight);
        c cVar = this.v;
        if (cVar != null) {
            cVar.a(this.f5562t);
        }
        com.yalantis.ucrop.view.b.InterfaceC0317b interfaceC0317b = this.i;
        if (interfaceC0317b != null) {
            interfaceC0317b.d(getCurrentScale());
            this.i.a(getCurrentAngle());
        }
    }

    @Override // com.yalantis.ucrop.view.b
    public void l(float f, float f3, float f4) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.l(f, f3, f4);
        } else {
            if (f >= 1.0f || getCurrentScale() * f < getMinScale()) {
                return;
            }
            super.l(f, f3, f4);
        }
    }

    public void setCropBoundsChangeListener(c cVar) {
        this.v = cVar;
    }

    public void setCropRect(RectF rectF) {
        this.f5562t = rectF.width() / rectF.height();
        this.r.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        r();
        z();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float fMax;
        float f3;
        if (!this.m || v()) {
            return;
        }
        float[] fArr = this.d;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.r.centerX() - f4;
        float fCenterY = this.r.centerY() - f5;
        this.s.reset();
        this.s.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.c;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.s.mapPoints(fArrCopyOf);
        boolean zW = w(fArrCopyOf);
        if (zW) {
            float[] fArrQ = q();
            float f6 = -(fArrQ[0] + fArrQ[2]);
            f3 = -(fArrQ[1] + fArrQ[3]);
            f = f6;
            fMax = 0.0f;
        } else {
            RectF rectF = new RectF(this.r);
            this.s.reset();
            this.s.setRotate(getCurrentAngle());
            this.s.mapRect(rectF);
            float[] fArrC = g.c(this.c);
            f = fCenterX;
            fMax = (Math.max(rectF.width() / fArrC[0], rectF.height() / fArrC[1]) * currentScale) - currentScale;
            f3 = fCenterY;
        }
        if (z) {
            RunnableC0316a runnableC0316a = new RunnableC0316a(this, this.C, f4, f5, f, f3, currentScale, fMax, zW);
            this.w = runnableC0316a;
            post(runnableC0316a);
        } else {
            m(f, f3);
            if (zW) {
                return;
            }
            D(currentScale + fMax, this.r.centerX(), this.r.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.C = j;
    }

    public void setMaxResultImageSizeX(int i) {
        this.A = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.B = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.f5563u = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f5562t = f;
            return;
        }
        if (f == 0.0f) {
            this.f5562t = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.f5562t = f;
        }
        c cVar = this.v;
        if (cVar != null) {
            cVar.a(this.f5562t);
        }
    }

    public void t() {
        removeCallbacks(this.w);
        removeCallbacks(this.x);
    }

    public void u(Bitmap.CompressFormat compressFormat, int i, com.yalantis.ucrop.b.a aVar) {
        t();
        setImageToWrapCropBounds(false);
        new BitmapCropTask(getViewBitmap(), new d(this.r, g.d(this.c), getCurrentScale(), getCurrentAngle()), new com.yalantis.ucrop.c.b(this.A, this.B, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    protected boolean v() {
        return w(this.c);
    }

    protected boolean w(float[] fArr) {
        this.s.reset();
        this.s.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.s.mapPoints(fArrCopyOf);
        float[] fArrB = g.b(this.r);
        this.s.mapPoints(fArrB);
        return g.d(fArrCopyOf).contains(g.d(fArrB));
    }

    public void x(float f) {
        k(f, this.r.centerX(), this.r.centerY());
    }

    protected void y(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.f5562t = 0.0f;
        } else {
            this.f5562t = fAbs / fAbs2;
        }
    }

    public void z() {
        setImageToWrapCropBounds(true);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = new RectF();
        this.s = new Matrix();
        this.f5563u = 10.0f;
        this.x = null;
        this.A = 0;
        this.B = 0;
        this.C = 500L;
    }
}
