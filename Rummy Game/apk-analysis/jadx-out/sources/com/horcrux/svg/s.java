package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: PathView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class s extends RenderableView {
    private Path a;

    public s(ReactContext reactContext) {
        super(reactContext);
        q.a = this.mScale;
        this.a = new Path();
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        return this.a;
    }

    @com.facebook.react.uimanager.b1.a(name = "d")
    public void setD(String str) {
        this.a = q.o(str);
        this.elements = q.f;
        invalidate();
    }
}
