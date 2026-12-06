package com.swmansion.gesturehandler.react;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.s;
import com.facebook.react.uimanager.o;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.GestureHandler;
import com.swmansion.gesturehandler.m;
import com.swmansion.gesturehandler.n;
import com.swmansion.gesturehandler.p;
import com.swmansion.gesturehandler.q;
import com.swmansion.gesturehandler.r;
import com.swmansion.gesturehandler.t;
import com.swmansion.gesturehandler.v;
import com.swmansion.gesturehandler.x;
import com.xiaomi.clientreport.data.Config;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.g0;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = RNGestureHandlerModule.MODULE_NAME)
public final class RNGestureHandlerModule extends ReactContextBaseJavaModule {
    public static final a Companion = new a(null);
    private static final String KEY_DIRECTION = "direction";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_HIT_SLOP = "hitSlop";
    private static final String KEY_HIT_SLOP_BOTTOM = "bottom";
    private static final String KEY_HIT_SLOP_HEIGHT = "height";
    private static final String KEY_HIT_SLOP_HORIZONTAL = "horizontal";
    private static final String KEY_HIT_SLOP_LEFT = "left";
    private static final String KEY_HIT_SLOP_RIGHT = "right";
    private static final String KEY_HIT_SLOP_TOP = "top";
    private static final String KEY_HIT_SLOP_VERTICAL = "vertical";
    private static final String KEY_HIT_SLOP_WIDTH = "width";
    private static final String KEY_LONG_PRESS_MAX_DIST = "maxDist";
    private static final String KEY_LONG_PRESS_MIN_DURATION_MS = "minDurationMs";
    private static final String KEY_MANUAL_ACTIVATION = "manualActivation";
    private static final String KEY_NATIVE_VIEW_DISALLOW_INTERRUPTION = "disallowInterruption";
    private static final String KEY_NATIVE_VIEW_SHOULD_ACTIVATE_ON_START = "shouldActivateOnStart";
    private static final String KEY_NEEDS_POINTER_DATA = "needsPointerData";
    private static final String KEY_NUMBER_OF_POINTERS = "numberOfPointers";
    private static final String KEY_PAN_ACTIVATE_AFTER_LONG_PRESS = "activateAfterLongPress";
    private static final String KEY_PAN_ACTIVE_OFFSET_X_END = "activeOffsetXEnd";
    private static final String KEY_PAN_ACTIVE_OFFSET_X_START = "activeOffsetXStart";
    private static final String KEY_PAN_ACTIVE_OFFSET_Y_END = "activeOffsetYEnd";
    private static final String KEY_PAN_ACTIVE_OFFSET_Y_START = "activeOffsetYStart";
    private static final String KEY_PAN_AVG_TOUCHES = "avgTouches";
    private static final String KEY_PAN_FAIL_OFFSET_RANGE_X_END = "failOffsetXEnd";
    private static final String KEY_PAN_FAIL_OFFSET_RANGE_X_START = "failOffsetXStart";
    private static final String KEY_PAN_FAIL_OFFSET_RANGE_Y_END = "failOffsetYEnd";
    private static final String KEY_PAN_FAIL_OFFSET_RANGE_Y_START = "failOffsetYStart";
    private static final String KEY_PAN_MAX_POINTERS = "maxPointers";
    private static final String KEY_PAN_MIN_DIST = "minDist";
    private static final String KEY_PAN_MIN_POINTERS = "minPointers";
    private static final String KEY_PAN_MIN_VELOCITY = "minVelocity";
    private static final String KEY_PAN_MIN_VELOCITY_X = "minVelocityX";
    private static final String KEY_PAN_MIN_VELOCITY_Y = "minVelocityY";
    private static final String KEY_SHOULD_CANCEL_WHEN_OUTSIDE = "shouldCancelWhenOutside";
    private static final String KEY_TAP_MAX_DELAY_MS = "maxDelayMs";
    private static final String KEY_TAP_MAX_DELTA_X = "maxDeltaX";
    private static final String KEY_TAP_MAX_DELTA_Y = "maxDeltaY";
    private static final String KEY_TAP_MAX_DIST = "maxDist";
    private static final String KEY_TAP_MAX_DURATION_MS = "maxDurationMs";
    private static final String KEY_TAP_MIN_POINTERS = "minPointers";
    private static final String KEY_TAP_NUMBER_OF_TAPS = "numberOfTaps";
    public static final String MODULE_NAME = "RNGestureHandlerModule";
    private final List<Integer> enqueuedRootViewInit;
    private final k eventListener;
    private final c<?>[] handlerFactories;
    private final com.swmansion.gesturehandler.react.f interactionManager;
    private final com.swmansion.gesturehandler.react.g registry;
    private final List<com.swmansion.gesturehandler.react.h> roots;

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(GestureHandler<?> gestureHandler, ReadableMap readableMap) {
            float fB;
            float fB2;
            float fB3;
            float fB4;
            if (readableMap.getType(RNGestureHandlerModule.KEY_HIT_SLOP) == ReadableType.Number) {
                float fB5 = o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP));
                gestureHandler.t0(fB5, fB5, fB5, fB5, Float.NaN, Float.NaN);
                return;
            }
            ReadableMap map = readableMap.getMap(RNGestureHandlerModule.KEY_HIT_SLOP);
            l.c(map);
            l.d(map, "config.getMap(KEY_HIT_SLOP)!!");
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_HORIZONTAL)) {
                fB = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_HORIZONTAL));
                fB2 = fB;
            } else {
                fB = Float.NaN;
                fB2 = Float.NaN;
            }
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_VERTICAL)) {
                fB3 = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_VERTICAL));
                fB4 = fB3;
            } else {
                fB3 = Float.NaN;
                fB4 = Float.NaN;
            }
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_LEFT)) {
                fB = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_LEFT));
            }
            float f = fB;
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_TOP)) {
                fB3 = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_TOP));
            }
            float f3 = fB3;
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_RIGHT)) {
                fB2 = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_RIGHT));
            }
            float f4 = fB2;
            if (map.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP_BOTTOM)) {
                fB4 = o.b(map.getDouble(RNGestureHandlerModule.KEY_HIT_SLOP_BOTTOM));
            }
            gestureHandler.t0(f, f3, f4, fB4, map.hasKey("width") ? o.b(map.getDouble("width")) : Float.NaN, map.hasKey("height") ? o.b(map.getDouble("height")) : Float.NaN);
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class b extends c<com.swmansion.gesturehandler.h> {
        private final Class<com.swmansion.gesturehandler.h> a = com.swmansion.gesturehandler.h.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5237b = "FlingGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5237b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<com.swmansion.gesturehandler.h> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(com.swmansion.gesturehandler.h hVar, ReadableMap readableMap) {
            l.e(hVar, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            super.b(hVar, readableMap);
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_NUMBER_OF_POINTERS)) {
                hVar.N0(readableMap.getInt(RNGestureHandlerModule.KEY_NUMBER_OF_POINTERS));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_DIRECTION)) {
                hVar.M0(readableMap.getInt(RNGestureHandlerModule.KEY_DIRECTION));
            }
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public com.swmansion.gesturehandler.h c(Context context) {
            return new com.swmansion.gesturehandler.h();
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(com.swmansion.gesturehandler.h hVar, WritableMap writableMap) {
            l.e(hVar, "handler");
            l.e(writableMap, "eventData");
            super.a(hVar, writableMap);
            writableMap.putDouble("x", o.a(hVar.I()));
            writableMap.putDouble("y", o.a(hVar.J()));
            writableMap.putDouble("absoluteX", o.a(hVar.G()));
            writableMap.putDouble("absoluteY", o.a(hVar.H()));
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static abstract class c<T extends GestureHandler<T>> implements com.swmansion.gesturehandler.react.e<T> {
        @Override // com.swmansion.gesturehandler.react.e
        public void a(T t2, WritableMap writableMap) {
            l.e(t2, "handler");
            l.e(writableMap, "eventData");
            writableMap.putDouble(RNGestureHandlerModule.KEY_NUMBER_OF_POINTERS, t2.L());
        }

        public void b(T t2, ReadableMap readableMap) {
            l.e(t2, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            t2.k0();
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_SHOULD_CANCEL_WHEN_OUTSIDE)) {
                t2.y0(readableMap.getBoolean(RNGestureHandlerModule.KEY_SHOULD_CANCEL_WHEN_OUTSIDE));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_ENABLED)) {
                t2.r0(readableMap.getBoolean(RNGestureHandlerModule.KEY_ENABLED));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_HIT_SLOP)) {
                RNGestureHandlerModule.Companion.b(t2, readableMap);
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_NEEDS_POINTER_DATA)) {
                t2.w0(readableMap.getBoolean(RNGestureHandlerModule.KEY_NEEDS_POINTER_DATA));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_MANUAL_ACTIVATION)) {
                t2.v0(readableMap.getBoolean(RNGestureHandlerModule.KEY_MANUAL_ACTIVATION));
            }
        }

        public abstract T c(Context context);

        public abstract String d();

        public abstract Class<T> e();
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class d extends c<m> {
        private final Class<m> a = m.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5238b = "LongPressGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5238b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<m> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(m mVar, ReadableMap readableMap) {
            l.e(mVar, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            super.b(mVar, readableMap);
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_LONG_PRESS_MIN_DURATION_MS)) {
                mVar.N0(readableMap.getInt(RNGestureHandlerModule.KEY_LONG_PRESS_MIN_DURATION_MS));
            }
            if (readableMap.hasKey("maxDist")) {
                mVar.M0(o.b(readableMap.getDouble("maxDist")));
            }
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public m c(Context context) {
            l.c(context);
            return new m(context);
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(m mVar, WritableMap writableMap) {
            l.e(mVar, "handler");
            l.e(writableMap, "eventData");
            super.a(mVar, writableMap);
            writableMap.putDouble("x", o.a(mVar.I()));
            writableMap.putDouble("y", o.a(mVar.J()));
            writableMap.putDouble("absoluteX", o.a(mVar.G()));
            writableMap.putDouble("absoluteY", o.a(mVar.H()));
            writableMap.putInt("duration", mVar.J0());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class e extends c<n> {
        private final Class<n> a = n.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5239b = "ManualGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5239b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<n> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public n c(Context context) {
            return new n();
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class f extends c<com.swmansion.gesturehandler.o> {
        private final Class<com.swmansion.gesturehandler.o> a = com.swmansion.gesturehandler.o.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5240b = "NativeViewGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5240b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<com.swmansion.gesturehandler.o> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(com.swmansion.gesturehandler.o oVar, ReadableMap readableMap) {
            l.e(oVar, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            super.b(oVar, readableMap);
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_NATIVE_VIEW_SHOULD_ACTIVATE_ON_START)) {
                oVar.K0(readableMap.getBoolean(RNGestureHandlerModule.KEY_NATIVE_VIEW_SHOULD_ACTIVATE_ON_START));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_NATIVE_VIEW_DISALLOW_INTERRUPTION)) {
                oVar.J0(readableMap.getBoolean(RNGestureHandlerModule.KEY_NATIVE_VIEW_DISALLOW_INTERRUPTION));
            }
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public com.swmansion.gesturehandler.o c(Context context) {
            return new com.swmansion.gesturehandler.o();
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(com.swmansion.gesturehandler.o oVar, WritableMap writableMap) {
            l.e(oVar, "handler");
            l.e(writableMap, "eventData");
            super.a(oVar, writableMap);
            writableMap.putBoolean("pointerInside", oVar.Y());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class g extends c<q> {
        private final Class<q> a = q.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5241b = "PanGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5241b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<q> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(q qVar, ReadableMap readableMap) {
            boolean z;
            l.e(qVar, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            super.b(qVar, readableMap);
            boolean z2 = true;
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_X_START)) {
                qVar.R0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_X_START)));
                z = true;
            } else {
                z = false;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_X_END)) {
                qVar.Q0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_X_END)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_X_START)) {
                qVar.W0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_X_START)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_X_END)) {
                qVar.V0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_X_END)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_Y_START)) {
                qVar.T0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_Y_START)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_Y_END)) {
                qVar.S0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_ACTIVE_OFFSET_Y_END)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_Y_START)) {
                qVar.Y0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_Y_START)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_Y_END)) {
                qVar.X0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_FAIL_OFFSET_RANGE_Y_END)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY)) {
                qVar.c1(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY_X)) {
                qVar.d1(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY_X)));
                z = true;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY_Y)) {
                qVar.e1(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_MIN_VELOCITY_Y)));
            } else {
                z2 = z;
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_MIN_DIST)) {
                qVar.a1(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_PAN_MIN_DIST)));
            } else if (z2) {
                qVar.a1(Float.MAX_VALUE);
            }
            if (readableMap.hasKey("minPointers")) {
                qVar.b1(readableMap.getInt("minPointers"));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_MAX_POINTERS)) {
                qVar.Z0(readableMap.getInt(RNGestureHandlerModule.KEY_PAN_MAX_POINTERS));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_AVG_TOUCHES)) {
                qVar.U0(readableMap.getBoolean(RNGestureHandlerModule.KEY_PAN_AVG_TOUCHES));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_PAN_ACTIVATE_AFTER_LONG_PRESS)) {
                qVar.P0(readableMap.getInt(RNGestureHandlerModule.KEY_PAN_ACTIVATE_AFTER_LONG_PRESS));
            }
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public q c(Context context) {
            return new q(context);
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(q qVar, WritableMap writableMap) {
            l.e(qVar, "handler");
            l.e(writableMap, "eventData");
            super.a(qVar, writableMap);
            writableMap.putDouble("x", o.a(qVar.I()));
            writableMap.putDouble("y", o.a(qVar.J()));
            writableMap.putDouble("absoluteX", o.a(qVar.G()));
            writableMap.putDouble("absoluteY", o.a(qVar.H()));
            writableMap.putDouble("translationX", o.a(qVar.K0()));
            writableMap.putDouble("translationY", o.a(qVar.L0()));
            writableMap.putDouble("velocityX", o.a(qVar.M0()));
            writableMap.putDouble("velocityY", o.a(qVar.N0()));
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class h extends c<r> {
        private final Class<r> a = r.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5242b = "PinchGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5242b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<r> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public r c(Context context) {
            return new r();
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void a(r rVar, WritableMap writableMap) {
            l.e(rVar, "handler");
            l.e(writableMap, "eventData");
            super.a(rVar, writableMap);
            writableMap.putDouble("scale", rVar.Q0());
            writableMap.putDouble("focalX", o.a(rVar.O0()));
            writableMap.putDouble("focalY", o.a(rVar.P0()));
            writableMap.putDouble("velocity", rVar.R0());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class i extends c<v> {
        private final Class<v> a = v.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5243b = "RotationGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5243b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<v> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public v c(Context context) {
            return new v();
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, WritableMap writableMap) {
            l.e(vVar, "handler");
            l.e(writableMap, "eventData");
            super.a(vVar, writableMap);
            writableMap.putDouble("rotation", vVar.N0());
            writableMap.putDouble("anchorX", o.a(vVar.L0()));
            writableMap.putDouble("anchorY", o.a(vVar.M0()));
            writableMap.putDouble("velocity", vVar.O0());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    private static final class j extends c<x> {
        private final Class<x> a = x.class;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5244b = "TapGestureHandler";

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public String d() {
            return this.f5244b;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        public Class<x> e() {
            return this.a;
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(x xVar, ReadableMap readableMap) {
            l.e(xVar, "handler");
            l.e(readableMap, PaymentConstants.Category.CONFIG);
            super.b(xVar, readableMap);
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_TAP_NUMBER_OF_TAPS)) {
                xVar.S0(readableMap.getInt(RNGestureHandlerModule.KEY_TAP_NUMBER_OF_TAPS));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_TAP_MAX_DURATION_MS)) {
                xVar.O0(readableMap.getInt(RNGestureHandlerModule.KEY_TAP_MAX_DURATION_MS));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_TAP_MAX_DELAY_MS)) {
                xVar.M0(readableMap.getInt(RNGestureHandlerModule.KEY_TAP_MAX_DELAY_MS));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_TAP_MAX_DELTA_X)) {
                xVar.P0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_TAP_MAX_DELTA_X)));
            }
            if (readableMap.hasKey(RNGestureHandlerModule.KEY_TAP_MAX_DELTA_Y)) {
                xVar.Q0(o.b(readableMap.getDouble(RNGestureHandlerModule.KEY_TAP_MAX_DELTA_Y)));
            }
            if (readableMap.hasKey("maxDist")) {
                xVar.N0(o.b(readableMap.getDouble("maxDist")));
            }
            if (readableMap.hasKey("minPointers")) {
                xVar.R0(readableMap.getInt("minPointers"));
            }
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public x c(Context context) {
            return new x();
        }

        @Override // com.swmansion.gesturehandler.react.RNGestureHandlerModule.c, com.swmansion.gesturehandler.react.e
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(x xVar, WritableMap writableMap) {
            l.e(xVar, "handler");
            l.e(writableMap, "eventData");
            super.a(xVar, writableMap);
            writableMap.putDouble("x", o.a(xVar.I()));
            writableMap.putDouble("y", o.a(xVar.J()));
            writableMap.putDouble("absoluteX", o.a(xVar.G()));
            writableMap.putDouble("absoluteY", o.a(xVar.H()));
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerModule.kt */
    public static final class k implements p {
        k() {
        }

        @Override // com.swmansion.gesturehandler.p
        public <T extends GestureHandler<T>> void a(T t2) throws Exception {
            l.e(t2, "handler");
            RNGestureHandlerModule.this.onTouchEvent(t2);
        }

        @Override // com.swmansion.gesturehandler.p
        public <T extends GestureHandler<T>> void b(T t2, int i, int i2) throws Exception {
            l.e(t2, "handler");
            RNGestureHandlerModule.this.onStateChange(t2, i, i2);
        }

        @Override // com.swmansion.gesturehandler.p
        public <T extends GestureHandler<T>> void c(T t2, MotionEvent motionEvent) throws Exception {
            l.e(t2, "handler");
            l.e(motionEvent, "event");
            RNGestureHandlerModule.this.onHandlerUpdate(t2);
        }
    }

    public RNGestureHandlerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.eventListener = new k();
        this.handlerFactories = new c[]{new f(), new j(), new d(), new g(), new h(), new i(), new b(), new e()};
        this.registry = new com.swmansion.gesturehandler.react.g();
        this.interactionManager = new com.swmansion.gesturehandler.react.f();
        this.roots = new ArrayList();
        this.enqueuedRootViewInit = new ArrayList();
    }

    private final native void decorateRuntime(long j2);

    private final <T extends GestureHandler<T>> c<T> findFactoryForHandler(GestureHandler<T> gestureHandler) {
        for (Object obj : this.handlerFactories) {
            c<T> cVar = (c<T>) obj;
            if (l.a(cVar.e(), gestureHandler.getClass())) {
                return cVar;
            }
        }
        return null;
    }

    private final com.swmansion.gesturehandler.react.h findRootHelperForViewAncestor(int i2) {
        com.swmansion.gesturehandler.react.h hVar;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.d(reactApplicationContext, "reactApplicationContext");
        int iResolveRootTagFromReactTag = com.swmansion.gesturehandler.g.b(reactApplicationContext).resolveRootTagFromReactTag(i2);
        Object obj = null;
        if (iResolveRootTagFromReactTag < 1) {
            return null;
        }
        synchronized (this.roots) {
            for (Object obj2 : this.roots) {
                com.swmansion.gesturehandler.react.h hVar2 = (com.swmansion.gesturehandler.react.h) obj2;
                if ((hVar2.c() instanceof s) && ((s) hVar2.c()).getRootViewTag() == iResolveRootTagFromReactTag) {
                    obj = obj2;
                    break;
                }
            }
            hVar = (com.swmansion.gesturehandler.react.h) obj;
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void onHandlerUpdate(T t2) throws Exception {
        if (t2.O() >= 0 && t2.N() == 4) {
            c<T> cVarFindFactoryForHandler = findFactoryForHandler(t2);
            if (t2.D() == 1) {
                sendEventForReanimated(com.swmansion.gesturehandler.react.d.c.b(t2, cVarFindFactoryForHandler));
                return;
            }
            if (t2.D() == 2) {
                sendEventForNativeAnimatedEvent(com.swmansion.gesturehandler.react.d.c.b(t2, cVarFindFactoryForHandler));
            } else if (t2.D() == 3) {
                sendEventForDirectEvent(com.swmansion.gesturehandler.react.d.c.b(t2, cVarFindFactoryForHandler));
            } else if (t2.D() == 4) {
                sendEventForDeviceEvent("onGestureHandlerEvent", com.swmansion.gesturehandler.react.d.c.a(t2, cVarFindFactoryForHandler));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void onStateChange(T t2, int i2, int i3) throws Exception {
        if (t2.O() < 0) {
            return;
        }
        c<T> cVarFindFactoryForHandler = findFactoryForHandler(t2);
        if (t2.D() == 1) {
            sendEventForReanimated(com.swmansion.gesturehandler.react.i.f5251b.b(t2, i2, i3, cVarFindFactoryForHandler));
            return;
        }
        if (t2.D() == 2 || t2.D() == 3) {
            sendEventForDirectEvent(com.swmansion.gesturehandler.react.i.f5251b.b(t2, i2, i3, cVarFindFactoryForHandler));
        } else if (t2.D() == 4) {
            sendEventForDeviceEvent("onGestureHandlerStateChange", com.swmansion.gesturehandler.react.i.f5251b.a(t2, cVarFindFactoryForHandler, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void onTouchEvent(T t2) throws Exception {
        if (t2.O() < 0) {
            return;
        }
        if (t2.N() == 2 || t2.N() == 4 || t2.N() == 0 || t2.R() != null) {
            if (t2.D() == 1) {
                sendEventForReanimated(com.swmansion.gesturehandler.react.j.c.b(t2));
            } else if (t2.D() == 4) {
                sendEventForDeviceEvent("onGestureHandlerEvent", com.swmansion.gesturehandler.react.j.c.a(t2));
            }
        }
    }

    private final void sendEventForDeviceEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.d(reactApplicationContext, "reactApplicationContext");
        com.swmansion.gesturehandler.g.a(reactApplicationContext).emit(str, writableMap);
    }

    private final <T extends com.facebook.react.uimanager.events.c<T>> void sendEventForDirectEvent(T t2) throws Exception {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.d(reactApplicationContext, "reactApplicationContext");
        t.a(reactApplicationContext, t2);
    }

    private final void sendEventForNativeAnimatedEvent(com.swmansion.gesturehandler.react.d dVar) throws Exception {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.d(reactApplicationContext, "reactApplicationContext");
        t.a(reactApplicationContext, dVar);
    }

    private final <T extends com.facebook.react.uimanager.events.c<T>> void sendEventForReanimated(T t2) throws Exception {
        sendEventForDirectEvent(t2);
    }

    @ReactMethod
    public final void attachGestureHandler(int i2, int i3, int i4) {
        if (this.registry.b(i2, i3, i4)) {
            return;
        }
        throw new JSApplicationIllegalArgumentException("Handler with tag " + i2 + " does not exists");
    }

    @ReactMethod
    public final <T extends GestureHandler<T>> void createGestureHandler(String str, int i2, ReadableMap readableMap) {
        l.e(str, "handlerName");
        l.e(readableMap, PaymentConstants.Category.CONFIG);
        c<?>[] cVarArr = this.handlerFactories;
        int length = cVarArr.length;
        int i3 = 0;
        while (i3 < length) {
            c<?> cVar = cVarArr[i3];
            i3++;
            if (l.a(cVar.d(), str)) {
                GestureHandler<?> gestureHandlerC = cVar.c(getReactApplicationContext());
                gestureHandlerC.A0(i2);
                gestureHandlerC.x0(this.eventListener);
                this.registry.j(gestureHandlerC);
                this.interactionManager.e(gestureHandlerC, readableMap);
                cVar.b(gestureHandlerC, readableMap);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException(l.l("Invalid handler name ", str));
    }

    @ReactMethod
    public final void dropGestureHandler(int i2) {
        this.interactionManager.g(i2);
        this.registry.f(i2);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return g0.f(kotlin.o.a("State", g0.f(kotlin.o.a("UNDETERMINED", 0), kotlin.o.a("BEGAN", 2), kotlin.o.a("ACTIVE", 4), kotlin.o.a("CANCELLED", 3), kotlin.o.a("FAILED", 1), kotlin.o.a("END", 5))), kotlin.o.a("Direction", g0.f(kotlin.o.a("RIGHT", 1), kotlin.o.a("LEFT", 2), kotlin.o.a("UP", 4), kotlin.o.a("DOWN", 8))));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    public final com.swmansion.gesturehandler.react.g getRegistry() {
        return this.registry;
    }

    @ReactMethod
    public final void handleClearJSResponder() {
    }

    @ReactMethod
    public final void handleSetJSResponder(int i2, boolean z) {
        com.swmansion.gesturehandler.react.h hVarFindRootHelperForViewAncestor = findRootHelperForViewAncestor(i2);
        if (hVarFindRootHelperForViewAncestor == null) {
            return;
        }
        hVarFindRootHelperForViewAncestor.d(i2, z);
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public final boolean install() {
        try {
            SoLoader.j("rngesturehandler_modules");
            decorateRuntime(getReactApplicationContext().getJavaScriptContextHolder().get());
            return true;
        } catch (Exception unused) {
            Log.w("[RNGestureHandler]", "Could not install JSI bindings.");
            return false;
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        this.registry.e();
        this.interactionManager.h();
        synchronized (this.roots) {
            while (!this.roots.isEmpty()) {
                int size = this.roots.size();
                this.roots.get(0).h();
                if (this.roots.size() >= size) {
                    throw new IllegalStateException("Expected root helper to get unregistered while tearing down");
                }
            }
            kotlin.q qVar = kotlin.q.a;
        }
        super.onCatalystInstanceDestroy();
    }

    public final void registerRootHelper(com.swmansion.gesturehandler.react.h hVar) {
        l.e(hVar, "root");
        synchronized (this.roots) {
            if (this.roots.contains(hVar)) {
                throw new IllegalStateException("Root helper" + hVar + " already registered");
            }
            this.roots.add(hVar);
        }
    }

    public void setGestureHandlerState(int i2, int i3) {
        GestureHandler<?> gestureHandlerG = this.registry.g(i2);
        if (gestureHandlerG == null) {
            return;
        }
        if (i3 == 1) {
            gestureHandlerG.B();
            return;
        }
        if (i3 == 2) {
            gestureHandlerG.n();
            return;
        }
        if (i3 == 3) {
            gestureHandlerG.o();
        } else if (i3 == 4) {
            gestureHandlerG.j(true);
        } else {
            if (i3 != 5) {
                return;
            }
            gestureHandlerG.z();
        }
    }

    public final void unregisterRootHelper(com.swmansion.gesturehandler.react.h hVar) {
        l.e(hVar, "root");
        synchronized (this.roots) {
            this.roots.remove(hVar);
        }
    }

    @ReactMethod
    public final <T extends GestureHandler<T>> void updateGestureHandler(int i2, ReadableMap readableMap) {
        c<T> cVarFindFactoryForHandler;
        l.e(readableMap, PaymentConstants.Category.CONFIG);
        GestureHandler<?> gestureHandlerG = this.registry.g(i2);
        if (gestureHandlerG == null || (cVarFindFactoryForHandler = findFactoryForHandler(gestureHandlerG)) == null) {
            return;
        }
        this.interactionManager.g(i2);
        this.interactionManager.e(gestureHandlerG, readableMap);
        cVarFindFactoryForHandler.b(gestureHandlerG, readableMap);
    }
}
