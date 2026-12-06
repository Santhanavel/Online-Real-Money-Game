package com.swmansion.gesturehandler;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.reactnativecommunity.webview.RNCWebViewManager;

/* JADX INFO: compiled from: PanGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends GestureHandler<q> {
    public static final a n0 = new a(null);
    private float L;
    private float M;
    private final float N;
    private float O;
    private float c0;
    private float d0;
    private float e0;
    private float f0;
    private float g0;
    private float h0;
    private VelocityTracker i0;
    private boolean j0;
    private long k0;
    private Handler m0;
    private float P = Float.MAX_VALUE;
    private float Q = Float.MIN_VALUE;
    private float R = Float.MIN_VALUE;
    private float S = Float.MAX_VALUE;
    private float T = Float.MAX_VALUE;
    private float U = Float.MIN_VALUE;
    private float V = Float.MIN_VALUE;
    private float W = Float.MAX_VALUE;
    private float X = Float.MAX_VALUE;
    private float Y = Float.MAX_VALUE;
    private float Z = Float.MAX_VALUE;
    private int a0 = 1;
    private int b0 = 10;
    private final Runnable l0 = new Runnable() { // from class: com.swmansion.gesturehandler.e
        @Override // java.lang.Runnable
        public final void run() {
            q.J0(this.a);
        }
    };

    /* JADX INFO: compiled from: PanGestureHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(VelocityTracker velocityTracker, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX() - motionEvent.getX();
            float rawY = motionEvent.getRawY() - motionEvent.getY();
            motionEvent.offsetLocation(rawX, rawY);
            kotlin.u.d.l.c(velocityTracker);
            velocityTracker.addMovement(motionEvent);
            motionEvent.offsetLocation(-rawX, -rawY);
        }
    }

    public q(Context context) {
        this.O = Float.MIN_VALUE;
        kotlin.u.d.l.c(context);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        float f = scaledTouchSlop * scaledTouchSlop;
        this.N = f;
        this.O = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(q qVar) {
        kotlin.u.d.l.e(qVar, "this$0");
        qVar.i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x009a, code lost:
    
        if ((0.0f <= r1 && r1 <= r0) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c1, code lost:
    
        if ((0.0f <= r6 && r6 <= r0) != false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean f1() {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.gesturehandler.q.f1():boolean");
    }

    private final boolean g1() {
        float f = (this.g0 - this.c0) + this.e0;
        float f3 = (this.h0 - this.d0) + this.f0;
        if (this.k0 > 0 && (f * f) + (f3 * f3) > this.N) {
            Handler handler = this.m0;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            return true;
        }
        if (!(this.R == Float.MIN_VALUE) && f < this.R) {
            return true;
        }
        if (!(this.S == Float.MAX_VALUE) && f > this.S) {
            return true;
        }
        if ((this.V == Float.MIN_VALUE) || f3 >= this.V) {
            return !((this.W > Float.MAX_VALUE ? 1 : (this.W == Float.MAX_VALUE ? 0 : -1)) == 0) && f3 > this.W;
        }
        return true;
    }

    public final float K0() {
        return (this.g0 - this.c0) + this.e0;
    }

    public final float L0() {
        return (this.h0 - this.d0) + this.f0;
    }

    public final float M0() {
        return this.L;
    }

    public final float N0() {
        return this.M;
    }

    public final q P0(long j) {
        this.k0 = j;
        return this;
    }

    public final q Q0(float f) {
        this.Q = f;
        return this;
    }

    public final q R0(float f) {
        this.P = f;
        return this;
    }

    public final q S0(float f) {
        this.U = f;
        return this;
    }

    public final q T0(float f) {
        this.T = f;
        return this;
    }

    public final q U0(boolean z) {
        this.j0 = z;
        return this;
    }

    public final q V0(float f) {
        this.S = f;
        return this;
    }

    public final q W0(float f) {
        this.R = f;
        return this;
    }

    public final q X0(float f) {
        this.W = f;
        return this;
    }

    public final q Y0(float f) {
        this.V = f;
        return this;
    }

    public final q Z0(int i) {
        this.b0 = i;
        return this;
    }

    public final q a1(float f) {
        this.O = f * f;
        return this;
    }

    public final q b1(int i) {
        this.a0 = i;
        return this;
    }

    public final q c1(float f) {
        this.Z = f * f;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void d0() {
        Handler handler = this.m0;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    public final q d1(float f) {
        this.X = f;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        int iN = N();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 5 || actionMasked == 6) {
            this.e0 += this.g0 - this.c0;
            this.f0 += this.h0 - this.d0;
            this.g0 = l.a.a(motionEvent, this.j0);
            float fB = l.a.b(motionEvent, this.j0);
            this.h0 = fB;
            this.c0 = this.g0;
            this.d0 = fB;
        } else {
            this.g0 = l.a.a(motionEvent, this.j0);
            this.h0 = l.a.b(motionEvent, this.j0);
        }
        if (iN != 0 || motionEvent.getPointerCount() < this.a0) {
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                n0.b(velocityTracker, motionEvent);
                VelocityTracker velocityTracker2 = this.i0;
                kotlin.u.d.l.c(velocityTracker2);
                velocityTracker2.computeCurrentVelocity(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                VelocityTracker velocityTracker3 = this.i0;
                kotlin.u.d.l.c(velocityTracker3);
                this.L = velocityTracker3.getXVelocity();
                VelocityTracker velocityTracker4 = this.i0;
                kotlin.u.d.l.c(velocityTracker4);
                this.M = velocityTracker4.getYVelocity();
            }
        } else {
            l0();
            this.e0 = 0.0f;
            this.f0 = 0.0f;
            this.L = 0.0f;
            this.M = 0.0f;
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.i0 = velocityTrackerObtain;
            n0.b(velocityTrackerObtain, motionEvent);
            n();
            if (this.k0 > 0) {
                if (this.m0 == null) {
                    this.m0 = new Handler();
                }
                Handler handler = this.m0;
                kotlin.u.d.l.c(handler);
                handler.postDelayed(this.l0, this.k0);
            }
        }
        if (actionMasked == 1) {
            if (iN == 4) {
                z();
                return;
            } else {
                B();
                return;
            }
        }
        if (actionMasked == 5 && motionEvent.getPointerCount() > this.b0) {
            if (iN == 4) {
                o();
                return;
            } else {
                B();
                return;
            }
        }
        if (actionMasked == 6 && iN == 4 && motionEvent.getPointerCount() < this.a0) {
            B();
            return;
        }
        if (iN == 2) {
            if (g1()) {
                B();
            } else if (f1()) {
                i();
            }
        }
    }

    public final q e1(float f) {
        this.Y = f;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        Handler handler = this.m0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.i0;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.recycle();
        this.i0 = null;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void j(boolean z) {
        if (N() != 4) {
            l0();
        }
        super.j(z);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void k0() {
        super.k0();
        this.P = Float.MAX_VALUE;
        this.Q = Float.MIN_VALUE;
        this.R = Float.MIN_VALUE;
        this.S = Float.MAX_VALUE;
        this.T = Float.MAX_VALUE;
        this.U = Float.MIN_VALUE;
        this.V = Float.MIN_VALUE;
        this.W = Float.MAX_VALUE;
        this.X = Float.MAX_VALUE;
        this.Y = Float.MAX_VALUE;
        this.Z = Float.MAX_VALUE;
        this.O = this.N;
        this.a0 = 1;
        this.b0 = 10;
        this.k0 = 0L;
        this.j0 = false;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void l0() {
        this.c0 = this.g0;
        this.d0 = this.h0;
    }
}
