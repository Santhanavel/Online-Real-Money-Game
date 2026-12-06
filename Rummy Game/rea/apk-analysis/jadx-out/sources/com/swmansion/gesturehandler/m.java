package com.swmansion.gesturehandler;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: LongPressGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends GestureHandler<m> {
    private long L;
    private final float M;
    private float N;
    private float O;
    private float P;
    private long Q;
    private long R;
    private Handler S;

    public m(Context context) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.L = 500L;
        y0(true);
        float f = context.getResources().getDisplayMetrics().density * 10.0f;
        this.M = f;
        this.N = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(m mVar) {
        kotlin.u.d.l.e(mVar, "this$0");
        mVar.i();
    }

    public final int J0() {
        return (int) (this.R - this.Q);
    }

    public final m M0(float f) {
        this.N = f * f;
        return this;
    }

    public final void N0(long j) {
        this.L = j;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        if (N() == 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.R = jUptimeMillis;
            this.Q = jUptimeMillis;
            n();
            this.O = motionEvent.getRawX();
            this.P = motionEvent.getRawY();
            Handler handler = new Handler();
            this.S = handler;
            long j = this.L;
            if (j > 0) {
                kotlin.u.d.l.c(handler);
                handler.postDelayed(new Runnable() { // from class: com.swmansion.gesturehandler.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.L0(this.a);
                    }
                }, this.L);
            } else if (j == 0) {
                i();
            }
        }
        if (motionEvent.getActionMasked() == 1) {
            Handler handler2 = this.S;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                this.S = null;
            }
            if (N() == 4) {
                z();
                return;
            } else {
                B();
                return;
            }
        }
        float rawX = motionEvent.getRawX() - this.O;
        float rawY = motionEvent.getRawY() - this.P;
        if ((rawX * rawX) + (rawY * rawY) > this.N) {
            if (N() == 4) {
                o();
            } else {
                B();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void h0(int i, int i2) {
        Handler handler = this.S;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        this.S = null;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void k0() {
        super.k0();
        this.L = 500L;
        this.N = this.M;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void t(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        this.R = SystemClock.uptimeMillis();
        super.t(motionEvent);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void u(int i, int i2) {
        this.R = SystemClock.uptimeMillis();
        super.u(i, i2);
    }
}
