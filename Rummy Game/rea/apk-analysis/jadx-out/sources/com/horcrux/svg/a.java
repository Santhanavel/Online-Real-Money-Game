package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: CircleView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class a extends RenderableView {
    private SVGLength a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVGLength f4977b;
    private SVGLength c;

    public a(ReactContext reactContext) {
        super(reactContext);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        path.addCircle((float) relativeOnWidth(this.a), (float) relativeOnHeight(this.f4977b), (float) relativeOnOther(this.c), Path.Direction.CW);
        return path;
    }

    @com.facebook.react.uimanager.b1.a(name = "cx")
    public void setCx(Dynamic dynamic) {
        this.a = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "cy")
    public void setCy(Dynamic dynamic) {
        this.f4977b = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "r")
    public void setR(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }
}
