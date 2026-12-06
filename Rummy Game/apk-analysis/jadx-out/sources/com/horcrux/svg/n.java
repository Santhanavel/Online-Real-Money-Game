package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: MarkerView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class n extends j {
    private SVGLength c;
    private SVGLength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SVGLength f4999e;
    private SVGLength f;
    private String g;
    private String h;
    private float i;
    private float j;
    private float k;
    private float l;
    String m;
    int n;
    Matrix o;

    public n(ReactContext reactContext) {
        super(reactContext);
        this.o = new Matrix();
    }

    void j(Canvas canvas, Paint paint, float f, w wVar, float f3) {
        int iSaveAndSetupCanvas = saveAndSetupCanvas(canvas, this.mCTM);
        this.o.reset();
        u uVar = wVar.f5007b;
        Matrix matrix = this.o;
        float f4 = (float) uVar.a;
        float f5 = this.mScale;
        matrix.setTranslate(f4 * f5, ((float) uVar.f5005b) * f5);
        double d = ReactScrollViewHelper.AUTO.equals(this.h) ? -1.0d : Double.parseDouble(this.h);
        if (d == -1.0d) {
            d = wVar.c;
        }
        this.o.preRotate(((float) d) + 180.0f);
        if ("strokeWidth".equals(this.g)) {
            this.o.preScale(f3, f3);
        }
        RectF rectF = new RectF(0.0f, 0.0f, (float) (relativeOnWidth(this.f4999e) / ((double) this.mScale)), (float) (relativeOnHeight(this.f) / ((double) this.mScale)));
        if (this.m != null) {
            float f6 = this.i;
            float f7 = this.mScale;
            float f8 = this.j;
            Matrix matrixA = f0.a(new RectF(f6 * f7, f8 * f7, (f6 + this.k) * f7, (f8 + this.l) * f7), rectF, this.m, this.n);
            float[] fArr = new float[9];
            matrixA.getValues(fArr);
            this.o.preScale(fArr[0], fArr[4]);
        }
        this.o.preTranslate((float) (-relativeOnWidth(this.c)), (float) (-relativeOnHeight(this.d)));
        canvas.concat(this.o);
        a(canvas, paint, f);
        restoreCanvas(canvas, iSaveAndSetupCanvas);
    }

    @Override // com.horcrux.svg.j, com.horcrux.svg.VirtualView
    void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineMarker(this, this.mName);
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof VirtualView) {
                    ((VirtualView) childAt).saveDefinition();
                }
            }
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "align")
    public void setAlign(String str) {
        this.m = str;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "markerHeight")
    public void setMarkerHeight(Dynamic dynamic) {
        this.f = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "markerUnits")
    public void setMarkerUnits(String str) {
        this.g = str;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "markerWidth")
    public void setMarkerWidth(Dynamic dynamic) {
        this.f4999e = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
    public void setMeetOrSlice(int i) {
        this.n = i;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "minX")
    public void setMinX(float f) {
        this.i = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "minY")
    public void setMinY(float f) {
        this.j = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "orient")
    public void setOrient(String str) {
        this.h = str;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "refX")
    public void setRefX(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "refY")
    public void setRefY(Dynamic dynamic) {
        this.d = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "vbHeight")
    public void setVbHeight(float f) {
        this.l = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "vbWidth")
    public void setVbWidth(float f) {
        this.k = f;
        invalidate();
    }
}
