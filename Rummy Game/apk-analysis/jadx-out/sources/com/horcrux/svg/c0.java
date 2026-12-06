package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: TextPathView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class c0 extends d0 {
    private String n;
    private TextProperties$TextPathSide o;
    private TextProperties$TextPathMidLine p;
    private SVGLength q;

    public c0(ReactContext reactContext) {
        super(reactContext);
        TextProperties$TextPathMethod textProperties$TextPathMethod = TextProperties$TextPathMethod.align;
        TextProperties$TextPathSpacing textProperties$TextPathSpacing = TextProperties$TextPathSpacing.exact;
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f) {
        a(canvas, paint, f);
    }

    @Override // com.horcrux.svg.j
    void f() {
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.j
    void g() {
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        return l(canvas, paint);
    }

    TextProperties$TextPathMidLine p() {
        return this.p;
    }

    TextProperties$TextPathSide q() {
        return this.o;
    }

    SVGLength r() {
        return this.q;
    }

    Path s(Canvas canvas, Paint paint) {
        VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.n);
        if (definedTemplate instanceof RenderableView) {
            return ((RenderableView) definedTemplate).getPath(canvas, paint);
        }
        return null;
    }

    @com.facebook.react.uimanager.b1.a(name = "href")
    public void setHref(String str) {
        this.n = str;
        invalidate();
    }

    @Override // com.horcrux.svg.d0
    @com.facebook.react.uimanager.b1.a(name = "method")
    public void setMethod(String str) {
        TextProperties$TextPathMethod.valueOf(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "midLine")
    public void setSharp(String str) {
        this.p = TextProperties$TextPathMidLine.valueOf(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "side")
    public void setSide(String str) {
        this.o = TextProperties$TextPathSide.valueOf(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "spacing")
    public void setSpacing(String str) {
        TextProperties$TextPathSpacing.valueOf(str);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "startOffset")
    public void setStartOffset(Dynamic dynamic) {
        this.q = SVGLength.b(dynamic);
        invalidate();
    }
}
