package com.swmansion.gesturehandler;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.gesturehandler.GestureHandler;
import java.util.Arrays;

/* JADX INFO: compiled from: GestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public class GestureHandler<ConcreteGestureHandlerT extends GestureHandler<ConcreteGestureHandlerT>> {
    public static final a H = new a(null);
    private static MotionEvent.PointerProperties[] I;
    private static MotionEvent.PointerCoords[] J;
    private static short K;
    private j A;
    private p B;
    private i C;
    private int D;
    private boolean E;
    private boolean F;
    private boolean G;
    private final int[] a = new int[12];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5224b;
    private final int[] c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f5225e;
    private int f;
    private float g;
    private float h;
    private boolean i;
    private boolean j;
    private int k;
    private WritableArray l;
    private WritableArray m;
    private int n;
    private int o;
    private final b[] p;
    private boolean q;
    private float[] r;
    private short s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5226t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5227u;
    private boolean v;
    private float w;
    private float x;
    private boolean y;
    private int z;

    /* JADX INFO: compiled from: GestureHandler.kt */
    public static final class AdaptEventException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdaptEventException(GestureHandler<?> gestureHandler, MotionEvent motionEvent, IllegalArgumentException illegalArgumentException) {
            super(kotlin.text.i.f("\n    handler: " + ((Object) kotlin.u.d.y.b(gestureHandler.getClass()).a()) + "\n    state: " + gestureHandler.N() + "\n    view: " + gestureHandler.R() + "\n    orchestrator: " + ((GestureHandler) gestureHandler).A + "\n    isEnabled: " + gestureHandler.X() + "\n    isActive: " + gestureHandler.V() + "\n    isAwaiting: " + gestureHandler.W() + "\n    trackedPointersCount: " + ((GestureHandler) gestureHandler).f5224b + "\n    trackedPointers: " + kotlin.collections.j.A(((GestureHandler) gestureHandler).a, ", ", null, null, 0, null, null, 62, null) + "\n    while handling event: " + motionEvent + "\n  "), illegalArgumentException);
            kotlin.u.d.l.e(gestureHandler, "handler");
            kotlin.u.d.l.e(motionEvent, "event");
            kotlin.u.d.l.e(illegalArgumentException, "e");
        }
    }

    /* JADX INFO: compiled from: GestureHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(float f) {
            return !Float.isNaN(f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i) {
            if (GestureHandler.I == null) {
                GestureHandler.I = new MotionEvent.PointerProperties[12];
                GestureHandler.J = new MotionEvent.PointerCoords[12];
            }
            while (i > 0) {
                MotionEvent.PointerProperties[] pointerPropertiesArr = GestureHandler.I;
                if (pointerPropertiesArr == null) {
                    kotlin.u.d.l.q("pointerProps");
                    throw null;
                }
                int i2 = i - 1;
                if (pointerPropertiesArr[i2] != null) {
                    return;
                }
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = GestureHandler.I;
                if (pointerPropertiesArr2 == null) {
                    kotlin.u.d.l.q("pointerProps");
                    throw null;
                }
                pointerPropertiesArr2[i2] = new MotionEvent.PointerProperties();
                MotionEvent.PointerCoords[] pointerCoordsArr = GestureHandler.J;
                if (pointerCoordsArr == null) {
                    kotlin.u.d.l.q("pointerCoords");
                    throw null;
                }
                pointerCoordsArr[i2] = new MotionEvent.PointerCoords();
                i--;
            }
        }
    }

    /* JADX INFO: compiled from: GestureHandler.kt */
    private static final class b {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f5228b;
        private float c;
        private float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5229e;

        public b(int i, float f, float f3, float f4, float f5) {
            this.a = i;
            this.f5228b = f;
            this.c = f3;
            this.d = f4;
            this.f5229e = f5;
        }

        public final float a() {
            return this.d;
        }

        public final float b() {
            return this.f5229e;
        }

        public final int c() {
            return this.a;
        }

        public final float d() {
            return this.f5228b;
        }

        public final float e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && kotlin.u.d.l.a(Float.valueOf(this.f5228b), Float.valueOf(bVar.f5228b)) && kotlin.u.d.l.a(Float.valueOf(this.c), Float.valueOf(bVar.c)) && kotlin.u.d.l.a(Float.valueOf(this.d), Float.valueOf(bVar.d)) && kotlin.u.d.l.a(Float.valueOf(this.f5229e), Float.valueOf(bVar.f5229e));
        }

        public final void f(float f) {
            this.d = f;
        }

        public final void g(float f) {
            this.f5229e = f;
        }

        public final void h(float f) {
            this.f5228b = f;
        }

        public int hashCode() {
            return (((((((this.a * 31) + Float.floatToIntBits(this.f5228b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.f5229e);
        }

        public final void i(float f) {
            this.c = f;
        }

        public String toString() {
            return "PointerData(pointerId=" + this.a + ", x=" + this.f5228b + ", y=" + this.c + ", absoluteX=" + this.d + ", absoluteY=" + this.f5229e + ')';
        }
    }

    public GestureHandler() {
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = 0;
        }
        this.c = iArr;
        this.j = true;
        b[] bVarArr = new b[12];
        for (int i2 = 0; i2 < 12; i2++) {
            bVarArr[i2] = null;
        }
        this.p = bVarArr;
    }

    private final void A() {
        this.m = null;
        b[] bVarArr = this.p;
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            b bVar = bVarArr[i];
            i++;
            if (bVar != null) {
                m(bVar);
            }
        }
    }

    private final int C() {
        int i = 0;
        while (i < this.f5224b) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.a;
                if (i2 >= iArr.length || iArr[i2] == i) {
                    break;
                }
                i2++;
            }
            if (i2 == this.a.length) {
                return i;
            }
            i++;
        }
        return i;
    }

    private final Window S(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow();
        }
        if (context instanceof ContextWrapper) {
            return S(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private final void b0(int i) {
        UiThreadUtil.assertOnUiThread();
        if (this.f == i) {
            return;
        }
        if (this.o > 0 && (i == 5 || i == 3 || i == 1)) {
            p();
        }
        int i2 = this.f;
        this.f = i;
        if (i == 4) {
            short s = K;
            K = (short) (s + 1);
            this.s = s;
        }
        j jVar = this.A;
        kotlin.u.d.l.c(jVar);
        jVar.u(this, i, i2);
        h0(i, i2);
    }

    private final boolean c0(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != this.f5224b) {
            return true;
        }
        int length = this.a.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                int i3 = this.a[i];
                if (i3 != -1 && i3 != i) {
                    return true;
                }
                if (i2 <= length) {
                    i = i2;
                }
            }
        }
        return false;
    }

    public static final /* synthetic */ GestureHandler f(GestureHandler gestureHandler) {
        gestureHandler.m0();
        return gestureHandler;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    private final MotionEvent k(MotionEvent motionEvent) throws AdaptEventException {
        int actionIndex;
        if (!c0(motionEvent)) {
            return motionEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = 2;
        if (actionMasked == 0) {
            actionIndex = motionEvent.getActionIndex();
            if (this.a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f5224b == 1) {
                    i = 0;
                } else {
                    i = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = motionEvent.getActionIndex();
            if (this.a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f5224b == 1) {
                    i = 1;
                } else {
                    i = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = motionEvent.getActionIndex();
            if (this.a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f5224b == 1) {
                    i = 0;
                } else {
                    i = 5;
                }
            }
        } else if (actionMasked != 6) {
            i = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = motionEvent.getActionIndex();
            if (this.a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f5224b == 1) {
                    i = 1;
                } else {
                    i = 6;
                }
            }
        }
        H.d(this.f5224b);
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        int pointerCount = motionEvent.getPointerCount();
        int i2 = i;
        int i3 = 0;
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = motionEvent.getPointerId(i4);
            if (this.a[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr = I;
                if (pointerPropertiesArr == null) {
                    kotlin.u.d.l.q("pointerProps");
                    throw null;
                }
                motionEvent.getPointerProperties(i4, pointerPropertiesArr[i3]);
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = I;
                if (pointerPropertiesArr2 == null) {
                    kotlin.u.d.l.q("pointerProps");
                    throw null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr2[i3];
                kotlin.u.d.l.c(pointerProperties);
                pointerProperties.id = this.a[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr = J;
                if (pointerCoordsArr == null) {
                    kotlin.u.d.l.q("pointerCoords");
                    throw null;
                }
                motionEvent.getPointerCoords(i4, pointerCoordsArr[i3]);
                if (i4 == actionIndex) {
                    i2 |= i3 << 8;
                }
                i3++;
            }
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr3 = I;
        if (pointerPropertiesArr3 == null) {
            kotlin.u.d.l.q("pointerProps");
            throw null;
        }
        if (!(pointerPropertiesArr3.length == 0)) {
            MotionEvent.PointerCoords[] pointerCoordsArr2 = J;
            if (pointerCoordsArr2 == null) {
                kotlin.u.d.l.q("pointerCoords");
                throw null;
            }
            if (!(pointerCoordsArr2.length == 0)) {
                try {
                    long downTime = motionEvent.getDownTime();
                    long eventTime = motionEvent.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr4 = I;
                    if (pointerPropertiesArr4 == null) {
                        kotlin.u.d.l.q("pointerProps");
                        throw null;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr3 = J;
                    if (pointerCoordsArr3 == null) {
                        kotlin.u.d.l.q("pointerCoords");
                        throw null;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i2, i3, pointerPropertiesArr4, pointerCoordsArr3, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                    kotlin.u.d.l.d(motionEventObtain, "obtain(\n        event.downTime,\n        event.eventTime,\n        action,\n        count,\n        pointerProps,  /* props are copied and hence it is safe to use static array here */\n        pointerCoords,  /* same applies to coords */\n        event.metaState,\n        event.buttonState,\n        event.xPrecision,\n        event.yPrecision,\n        event.deviceId,\n        event.edgeFlags,\n        event.source,\n        event.flags\n      )");
                    float f = -rawX;
                    float f3 = -rawY;
                    motionEvent.offsetLocation(f, f3);
                    motionEventObtain.offsetLocation(f, f3);
                    return motionEventObtain;
                } catch (IllegalArgumentException e2) {
                    throw new AdaptEventException(this, motionEvent, e2);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("pointerCoords.size=");
        MotionEvent.PointerCoords[] pointerCoordsArr4 = J;
        if (pointerCoordsArr4 == null) {
            kotlin.u.d.l.q("pointerCoords");
            throw null;
        }
        sb.append(pointerCoordsArr4.length);
        sb.append(", pointerProps.size=");
        MotionEvent.PointerProperties[] pointerPropertiesArr5 = I;
        if (pointerPropertiesArr5 == null) {
            kotlin.u.d.l.q("pointerProps");
            throw null;
        }
        sb.append(pointerPropertiesArr5.length);
        throw new IllegalStateException(sb.toString());
    }

    private final void l(b bVar) {
        if (this.l == null) {
            this.l = Arguments.createArray();
        }
        WritableArray writableArray = this.l;
        kotlin.u.d.l.c(writableArray);
        writableArray.pushMap(s(bVar));
    }

    private final void m(b bVar) {
        if (this.m == null) {
            this.m = Arguments.createArray();
        }
        WritableArray writableArray = this.m;
        kotlin.u.d.l.c(writableArray);
        writableArray.pushMap(s(bVar));
    }

    private final void p() {
        this.n = 4;
        this.l = null;
        A();
        b[] bVarArr = this.p;
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            b bVar = bVarArr[i];
            i++;
            if (bVar != null) {
                l(bVar);
            }
        }
        this.o = 0;
        kotlin.collections.i.j(this.p, null, 0, 0, 6, null);
        w();
    }

    private final WritableMap s(b bVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", bVar.c());
        writableMapCreateMap.putDouble("x", com.facebook.react.uimanager.o.a(bVar.d()));
        writableMapCreateMap.putDouble("y", com.facebook.react.uimanager.o.a(bVar.e()));
        writableMapCreateMap.putDouble("absoluteX", com.facebook.react.uimanager.o.a(bVar.a()));
        writableMapCreateMap.putDouble("absoluteY", com.facebook.react.uimanager.o.a(bVar.b()));
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(GestureHandler gestureHandler) {
        kotlin.u.d.l.e(gestureHandler, "$this_applySelf");
        gestureHandler.o();
    }

    private final void v(MotionEvent motionEvent) {
        this.l = null;
        this.n = 1;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.p[pointerId] = new b(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent.getX(motionEvent.getActionIndex()) + (motionEvent.getRawX() - motionEvent.getX())) - this.c[0], (motionEvent.getY(motionEvent.getActionIndex()) + (motionEvent.getRawY() - motionEvent.getY())) - this.c[1]);
        this.o++;
        b bVar = this.p[pointerId];
        kotlin.u.d.l.c(bVar);
        l(bVar);
        A();
        w();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    private final void x(MotionEvent motionEvent) {
        this.l = null;
        this.n = 2;
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i = 0;
        if (pointerCount > 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = i2 + 1;
                b bVar = this.p[motionEvent.getPointerId(i2)];
                if (bVar != null) {
                    if (bVar.d() == motionEvent.getX(i2)) {
                        if (!(bVar.e() == motionEvent.getY(i2))) {
                            bVar.h(motionEvent.getX(i2));
                            bVar.i(motionEvent.getY(i2));
                            bVar.f((motionEvent.getX(i2) + rawX) - this.c[0]);
                            bVar.g((motionEvent.getY(i2) + rawY) - this.c[1]);
                            l(bVar);
                            i3++;
                        }
                    } else {
                        bVar.h(motionEvent.getX(i2));
                        bVar.i(motionEvent.getY(i2));
                        bVar.f((motionEvent.getX(i2) + rawX) - this.c[0]);
                        bVar.g((motionEvent.getY(i2) + rawY) - this.c[1]);
                        l(bVar);
                        i3++;
                    }
                }
                if (i4 >= pointerCount) {
                    break;
                } else {
                    i2 = i4;
                }
            }
            i = i3;
        }
        if (i > 0) {
            A();
            w();
        }
    }

    private final void y(MotionEvent motionEvent) {
        A();
        this.l = null;
        this.n = 3;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.p[pointerId] = new b(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent.getX(motionEvent.getActionIndex()) + (motionEvent.getRawX() - motionEvent.getX())) - this.c[0], (motionEvent.getY(motionEvent.getActionIndex()) + (motionEvent.getRawY() - motionEvent.getY())) - this.c[1]);
        b bVar = this.p[pointerId];
        kotlin.u.d.l.c(bVar);
        l(bVar);
        this.p[pointerId] = null;
        this.o--;
        w();
    }

    public final void A0(int i) {
        this.d = i;
    }

    public final void B() {
        int i = this.f;
        if (i == 4 || i == 0 || i == 2) {
            b0(1);
        }
    }

    public boolean B0(GestureHandler<?> gestureHandler) {
        i iVar;
        kotlin.u.d.l.e(gestureHandler, "handler");
        if (gestureHandler == this || (iVar = this.C) == null) {
            return false;
        }
        return iVar.a(this, gestureHandler);
    }

    public boolean C0(GestureHandler<?> gestureHandler) {
        kotlin.u.d.l.e(gestureHandler, "handler");
        if (gestureHandler == this) {
            return true;
        }
        i iVar = this.C;
        if (iVar == null) {
            return false;
        }
        return iVar.b(this, gestureHandler);
    }

    public final int D() {
        return this.k;
    }

    public boolean D0(GestureHandler<?> gestureHandler) {
        i iVar;
        kotlin.u.d.l.e(gestureHandler, "handler");
        if (gestureHandler == this || (iVar = this.C) == null) {
            return false;
        }
        return iVar.d(this, gestureHandler);
    }

    public final int E() {
        return this.D;
    }

    public final boolean E0(GestureHandler<?> gestureHandler) {
        i iVar;
        kotlin.u.d.l.e(gestureHandler, "handler");
        if (gestureHandler == this || (iVar = this.C) == null) {
            return false;
        }
        return iVar.c(this, gestureHandler);
    }

    public final short F() {
        return this.s;
    }

    public final void F0(int i) {
        int[] iArr = this.a;
        if (iArr[i] == -1) {
            iArr[i] = C();
            this.f5224b++;
        }
    }

    public final float G() {
        return this.f5226t - this.c[0];
    }

    public final void G0(int i) {
        int[] iArr = this.a;
        if (iArr[i] != -1) {
            iArr[i] = -1;
            this.f5224b--;
        }
    }

    public final float H() {
        return this.f5227u - this.c[1];
    }

    public final void H0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            v(motionEvent);
            x(motionEvent);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
            x(motionEvent);
            y(motionEvent);
        } else if (motionEvent.getActionMasked() == 2) {
            x(motionEvent);
        }
    }

    public final float I() {
        return this.f5226t - this.w;
    }

    public final boolean I0() {
        int i;
        return (!this.j || (i = this.f) == 1 || i == 3 || i == 5 || this.f5224b <= 0) ? false : true;
    }

    public final float J() {
        return this.f5227u - this.x;
    }

    public final boolean K() {
        return this.q;
    }

    public final int L() {
        return this.z;
    }

    public final boolean M() {
        return this.G;
    }

    public final int N() {
        return this.f;
    }

    public final int O() {
        return this.d;
    }

    public final int P() {
        return this.n;
    }

    public final int Q() {
        return this.o;
    }

    public final View R() {
        return this.f5225e;
    }

    public final void T(MotionEvent motionEvent) {
        int i;
        kotlin.u.d.l.e(motionEvent, "origEvent");
        if (!this.j || (i = this.f) == 3 || i == 1 || i == 5 || this.f5224b < 1) {
            return;
        }
        try {
            MotionEvent motionEventK = k(motionEvent);
            this.g = motionEventK.getX();
            this.h = motionEventK.getY();
            this.z = motionEventK.getPointerCount();
            boolean Z = Z(this.f5225e, this.g, this.h);
            this.i = Z;
            if (this.y && !Z) {
                int i2 = this.f;
                if (i2 == 4) {
                    o();
                    return;
                } else {
                    if (i2 == 2) {
                        B();
                        return;
                    }
                    return;
                }
            }
            this.f5226t = l.a.a(motionEventK, true);
            this.f5227u = l.a.b(motionEventK, true);
            this.w = motionEventK.getRawX() - motionEventK.getX();
            this.x = motionEventK.getRawY() - motionEventK.getY();
            e0(motionEventK);
            if (kotlin.u.d.l.a(motionEventK, motionEvent)) {
                return;
            }
            motionEventK.recycle();
        } catch (AdaptEventException unused) {
            B();
        }
    }

    public final boolean U(GestureHandler<?> gestureHandler) {
        kotlin.u.d.l.e(gestureHandler, "other");
        int length = this.a.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (this.a[i] != -1 && gestureHandler.a[i] != -1) {
                    return true;
                }
                if (i2 <= length) {
                    i = i2;
                }
            }
        }
        return false;
    }

    public final boolean V() {
        return this.E;
    }

    public final boolean W() {
        return this.F;
    }

    public final boolean X() {
        return this.j;
    }

    public final boolean Y() {
        return this.i;
    }

    public final boolean Z(View view, float f, float f3) {
        float f4;
        kotlin.u.d.l.c(view);
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.r;
        float f5 = 0.0f;
        if (fArr != null) {
            kotlin.u.d.l.c(fArr);
            float f6 = fArr[0];
            float[] fArr2 = this.r;
            kotlin.u.d.l.c(fArr2);
            float f7 = fArr2[1];
            float[] fArr3 = this.r;
            kotlin.u.d.l.c(fArr3);
            float f8 = fArr3[2];
            float[] fArr4 = this.r;
            kotlin.u.d.l.c(fArr4);
            float f9 = fArr4[3];
            float f10 = H.c(f6) ? 0.0f - f6 : 0.0f;
            f5 = H.c(f7) ? 0.0f - f7 : 0.0f;
            if (H.c(f8)) {
                width += f8;
            }
            if (H.c(f9)) {
                height += f9;
            }
            float[] fArr5 = this.r;
            kotlin.u.d.l.c(fArr5);
            float f11 = fArr5[4];
            float[] fArr6 = this.r;
            kotlin.u.d.l.c(fArr6);
            float f12 = fArr6[5];
            if (H.c(f11)) {
                if (!H.c(f6)) {
                    f10 = width - f11;
                } else if (!H.c(f8)) {
                    width = f11 + f10;
                }
            }
            if (H.c(f12)) {
                if (!H.c(f7)) {
                    f5 = height - f12;
                } else if (!H.c(f9)) {
                    height = f5 + f12;
                }
            }
            f4 = f5;
            f5 = f10;
        } else {
            f4 = 0.0f;
        }
        if (f5 <= f && f <= width) {
            if (f4 <= f3 && f3 <= height) {
                return true;
            }
        }
        return false;
    }

    protected void d0() {
    }

    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        b0(1);
    }

    protected void f0() {
    }

    protected void g0() {
    }

    protected void h0(int i, int i2) {
    }

    public final void i() {
        j(false);
    }

    public final void i0(View view, j jVar) {
        if (!(this.f5225e == null && this.A == null)) {
            throw new IllegalStateException("Already prepared or hasn't been reset".toString());
        }
        Arrays.fill(this.a, -1);
        this.f5224b = 0;
        this.f = 0;
        this.f5225e = view;
        this.A = jVar;
        Window windowS = S(view == null ? null : view.getContext());
        View decorView = windowS != null ? windowS.getDecorView() : null;
        if (decorView != null) {
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int[] iArr = this.c;
            iArr[0] = rect.left;
            iArr[1] = rect.top;
        } else {
            int[] iArr2 = this.c;
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        f0();
    }

    public void j(boolean z) {
        if (!this.v || z) {
            int i = this.f;
            if (i == 0 || i == 2) {
                b0(4);
            }
        }
    }

    public final void j0() {
        this.f5225e = null;
        this.A = null;
        Arrays.fill(this.a, -1);
        this.f5224b = 0;
        this.o = 0;
        kotlin.collections.i.j(this.p, null, 0, 0, 6, null);
        this.n = 0;
        g0();
    }

    public void k0() {
        this.q = false;
        this.v = false;
        this.y = false;
        this.j = true;
        this.r = null;
    }

    public void l0() {
    }

    protected final ConcreteGestureHandlerT m0() {
        return this;
    }

    public final void n() {
        if (this.f == 0) {
            b0(2);
        }
    }

    public final void n0(int i) {
        this.k = i;
    }

    public final void o() {
        int i = this.f;
        if (i == 4 || i == 0 || i == 2) {
            d0();
            b0(3);
        }
    }

    public final void o0(int i) {
        this.D = i;
    }

    public final void p0(boolean z) {
        this.E = z;
    }

    public final WritableArray q() {
        WritableArray writableArray = this.m;
        this.m = null;
        return writableArray;
    }

    public final void q0(boolean z) {
        this.F = z;
    }

    public final WritableArray r() {
        WritableArray writableArray = this.l;
        this.l = null;
        return writableArray;
    }

    public final ConcreteGestureHandlerT r0(boolean z) {
        f(this);
        if (R() != null && X() != z) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.b
                @Override // java.lang.Runnable
                public final void run() {
                    GestureHandler.s0(this.a);
                }
            });
        }
        this.j = z;
        return this;
    }

    public void t(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        p pVar = this.B;
        if (pVar == null) {
            return;
        }
        m0();
        pVar.c(this, motionEvent);
    }

    public final ConcreteGestureHandlerT t0(float f, float f3, float f4, float f5, float f6, float f7) {
        f(this);
        if (this.r == null) {
            this.r = new float[6];
        }
        float[] fArr = this.r;
        kotlin.u.d.l.c(fArr);
        fArr[0] = f;
        float[] fArr2 = this.r;
        kotlin.u.d.l.c(fArr2);
        fArr2[1] = f3;
        float[] fArr3 = this.r;
        kotlin.u.d.l.c(fArr3);
        fArr3[2] = f4;
        float[] fArr4 = this.r;
        kotlin.u.d.l.c(fArr4);
        fArr4[3] = f5;
        float[] fArr5 = this.r;
        kotlin.u.d.l.c(fArr5);
        fArr5[4] = f6;
        float[] fArr6 = this.r;
        kotlin.u.d.l.c(fArr6);
        fArr6[5] = f7;
        if (!((H.c(f6) && H.c(f) && H.c(f4)) ? false : true)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined".toString());
        }
        if (!(!H.c(f6) || H.c(f) || H.c(f4))) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined".toString());
        }
        if (!((H.c(f7) && H.c(f5) && H.c(f3)) ? false : true)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined".toString());
        }
        if (!H.c(f7) || H.c(f5) || H.c(f3)) {
            return this;
        }
        throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined".toString());
    }

    public String toString() {
        String simpleName;
        View view = this.f5225e;
        if (view == null) {
            simpleName = null;
        } else {
            kotlin.u.d.l.c(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.d + "]:" + ((Object) simpleName);
    }

    public void u(int i, int i2) {
        p pVar = this.B;
        if (pVar == null) {
            return;
        }
        m0();
        pVar.b(this, i, i2);
    }

    public final ConcreteGestureHandlerT u0(i iVar) {
        f(this);
        this.C = iVar;
        return this;
    }

    public final ConcreteGestureHandlerT v0(boolean z) {
        f(this);
        this.v = z;
        return this;
    }

    public void w() {
        p pVar;
        if (this.l == null || (pVar = this.B) == null) {
            return;
        }
        m0();
        pVar.a(this);
    }

    public final void w0(boolean z) {
        this.q = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GestureHandler<?> x0(p pVar) {
        this.B = pVar;
        return this;
    }

    public final ConcreteGestureHandlerT y0(boolean z) {
        f(this);
        this.y = z;
        return this;
    }

    public final void z() {
        int i = this.f;
        if (i == 2 || i == 4) {
            b0(5);
        }
    }

    public final void z0(boolean z) {
        this.G = z;
    }
}
