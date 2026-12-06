package com.swmansion.gesturehandler;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: ScaleGestureDetector.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5255b;
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5256e;
    private boolean f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private long l;
    private long m;
    private boolean n;
    private int o;
    private int p;
    private final Handler q;
    private float r;
    private float s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5257t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private GestureDetector f5258u;
    private boolean v;

    /* JADX INFO: compiled from: ScaleGestureDetector.java */
    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            w.this.r = motionEvent.getX();
            w.this.s = motionEvent.getY();
            w.this.f5257t = 1;
            return true;
        }
    }

    /* JADX INFO: compiled from: ScaleGestureDetector.java */
    public interface b {
        void a(w wVar);

        boolean b(w wVar);

        boolean c(w wVar);
    }

    public w(Context context, b bVar) {
        this(context, bVar, null);
    }

    private boolean i() {
        return this.f5257t != 0;
    }

    public float d() {
        return this.g;
    }

    public float e() {
        return this.c;
    }

    public float f() {
        return this.d;
    }

    public float g() {
        if (!i()) {
            float f = this.h;
            if (f > 0.0f) {
                return this.g / f;
            }
            return 1.0f;
        }
        boolean z = (this.v && this.g < this.h) || (!this.v && this.g > this.h);
        float fAbs = Math.abs(1.0f - (this.g / this.h)) * 0.5f;
        if (this.h <= this.o) {
            return 1.0f;
        }
        return z ? 1.0f + fAbs : 1.0f - fAbs;
    }

    public long h() {
        return this.l - this.m;
    }

    public boolean j(MotionEvent motionEvent) {
        float f;
        float f3;
        this.l = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5256e) {
            this.f5258u.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z = (motionEvent.getButtonState() & 32) != 0;
        boolean z2 = this.f5257t == 2 && !z;
        boolean z3 = actionMasked == 1 || actionMasked == 3 || z2;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z3) {
            if (this.n) {
                this.f5255b.a(this);
                this.n = false;
                this.i = 0.0f;
                this.f5257t = 0;
            } else if (i() && z3) {
                this.n = false;
                this.i = 0.0f;
                this.f5257t = 0;
            }
            if (z3) {
                return true;
            }
        }
        if (!this.n && this.f && !i() && !z3 && z) {
            this.r = motionEvent.getX();
            this.s = motionEvent.getY();
            this.f5257t = 2;
            this.i = 0.0f;
        }
        boolean z4 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z2;
        boolean z5 = actionMasked == 6;
        int actionIndex = z5 ? motionEvent.getActionIndex() : -1;
        int i = z5 ? pointerCount - 1 : pointerCount;
        if (i()) {
            f3 = this.r;
            f = this.s;
            if (motionEvent.getY() < f) {
                this.v = true;
            } else {
                this.v = false;
            }
        } else {
            float x = 0.0f;
            float y = 0.0f;
            for (int i2 = 0; i2 < pointerCount; i2++) {
                if (actionIndex != i2) {
                    x += motionEvent.getX(i2);
                    y += motionEvent.getY(i2);
                }
            }
            float f4 = i;
            float f5 = x / f4;
            f = y / f4;
            f3 = f5;
        }
        float fAbs2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                fAbs += Math.abs(motionEvent.getX(i3) - f3);
                fAbs2 += Math.abs(motionEvent.getY(i3) - f);
            }
        }
        float f6 = i;
        float f7 = (fAbs / f6) * 2.0f;
        float f8 = (fAbs2 / f6) * 2.0f;
        float fHypot = i() ? f8 : (float) Math.hypot(f7, f8);
        boolean z6 = this.n;
        this.c = f3;
        this.d = f;
        if (!i() && this.n && (fHypot < this.p || z4)) {
            this.f5255b.a(this);
            this.n = false;
            this.i = fHypot;
        }
        if (z4) {
            this.j = f7;
            this.k = f8;
            this.g = fHypot;
            this.h = fHypot;
            this.i = fHypot;
        }
        int i4 = i() ? this.o : this.p;
        if (!this.n && fHypot >= i4 && (z6 || Math.abs(fHypot - this.i) > this.o)) {
            this.j = f7;
            this.k = f8;
            this.g = fHypot;
            this.h = fHypot;
            this.m = this.l;
            this.n = this.f5255b.b(this);
        }
        if (actionMasked == 2) {
            this.j = f7;
            this.k = f8;
            this.g = fHypot;
            if (this.n ? this.f5255b.c(this) : true) {
                this.h = this.g;
                this.m = this.l;
            }
        }
        return true;
    }

    public void k(boolean z) {
        this.f5256e = z;
        if (z && this.f5258u == null) {
            this.f5258u = new GestureDetector(this.a, new a(), this.q);
        }
    }

    public void l(boolean z) {
        this.f = z;
    }

    public w(Context context, b bVar, Handler handler) {
        this.f5257t = 0;
        this.a = context;
        this.f5255b = bVar;
        this.o = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        this.p = 0;
        this.q = handler;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            k(true);
        }
        if (i > 22) {
            l(true);
        }
    }
}
