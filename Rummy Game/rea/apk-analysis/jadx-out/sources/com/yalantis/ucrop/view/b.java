package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.yalantis.ucrop.c.c;
import com.yalantis.ucrop.d.d;
import com.yalantis.ucrop.d.g;

/* JADX INFO: compiled from: TransformImageView.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends AppCompatImageView {
    protected final float[] c;
    protected final float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f5568e;
    protected Matrix f;
    protected int g;
    protected int h;
    protected InterfaceC0317b i;
    private float[] j;
    private float[] k;
    protected boolean l;
    protected boolean m;
    private int n;
    private String o;
    private String p;
    private c q;

    /* JADX INFO: compiled from: TransformImageView.java */
    class a implements com.yalantis.ucrop.b.b {
        a() {
        }

        @Override // com.yalantis.ucrop.b.b
        public void a(Bitmap bitmap, c cVar, String str, String str2) {
            b.this.o = str;
            b.this.p = str2;
            b.this.q = cVar;
            b bVar = b.this;
            bVar.l = true;
            bVar.setImageBitmap(bitmap);
        }

        @Override // com.yalantis.ucrop.b.b
        public void onFailure(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            InterfaceC0317b interfaceC0317b = b.this.i;
            if (interfaceC0317b != null) {
                interfaceC0317b.c(exc);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TransformImageView.java */
    public interface InterfaceC0317b {
        void a(float f);

        void b();

        void c(Exception exc);

        void d(float f);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void o() {
        this.f.mapPoints(this.c, this.j);
        this.f.mapPoints(this.d, this.k);
    }

    public float f(Matrix matrix) {
        return (float) (-(Math.atan2(h(matrix, 1), h(matrix, 0)) * 57.29577951308232d));
    }

    public float g(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(h(matrix, 0), 2.0d) + Math.pow(h(matrix, 3), 2.0d));
    }

    public float getCurrentAngle() {
        return f(this.f);
    }

    public float getCurrentScale() {
        return g(this.f);
    }

    public c getExifInfo() {
        return this.q;
    }

    public String getImageInputPath() {
        return this.o;
    }

    public String getImageOutputPath() {
        return this.p;
    }

    public int getMaxBitmapSize() {
        if (this.n <= 0) {
            this.n = com.yalantis.ucrop.d.a.b(getContext());
        }
        return this.n;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof d)) {
            return null;
        }
        return ((d) getDrawable()).a();
    }

    protected float h(Matrix matrix, int i) {
        matrix.getValues(this.f5568e);
        return this.f5568e[i];
    }

    protected void i() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.j = g.b(rectF);
        this.k = g.a(rectF);
        this.m = true;
        InterfaceC0317b interfaceC0317b = this.i;
        if (interfaceC0317b != null) {
            interfaceC0317b.b();
        }
    }

    public void k(float f, float f3, float f4) {
        if (f != 0.0f) {
            this.f.postRotate(f, f3, f4);
            setImageMatrix(this.f);
            InterfaceC0317b interfaceC0317b = this.i;
            if (interfaceC0317b != null) {
                interfaceC0317b.a(f(this.f));
            }
        }
    }

    public void l(float f, float f3, float f4) {
        if (f != 0.0f) {
            this.f.postScale(f, f, f3, f4);
            setImageMatrix(this.f);
            InterfaceC0317b interfaceC0317b = this.i;
            if (interfaceC0317b != null) {
                interfaceC0317b.d(g(this.f));
            }
        }
    }

    public void m(float f, float f3) {
        if (f == 0.0f && f3 == 0.0f) {
            return;
        }
        this.f.postTranslate(f, f3);
        setImageMatrix(this.f);
    }

    public void n(Uri uri, Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        com.yalantis.ucrop.d.a.d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.l && !this.m)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.g = width - paddingLeft;
            this.h = height - paddingTop;
            j();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f.set(matrix);
        o();
    }

    public void setMaxBitmapSize(int i) {
        this.n = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(InterfaceC0317b interfaceC0317b) {
        this.i = interfaceC0317b;
    }

    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new float[8];
        this.d = new float[2];
        this.f5568e = new float[9];
        this.f = new Matrix();
        this.l = false;
        this.m = false;
        this.n = 0;
        i();
    }
}
