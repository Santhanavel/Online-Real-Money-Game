package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.SoftAssertions;

/* JADX INFO: compiled from: TouchEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends c<i> {
    private static final androidx.core.util.f<i> f = new androidx.core.util.f<>(3);
    private MotionEvent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TouchEventType f3137b;
    private short c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3138e;

    /* JADX INFO: compiled from: TouchEvent.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TouchEventType.values().length];
            a = iArr;
            try {
                iArr[TouchEventType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TouchEventType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TouchEventType.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TouchEventType.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private i() {
    }

    private void d(int i, int i2, TouchEventType touchEventType, MotionEvent motionEvent, long j, float f3, float f4, j jVar) {
        super.init(i, i2);
        short sB = 0;
        SoftAssertions.assertCondition(j != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            jVar.a(j);
        } else if (action == 1) {
            jVar.e(j);
        } else if (action == 2) {
            sB = jVar.b(j);
        } else if (action == 3) {
            jVar.e(j);
        } else {
            if (action != 5 && action != 6) {
                throw new RuntimeException("Unhandled MotionEvent action: " + action);
            }
            jVar.d(j);
        }
        this.f3137b = touchEventType;
        this.a = MotionEvent.obtain(motionEvent);
        this.c = sB;
        this.d = f3;
        this.f3138e = f4;
    }

    public static i e(int i, int i2, TouchEventType touchEventType, MotionEvent motionEvent, long j, float f3, float f4, j jVar) {
        i iVarB = f.b();
        if (iVarB == null) {
            iVarB = new i();
        }
        iVarB.d(i, i2, touchEventType, motionEvent, j, f3, f4, jVar);
        return iVarB;
    }

    public MotionEvent a() {
        com.facebook.infer.annotation.a.c(this.a);
        return this.a;
    }

    public float b() {
        return this.d;
    }

    public float c() {
        return this.f3138e;
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        int[] iArr = a.a;
        TouchEventType touchEventType = this.f3137b;
        com.facebook.infer.annotation.a.c(touchEventType);
        int i = iArr[touchEventType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.f3137b);
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        TouchEventType touchEventType = this.f3137b;
        com.facebook.infer.annotation.a.c(touchEventType);
        k.b(rCTEventEmitter, touchEventType, getSurfaceId(), getViewTag(), this);
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        dispatch(rCTModernEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return this.c;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        TouchEventType touchEventType = this.f3137b;
        com.facebook.infer.annotation.a.c(touchEventType);
        return TouchEventType.getJSEventName(touchEventType);
    }

    @Override // com.facebook.react.uimanager.events.c
    public void onDispose() {
        MotionEvent motionEvent = this.a;
        com.facebook.infer.annotation.a.c(motionEvent);
        motionEvent.recycle();
        this.a = null;
        f.a(this);
    }
}
