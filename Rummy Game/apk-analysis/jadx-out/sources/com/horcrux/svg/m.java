package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: LinearGradientView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class m extends c {
    private static final float[] h = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    private SVGLength a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVGLength f4997b;
    private SVGLength c;
    private SVGLength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ReadableArray f4998e;
    private Brush.BrushUnits f;
    private Matrix g;

    public m(ReactContext reactContext) {
        super(reactContext);
        this.g = null;
    }

    @Override // com.horcrux.svg.VirtualView
    void saveDefinition() {
        if (this.mName != null) {
            Brush brush = new Brush(Brush.BrushType.LINEAR_GRADIENT, new SVGLength[]{this.a, this.f4997b, this.c, this.d}, this.f);
            brush.e(this.f4998e);
            Matrix matrix = this.g;
            if (matrix != null) {
                brush.f(matrix);
            }
            SvgView svgView = getSvgView();
            if (this.f == Brush.BrushUnits.USER_SPACE_ON_USE) {
                brush.h(svgView.getCanvasBounds());
            }
            svgView.defineBrush(brush, this.mName);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "gradient")
    public void setGradient(ReadableArray readableArray) {
        this.f4998e = readableArray;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "gradientTransform")
    public void setGradientTransform(ReadableArray readableArray) {
        if (readableArray != null) {
            int iC = v.c(readableArray, h, this.mScale);
            if (iC == 6) {
                if (this.g == null) {
                    this.g = new Matrix();
                }
                this.g.setValues(h);
            } else if (iC != -1) {
                p1.b.d.d.a.F("ReactNative", "RNSVG: Transform matrices must be of size 6");
            }
        } else {
            this.g = null;
        }
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "gradientUnits")
    public void setGradientUnits(int i) {
        if (i == 0) {
            this.f = Brush.BrushUnits.OBJECT_BOUNDING_BOX;
        } else if (i == 1) {
            this.f = Brush.BrushUnits.USER_SPACE_ON_USE;
        }
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "x1")
    public void setX1(Dynamic dynamic) {
        this.a = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "x2")
    public void setX2(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "y1")
    public void setY1(Dynamic dynamic) {
        this.f4997b = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "y2")
    public void setY2(Dynamic dynamic) {
        this.d = SVGLength.b(dynamic);
        invalidate();
    }
}
