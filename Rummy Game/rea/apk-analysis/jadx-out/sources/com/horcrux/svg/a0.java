package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: SymbolView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class a0 extends j {
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4978e;
    private float f;
    private String g;
    private int h;

    public a0(ReactContext reactContext) {
        super(reactContext);
    }

    @Override // com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f) {
        saveDefinition();
    }

    void j(Canvas canvas, Paint paint, float f, float f3, float f4) {
        if (this.g != null) {
            float f5 = this.c;
            float f6 = this.mScale;
            float f7 = this.d;
            canvas.concat(f0.a(new RectF(f5 * f6, f7 * f6, (f5 + this.f4978e) * f6, (f7 + this.f) * f6), new RectF(0.0f, 0.0f, f3, f4), this.g, this.h));
            super.draw(canvas, paint, f);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "align")
    public void setAlign(String str) {
        this.g = str;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
    public void setMeetOrSlice(int i) {
        this.h = i;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "minX")
    public void setMinX(float f) {
        this.c = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "minY")
    public void setMinY(float f) {
        this.d = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "vbHeight")
    public void setVbHeight(float f) {
        this.f = f;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "vbWidth")
    public void setVbWidth(float f) {
        this.f4978e = f;
        invalidate();
    }
}
