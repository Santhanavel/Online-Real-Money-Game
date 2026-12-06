package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: TextView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class d0 extends j {
    SVGLength c;
    SVGLength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4980e;
    TextProperties$TextLengthAdjust f;
    private TextProperties$AlignmentBaseline g;
    private ArrayList<SVGLength> h;
    private ArrayList<SVGLength> i;
    private ArrayList<SVGLength> j;
    private ArrayList<SVGLength> k;
    private ArrayList<SVGLength> l;
    double m;

    public d0(ReactContext reactContext) {
        super(reactContext);
        this.c = null;
        this.d = null;
        this.f4980e = null;
        this.f = TextProperties$TextLengthAdjust.spacing;
        this.m = Double.NaN;
    }

    @Override // com.horcrux.svg.VirtualView
    void clearCache() {
        this.m = Double.NaN;
        super.clearCache();
    }

    @Override // com.horcrux.svg.j
    Path d(Canvas canvas, Paint paint, Region.Op op) {
        return getPath(canvas, paint);
    }

    @Override // com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f) {
        i(canvas);
        clip(canvas, paint);
        l(canvas, paint);
        g();
        a(canvas, paint, f);
        f();
    }

    @Override // com.horcrux.svg.j
    void g() {
        e().p(((this instanceof c0) || (this instanceof b0)) ? false : true, this, this.a, this.h, this.i, this.k, this.l, this.j);
    }

    @Override // com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = ((VirtualView) this).mPath;
        if (path != null) {
            return path;
        }
        i(canvas);
        return l(canvas, paint);
    }

    @Override // com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        if (((VirtualView) this).mPath == null) {
            return;
        }
        super.invalidate();
        o().clearChildCache();
    }

    TextProperties$AlignmentBaseline j() {
        TextProperties$AlignmentBaseline textProperties$AlignmentBaseline;
        if (this.g == null) {
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if ((parent instanceof d0) && (textProperties$AlignmentBaseline = ((d0) parent).g) != null) {
                    this.g = textProperties$AlignmentBaseline;
                    return textProperties$AlignmentBaseline;
                }
            }
        }
        if (this.g == null) {
            this.g = TextProperties$AlignmentBaseline.baseline;
        }
        return this.g;
    }

    String k() {
        String str;
        if (this.f4980e == null) {
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if ((parent instanceof d0) && (str = ((d0) parent).f4980e) != null) {
                    this.f4980e = str;
                    return str;
                }
            }
        }
        return this.f4980e;
    }

    Path l(Canvas canvas, Paint paint) {
        Path path = ((VirtualView) this).mPath;
        if (path != null) {
            return path;
        }
        g();
        ((VirtualView) this).mPath = super.getPath(canvas, paint);
        f();
        return ((VirtualView) this).mPath;
    }

    double m(Paint paint) {
        if (!Double.isNaN(this.m)) {
            return this.m;
        }
        double dM = 0.0d;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof d0) {
                dM += ((d0) childAt).m(paint);
            }
        }
        this.m = dM;
        return dM;
    }

    d0 n() {
        ArrayList<f> arrayList = e().a;
        ViewParent parent = getParent();
        d0 d0Var = this;
        for (int size = arrayList.size() - 1; size >= 0 && (parent instanceof d0) && arrayList.get(size).j != TextProperties$TextAnchor.start && d0Var.h == null; size--) {
            d0Var = (d0) parent;
            parent = d0Var.getParent();
        }
        return d0Var;
    }

    d0 o() {
        ViewParent parent = getParent();
        d0 d0Var = this;
        while (parent instanceof d0) {
            d0Var = (d0) parent;
            parent = d0Var.getParent();
        }
        return d0Var;
    }

    @com.facebook.react.uimanager.b1.a(name = "baselineShift")
    public void setBaselineShift(Dynamic dynamic) {
        this.f4980e = SVGLength.c(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "dx")
    public void setDeltaX(Dynamic dynamic) {
        this.k = SVGLength.a(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "dy")
    public void setDeltaY(Dynamic dynamic) {
        this.l = SVGLength.a(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "inlineSize")
    public void setInlineSize(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "lengthAdjust")
    public void setLengthAdjust(String str) {
        this.f = TextProperties$TextLengthAdjust.valueOf(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "alignmentBaseline")
    public void setMethod(String str) {
        this.g = TextProperties$AlignmentBaseline.getEnum(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "x")
    public void setPositionX(Dynamic dynamic) {
        this.h = SVGLength.a(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "y")
    public void setPositionY(Dynamic dynamic) {
        this.i = SVGLength.a(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "rotate")
    public void setRotate(Dynamic dynamic) {
        this.j = SVGLength.a(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "textLength")
    public void setTextLength(Dynamic dynamic) {
        this.d = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "verticalAlign")
    public void setVerticalAlign(String str) {
        if (str != null) {
            String strTrim = str.trim();
            int iLastIndexOf = strTrim.lastIndexOf(32);
            try {
                this.g = TextProperties$AlignmentBaseline.getEnum(strTrim.substring(iLastIndexOf));
            } catch (IllegalArgumentException unused) {
                this.g = TextProperties$AlignmentBaseline.baseline;
            }
            try {
                this.f4980e = strTrim.substring(0, iLastIndexOf);
            } catch (IndexOutOfBoundsException unused2) {
                this.f4980e = null;
            }
        } else {
            this.g = TextProperties$AlignmentBaseline.baseline;
            this.f4980e = null;
        }
        invalidate();
    }
}
