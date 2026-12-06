package com.visa;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
class Trapezoid extends View {
    private double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5338b;

    public Trapezoid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private int a() {
        return (int) (((double) getHeight()) / Math.tan(Math.toRadians(this.a)));
    }

    void b(double d) {
        this.a = d;
    }

    void c(int i) {
        this.f5338b = i;
        invalidate();
        requestLayout();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int iA = a();
        Path path = new Path();
        path.moveTo(getWidth(), 0.0f);
        path.lineTo(iA, 0.0f);
        path.lineTo(0.0f, getHeight());
        path.lineTo(getWidth(), getHeight());
        path.lineTo(getWidth(), 0.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f5338b);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawPath(path, paint);
    }
}
