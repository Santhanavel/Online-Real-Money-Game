package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.uimanager.events.TouchEventType;

/* JADX INFO: compiled from: JSTouchDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f3142e;
    private int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f3141b = new float[2];
    private boolean c = false;
    private long d = Long.MIN_VALUE;
    private final com.facebook.react.uimanager.events.j f = new com.facebook.react.uimanager.events.j();

    public h(ViewGroup viewGroup) {
        this.f3142e = viewGroup;
    }

    private void a(MotionEvent motionEvent, com.facebook.react.uimanager.events.d dVar) {
        if (this.a == -1) {
            p1.b.d.d.a.F("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        com.facebook.infer.annotation.a.b(!this.c, "Expected to not have already sent a cancel for this gesture");
        com.facebook.infer.annotation.a.c(dVar);
        int iC = c();
        int i = this.a;
        TouchEventType touchEventType = TouchEventType.CANCEL;
        long j = this.d;
        float[] fArr = this.f3141b;
        dVar.c(com.facebook.react.uimanager.events.i.e(iC, i, touchEventType, motionEvent, j, fArr[0], fArr[1], this.f));
    }

    private int b(MotionEvent motionEvent) {
        return h0.b(motionEvent.getX(), motionEvent.getY(), this.f3142e, this.f3141b, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int c() {
        ViewGroup viewGroup = this.f3142e;
        if (viewGroup instanceof u) {
            return ((u) viewGroup).getRootViewTag();
        }
        if (viewGroup == 0 || !(viewGroup.getContext() instanceof g0)) {
            return -1;
        }
        return ((g0) this.f3142e.getContext()).c();
    }

    public void d(MotionEvent motionEvent, com.facebook.react.uimanager.events.d dVar) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.a != -1) {
                p1.b.d.d.a.i("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.c = false;
            this.d = motionEvent.getEventTime();
            this.a = b(motionEvent);
            int iC = c();
            int i = this.a;
            TouchEventType touchEventType = TouchEventType.START;
            long j = this.d;
            float[] fArr = this.f3141b;
            dVar.c(com.facebook.react.uimanager.events.i.e(iC, i, touchEventType, motionEvent, j, fArr[0], fArr[1], this.f));
            return;
        }
        if (this.c) {
            return;
        }
        if (this.a == -1) {
            p1.b.d.d.a.i("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            b(motionEvent);
            int iC2 = c();
            int i2 = this.a;
            TouchEventType touchEventType2 = TouchEventType.END;
            long j2 = this.d;
            float[] fArr2 = this.f3141b;
            dVar.c(com.facebook.react.uimanager.events.i.e(iC2, i2, touchEventType2, motionEvent, j2, fArr2[0], fArr2[1], this.f));
            this.a = -1;
            this.d = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            b(motionEvent);
            int iC3 = c();
            int i3 = this.a;
            TouchEventType touchEventType3 = TouchEventType.MOVE;
            long j3 = this.d;
            float[] fArr3 = this.f3141b;
            dVar.c(com.facebook.react.uimanager.events.i.e(iC3, i3, touchEventType3, motionEvent, j3, fArr3[0], fArr3[1], this.f));
            return;
        }
        if (action == 5) {
            int iC4 = c();
            int i4 = this.a;
            TouchEventType touchEventType4 = TouchEventType.START;
            long j4 = this.d;
            float[] fArr4 = this.f3141b;
            dVar.c(com.facebook.react.uimanager.events.i.e(iC4, i4, touchEventType4, motionEvent, j4, fArr4[0], fArr4[1], this.f));
            return;
        }
        if (action == 6) {
            int iC5 = c();
            int i5 = this.a;
            TouchEventType touchEventType5 = TouchEventType.END;
            long j5 = this.d;
            float[] fArr5 = this.f3141b;
            dVar.c(com.facebook.react.uimanager.events.i.e(iC5, i5, touchEventType5, motionEvent, j5, fArr5[0], fArr5[1], this.f));
            return;
        }
        if (action == 3) {
            if (this.f.c(motionEvent.getDownTime())) {
                a(motionEvent, dVar);
            } else {
                p1.b.d.d.a.i("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            }
            this.a = -1;
            this.d = Long.MIN_VALUE;
            return;
        }
        p1.b.d.d.a.F("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + this.a);
    }

    public void e(MotionEvent motionEvent, com.facebook.react.uimanager.events.d dVar) {
        if (this.c) {
            return;
        }
        a(motionEvent, dVar);
        this.c = true;
        this.a = -1;
    }
}
