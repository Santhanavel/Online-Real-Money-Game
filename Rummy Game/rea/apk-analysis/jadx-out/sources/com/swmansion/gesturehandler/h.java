package com.swmansion.gesturehandler;

import android.os.Handler;
import android.view.MotionEvent;

/* JADX INFO: compiled from: FlingGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends GestureHandler<h> {
    private float P;
    private float Q;
    private Handler R;
    private int S;
    private int L = 1;
    private int M = 1;
    private final long N = 800;
    private final long O = 160;
    private final Runnable T = new Runnable() { // from class: com.swmansion.gesturehandler.a
        @Override // java.lang.Runnable
        public final void run() {
            h.K0(this.a);
        }
    };

    private final void J0(MotionEvent motionEvent) {
        if (P0(motionEvent)) {
            return;
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(h hVar) {
        kotlin.u.d.l.e(hVar, "this$0");
        hVar.B();
    }

    private final void O0(MotionEvent motionEvent) {
        this.P = motionEvent.getRawX();
        this.Q = motionEvent.getRawY();
        n();
        this.S = 1;
        Handler handler = this.R;
        if (handler == null) {
            this.R = new Handler();
        } else {
            kotlin.u.d.l.c(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.R;
        kotlin.u.d.l.c(handler2);
        handler2.postDelayed(this.T, this.N);
    }

    private final boolean P0(MotionEvent motionEvent) {
        if (this.S != this.L || (((this.M & 1) == 0 || motionEvent.getRawX() - this.P <= this.O) && (((this.M & 2) == 0 || this.P - motionEvent.getRawX() <= this.O) && (((this.M & 4) == 0 || this.Q - motionEvent.getRawY() <= this.O) && ((this.M & 8) == 0 || motionEvent.getRawY() - this.Q <= this.O))))) {
            return false;
        }
        Handler handler = this.R;
        kotlin.u.d.l.c(handler);
        handler.removeCallbacksAndMessages(null);
        i();
        return true;
    }

    public final void M0(int i) {
        this.M = i;
    }

    public final void N0(int i) {
        this.L = i;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void d0() {
        Handler handler = this.R;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        int iN = N();
        if (iN == 0) {
            O0(motionEvent);
        }
        if (iN == 2) {
            P0(motionEvent);
            if (motionEvent.getPointerCount() > this.S) {
                this.S = motionEvent.getPointerCount();
            }
            if (motionEvent.getActionMasked() == 1) {
                J0(motionEvent);
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        Handler handler = this.R;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void j(boolean z) {
        super.j(z);
        z();
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void k0() {
        super.k0();
        this.L = 1;
        this.M = 1;
    }
}
