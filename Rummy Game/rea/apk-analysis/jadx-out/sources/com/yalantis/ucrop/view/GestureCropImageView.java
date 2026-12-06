package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.d.h;

/* JADX INFO: loaded from: classes3.dex */
public class GestureCropImageView extends com.yalantis.ucrop.view.a {
    private ScaleGestureDetector S;
    private h T;
    private GestureDetector U;
    private float V;
    private float W;
    private boolean a0;
    private boolean b0;
    private int c0;

    private class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.B(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f3) {
            GestureCropImageView.this.m(-f, -f3);
            return true;
        }
    }

    private class c extends h.b {
        private c() {
        }

        @Override // com.yalantis.ucrop.d.h.a
        public boolean a(h hVar) {
            GestureCropImageView.this.k(hVar.c(), GestureCropImageView.this.V, GestureCropImageView.this.W);
            return true;
        }
    }

    private class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.l(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.V, GestureCropImageView.this.W);
            return true;
        }
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void I() {
        this.U = new GestureDetector(getContext(), new b(), null, true);
        this.S = new ScaleGestureDetector(getContext(), new d());
        this.T = new h(new c());
    }

    public int getDoubleTapScaleSteps() {
        return this.c0;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.c0));
    }

    @Override // com.yalantis.ucrop.view.b
    protected void i() {
        super.i();
        I();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            t();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.V = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.W = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.U.onTouchEvent(motionEvent);
        if (this.b0) {
            this.S.onTouchEvent(motionEvent);
        }
        if (this.a0) {
            this.T.d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            z();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.c0 = i;
    }

    public void setRotateEnabled(boolean z) {
        this.a0 = z;
    }

    public void setScaleEnabled(boolean z) {
        this.b0 = z;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a0 = true;
        this.b0 = true;
        this.c0 = 5;
    }
}
