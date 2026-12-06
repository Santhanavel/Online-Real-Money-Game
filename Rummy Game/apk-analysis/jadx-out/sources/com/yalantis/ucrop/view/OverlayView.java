package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.b.d;
import com.yalantis.ucrop.d.g;

/* JADX INFO: loaded from: classes3.dex */
public class OverlayView extends View {
    private boolean A;
    private final RectF a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f5557b;
    protected int c;
    protected int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float[] f5558e;
    private int f;
    private int g;
    private float h;
    private float[] i;
    private boolean j;
    private boolean k;
    private boolean l;
    private int m;
    private Path n;
    private Paint o;
    private Paint p;
    private Paint q;
    private Paint r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5560u;
    private int v;
    private int w;
    private int x;
    private int y;
    private d z;

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int c(float f, float f3) {
        double d = this.w;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f - this.f5558e[i2], 2.0d) + Math.pow(f3 - this.f5558e[i2 + 1], 2.0d));
            if (dSqrt < d) {
                i = i2 / 2;
                d = dSqrt;
            }
        }
        if (this.s == 1 && i < 0 && this.a.contains(f, f3)) {
            return 4;
        }
        return i;
    }

    private void e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R$color.ucrop_color_default_crop_frame));
        this.q.setStrokeWidth(dimensionPixelSize);
        this.q.setColor(color);
        this.q.setStyle(Paint.Style.STROKE);
        this.r.setStrokeWidth(dimensionPixelSize * 3);
        this.r.setColor(color);
        this.r.setStyle(Paint.Style.STROKE);
    }

    private void f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R$color.ucrop_color_default_crop_grid));
        this.p.setStrokeWidth(dimensionPixelSize);
        this.p.setColor(color);
        this.f = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.g = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    private void i(float f, float f3) {
        this.f5557b.set(this.a);
        int i = this.v;
        if (i == 0) {
            RectF rectF = this.f5557b;
            RectF rectF2 = this.a;
            rectF.set(f, f3, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.f5557b;
            RectF rectF4 = this.a;
            rectF3.set(rectF4.left, f3, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.f5557b;
            RectF rectF6 = this.a;
            rectF5.set(rectF6.left, rectF6.top, f, f3);
        } else if (i == 3) {
            RectF rectF7 = this.f5557b;
            RectF rectF8 = this.a;
            rectF7.set(f, rectF8.top, rectF8.right, f3);
        } else if (i == 4) {
            this.f5557b.offset(f - this.f5559t, f3 - this.f5560u);
            if (this.f5557b.left <= getLeft() || this.f5557b.top <= getTop() || this.f5557b.right >= getRight() || this.f5557b.bottom >= getBottom()) {
                return;
            }
            this.a.set(this.f5557b);
            j();
            postInvalidate();
            return;
        }
        boolean z = this.f5557b.height() >= ((float) this.x);
        boolean z2 = this.f5557b.width() >= ((float) this.x);
        RectF rectF9 = this.a;
        rectF9.set(z2 ? this.f5557b.left : rectF9.left, (z ? this.f5557b : this.a).top, (z2 ? this.f5557b : this.a).right, (z ? this.f5557b : this.a).bottom);
        if (z || z2) {
            j();
            postInvalidate();
        }
    }

    private void j() {
        this.f5558e = g.b(this.a);
        g.a(this.a);
        this.i = null;
        this.n.reset();
        this.n.addCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, Path.Direction.CW);
    }

    protected void a(Canvas canvas) {
        if (this.k) {
            if (this.i == null && !this.a.isEmpty()) {
                this.i = new float[(this.f * 4) + (this.g * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f; i2++) {
                    float[] fArr = this.i;
                    int i3 = i + 1;
                    RectF rectF = this.a;
                    fArr[i] = rectF.left;
                    int i4 = i3 + 1;
                    float f = i2 + 1.0f;
                    float fHeight = rectF.height() * (f / (this.f + 1));
                    RectF rectF2 = this.a;
                    fArr[i3] = fHeight + rectF2.top;
                    float[] fArr2 = this.i;
                    int i5 = i4 + 1;
                    fArr2[i4] = rectF2.right;
                    i = i5 + 1;
                    fArr2[i5] = (rectF2.height() * (f / (this.f + 1))) + this.a.top;
                }
                for (int i6 = 0; i6 < this.g; i6++) {
                    float[] fArr3 = this.i;
                    int i7 = i + 1;
                    float f3 = i6 + 1.0f;
                    float fWidth = this.a.width() * (f3 / (this.g + 1));
                    RectF rectF3 = this.a;
                    fArr3[i] = fWidth + rectF3.left;
                    float[] fArr4 = this.i;
                    int i8 = i7 + 1;
                    fArr4[i7] = rectF3.top;
                    int i9 = i8 + 1;
                    float fWidth2 = rectF3.width() * (f3 / (this.g + 1));
                    RectF rectF4 = this.a;
                    fArr4[i8] = fWidth2 + rectF4.left;
                    i = i9 + 1;
                    this.i[i9] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.i;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.p);
            }
        }
        if (this.j) {
            canvas.drawRect(this.a, this.q);
        }
        if (this.s != 0) {
            canvas.save();
            this.f5557b.set(this.a);
            RectF rectF5 = this.f5557b;
            int i10 = this.y;
            rectF5.inset(i10, -i10);
            canvas.clipRect(this.f5557b, Region.Op.DIFFERENCE);
            this.f5557b.set(this.a);
            RectF rectF6 = this.f5557b;
            int i11 = this.y;
            rectF6.inset(-i11, i11);
            canvas.clipRect(this.f5557b, Region.Op.DIFFERENCE);
            canvas.drawRect(this.a, this.r);
            canvas.restore();
        }
    }

    protected void b(Canvas canvas) {
        canvas.save();
        if (this.l) {
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.m);
        canvas.restore();
        if (this.l) {
            canvas.drawCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, this.o);
        }
    }

    protected void d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    protected void g(TypedArray typedArray) {
        this.l = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R$color.ucrop_color_default_dimmed));
        this.m = color;
        this.o.setColor(color);
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeWidth(1.0f);
        e(typedArray);
        this.j = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_frame, true);
        f(typedArray);
        this.k = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public RectF getCropViewRect() {
        return this.a;
    }

    public int getFreestyleCropMode() {
        return this.s;
    }

    public d getOverlayViewChangeListener() {
        return this.z;
    }

    public void h() {
        int i = this.c;
        float f = this.h;
        int i2 = (int) (i / f);
        int i3 = this.d;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.a.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.d);
        } else {
            int i6 = (i3 - i2) / 2;
            this.a.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.c, getPaddingTop() + i2 + i6);
        }
        d dVar = this.z;
        if (dVar != null) {
            dVar.a(this.a);
        }
        j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.c = width - paddingLeft;
            this.d = height - paddingTop;
            if (this.A) {
                this.A = false;
                setTargetAspectRatio(this.h);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.isEmpty() && this.s != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int iC = c(x, y);
                this.v = iC;
                boolean z = iC != -1;
                if (!z) {
                    this.f5559t = -1.0f;
                    this.f5560u = -1.0f;
                } else if (this.f5559t < 0.0f) {
                    this.f5559t = x;
                    this.f5560u = y;
                }
                return z;
            }
            if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.v != -1) {
                float fMin = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                i(fMin, fMin2);
                this.f5559t = fMin;
                this.f5560u = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & 255) == 1) {
                this.f5559t = -1.0f;
                this.f5560u = -1.0f;
                this.v = -1;
                d dVar = this.z;
                if (dVar != null) {
                    dVar.a(this.a);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.l = z;
    }

    public void setCropFrameColor(int i) {
        this.q.setColor(i);
    }

    public void setCropFrameStrokeWidth(int i) {
        this.q.setStrokeWidth(i);
    }

    public void setCropGridColor(int i) {
        this.p.setColor(i);
    }

    public void setCropGridColumnCount(int i) {
        this.g = i;
        this.i = null;
    }

    public void setCropGridCornerColor(int i) {
        this.r.setColor(i);
    }

    public void setCropGridRowCount(int i) {
        this.f = i;
        this.i = null;
    }

    public void setCropGridStrokeWidth(int i) {
        this.p.setStrokeWidth(i);
    }

    public void setDimmedColor(int i) {
        this.m = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.s = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.s = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.z = dVar;
    }

    public void setShowCropFrame(boolean z) {
        this.j = z;
    }

    public void setShowCropGrid(boolean z) {
        this.k = z;
    }

    public void setTargetAspectRatio(float f) {
        this.h = f;
        if (this.c <= 0) {
            this.A = true;
        } else {
            h();
            postInvalidate();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.f5557b = new RectF();
        this.i = null;
        this.n = new Path();
        this.o = new Paint(1);
        this.p = new Paint(1);
        this.q = new Paint(1);
        this.r = new Paint(1);
        this.s = 0;
        this.f5559t = -1.0f;
        this.f5560u = -1.0f;
        this.v = -1;
        this.w = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.x = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.y = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        d();
    }
}
