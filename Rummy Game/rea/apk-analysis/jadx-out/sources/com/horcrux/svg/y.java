package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.text.ReactBaseTextShadowNode;

/* JADX INFO: compiled from: RectView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class y extends RenderableView {
    private SVGLength a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVGLength f5011b;
    private SVGLength c;
    private SVGLength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SVGLength f5012e;
    private SVGLength f;

    public y(ReactContext reactContext) {
        super(reactContext);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        double dRelativeOnWidth;
        double dRelativeOnHeight;
        double d;
        double d3;
        Path path = new Path();
        double dRelativeOnWidth2 = relativeOnWidth(this.a);
        double dRelativeOnHeight2 = relativeOnHeight(this.f5011b);
        double dRelativeOnWidth3 = relativeOnWidth(this.c);
        double dRelativeOnHeight3 = relativeOnHeight(this.d);
        if (this.f5012e == null && this.f == null) {
            path.addRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), Path.Direction.CW);
            path.close();
        } else {
            SVGLength sVGLength = this.f5012e;
            if (sVGLength == null) {
                dRelativeOnWidth = relativeOnHeight(this.f);
            } else {
                if (this.f == null) {
                    dRelativeOnWidth = relativeOnWidth(sVGLength);
                } else {
                    dRelativeOnWidth = relativeOnWidth(sVGLength);
                    dRelativeOnHeight = relativeOnHeight(this.f);
                }
                d = dRelativeOnWidth3 / 2.0d;
                if (dRelativeOnWidth > d) {
                    dRelativeOnWidth = d;
                }
                d3 = dRelativeOnHeight3 / 2.0d;
                if (dRelativeOnHeight > d3) {
                    dRelativeOnHeight = d3;
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
                } else {
                    path.addRoundRect(new RectF((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3)), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
                }
            }
            dRelativeOnHeight = dRelativeOnWidth;
            d = dRelativeOnWidth3 / 2.0d;
            if (dRelativeOnWidth > d) {
                dRelativeOnWidth = d;
            }
            d3 = dRelativeOnHeight3 / 2.0d;
            if (dRelativeOnHeight > d3) {
                dRelativeOnHeight = d3;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
            } else {
                path.addRoundRect(new RectF((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3)), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
            }
        }
        return path;
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
    public void setHeight(Dynamic dynamic) {
        this.d = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "rx")
    public void setRx(Dynamic dynamic) {
        this.f5012e = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "ry")
    public void setRy(Dynamic dynamic) {
        this.f = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
    public void setWidth(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "x")
    public void setX(Dynamic dynamic) {
        this.a = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "y")
    public void setY(Dynamic dynamic) {
        this.f5011b = SVGLength.b(dynamic);
        invalidate();
    }
}
