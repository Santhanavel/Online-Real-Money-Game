package com.dropShadow.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: compiled from: DropShadowLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends ReactViewGroup {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f2666b;
    float c;
    float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f2667e;
    float f;
    float g;
    Bitmap h;
    Bitmap i;
    final Paint j;
    final Paint k;
    final Canvas l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    boolean q;
    boolean r;
    boolean s;

    public a(Context context) {
        super(context);
        this.h = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        this.i = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        this.j = new Paint(1);
        this.k = new Paint(1);
        this.l = new Canvas(this.i);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.s) {
            if (this.m) {
                if (this.o) {
                    this.i.eraseColor(0);
                }
                super.dispatchDraw(this.l);
                this.m = false;
                this.o = true;
            }
            if (this.r && this.p) {
                if (this.n) {
                    this.h.recycle();
                    this.h = this.i.extractAlpha(this.k, null);
                    this.n = false;
                }
                this.f = this.d - ((this.h.getWidth() - this.i.getWidth()) / 2);
                float height = this.f2667e - ((this.h.getHeight() - this.i.getHeight()) / 2);
                this.g = height;
                canvas.drawBitmap(this.h, this.f, height, this.j);
            }
            canvas.drawBitmap(this.i, 0.0f, 0.0f, (Paint) null);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void invalidate() {
        this.m = true;
        this.n = true;
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        this.m = true;
        this.n = true;
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        this.m = true;
        this.n = true;
        super.onDescendantInvalidated(view, view2);
        super.invalidate();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size2, size);
        boolean z = size2 > 0 && size > 0;
        this.s = z;
        if (z) {
            if (this.i.getWidth() == size2 && this.i.getHeight() == size) {
                return;
            }
            this.i.recycle();
            this.o = false;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size2, size, Bitmap.Config.ARGB_8888);
            this.i = bitmapCreateBitmap;
            this.l.setBitmap(bitmapCreateBitmap);
        }
        invalidate();
    }

    public void setShadowColor(Integer num) {
        boolean z = num != null;
        this.r = z;
        if (z && this.a != num.intValue()) {
            this.j.setColor(num.intValue());
            this.j.setAlpha(Math.round(this.c * 255.0f));
            this.a = num.intValue();
        }
        super.invalidate();
    }

    public void setShadowOffset(ReadableMap readableMap) {
        boolean z = readableMap != null;
        if (z && readableMap.hasKey(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)) {
            this.d = (float) readableMap.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH);
        } else {
            this.d = 0.0f;
        }
        if (z && readableMap.hasKey(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)) {
            this.f2667e = (float) readableMap.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT);
        } else {
            this.f2667e = 0.0f;
        }
        this.d *= getContext().getResources().getDisplayMetrics().density;
        this.f2667e *= getContext().getResources().getDisplayMetrics().density;
        super.invalidate();
    }

    public void setShadowOpacity(Dynamic dynamic) {
        boolean z = (dynamic == null || dynamic.isNull()) ? false : true;
        this.p = z;
        float fAsDouble = z ? (float) dynamic.asDouble() : 0.0f;
        boolean z2 = (fAsDouble > 0.0f) & this.p;
        this.p = z2;
        if (z2 && this.c != fAsDouble) {
            this.j.setColor(this.a);
            this.j.setAlpha(Math.round(255.0f * fAsDouble));
            this.c = fAsDouble;
        }
        super.invalidate();
    }

    public void setShadowRadius(Dynamic dynamic) {
        boolean z = (dynamic == null || dynamic.isNull()) ? false : true;
        this.q = z;
        float fAsDouble = (z ? (float) dynamic.asDouble() : 0.0f) * 2.0f * getContext().getResources().getDisplayMetrics().density;
        boolean z2 = (fAsDouble > 0.0f) & this.q;
        this.q = z2;
        if (z2 && this.f2666b != fAsDouble) {
            this.k.setMaskFilter(new BlurMaskFilter(fAsDouble, BlurMaskFilter.Blur.NORMAL));
            this.f2666b = fAsDouble;
            this.n = true;
        }
        super.invalidate();
    }
}
