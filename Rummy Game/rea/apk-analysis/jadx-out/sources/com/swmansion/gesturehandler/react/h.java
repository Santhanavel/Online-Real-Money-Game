package com.swmansion.gesturehandler.react;

import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.b0;
import com.swmansion.gesturehandler.GestureHandler;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final a g = new a(null);
    private final ReactContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.swmansion.gesturehandler.j f5249b;
    private final GestureHandler<?> c;
    private final ViewGroup d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5250e;
    private boolean f;

    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewGroup b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = viewGroup;
            while (parent != null && !(parent instanceof b0)) {
                parent = parent.getParent();
            }
            if (parent != null) {
                return (ViewGroup) parent;
            }
            throw new IllegalStateException(("View " + viewGroup + " has not been mounted under ReactRootView").toString());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    private final class b extends GestureHandler<b> {
        final /* synthetic */ h L;

        public b(h hVar) {
            l.e(hVar, "this$0");
            this.L = hVar;
        }

        @Override // com.swmansion.gesturehandler.GestureHandler
        protected void d0() {
            this.L.f5250e = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setAction(3);
            if (this.L.c() instanceof b0) {
                ((b0) this.L.c()).onChildStartedNativeGesture(motionEventObtain);
            }
        }

        @Override // com.swmansion.gesturehandler.GestureHandler
        protected void e0(MotionEvent motionEvent) {
            l.e(motionEvent, "event");
            if (N() == 0) {
                n();
                this.L.f5250e = false;
            }
            if (motionEvent.getActionMasked() == 1) {
                z();
            }
        }
    }

    public h(ReactContext reactContext, ViewGroup viewGroup) {
        l.e(reactContext, PaymentConstants.LogCategory.CONTEXT);
        l.e(viewGroup, "wrappedView");
        this.a = reactContext;
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        if (!(id >= 1)) {
            throw new IllegalStateException(l.l("Expect view tag to be set for ", viewGroup).toString());
        }
        NativeModule nativeModule = this.a.getNativeModule(RNGestureHandlerModule.class);
        l.c(nativeModule);
        l.d(nativeModule, "context.getNativeModule(RNGestureHandlerModule::class.java)!!");
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        g registry = rNGestureHandlerModule.getRegistry();
        ViewGroup viewGroupB = g.b(viewGroup);
        this.d = viewGroupB;
        Log.i("ReactNative", l.l("[GESTURE HANDLER] Initialize gesture handler for root view ", viewGroupB));
        com.swmansion.gesturehandler.j jVar = new com.swmansion.gesturehandler.j(viewGroup, registry, new k());
        jVar.z(0.1f);
        q qVar = q.a;
        this.f5249b = jVar;
        b bVar = new b(this);
        bVar.A0(-id);
        q qVar2 = q.a;
        this.c = bVar;
        registry.j(bVar);
        registry.b(this.c.O(), id, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(h hVar) {
        l.e(hVar, "this$0");
        hVar.i();
    }

    private final void i() {
        GestureHandler<?> gestureHandler = this.c;
        if (gestureHandler != null && gestureHandler.N() == 2) {
            gestureHandler.i();
            gestureHandler.z();
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        l.e(motionEvent, "ev");
        this.f = true;
        com.swmansion.gesturehandler.j jVar = this.f5249b;
        l.c(jVar);
        jVar.v(motionEvent);
        this.f = false;
        return this.f5250e;
    }

    public final ViewGroup c() {
        return this.d;
    }

    public final void d(int i, boolean z) {
        if (z) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.c
                @Override // java.lang.Runnable
                public final void run() {
                    h.e(this.a);
                }
            });
        }
    }

    public final void g(boolean z) {
        if (this.f5249b == null || this.f) {
            return;
        }
        i();
    }

    public final void h() {
        Log.i("ReactNative", l.l("[GESTURE HANDLER] Tearing down gesture handler registered for root view ", this.d));
        NativeModule nativeModule = this.a.getNativeModule(RNGestureHandlerModule.class);
        l.c(nativeModule);
        l.d(nativeModule, "context.getNativeModule(RNGestureHandlerModule::class.java)!!");
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        g registry = rNGestureHandlerModule.getRegistry();
        GestureHandler<?> gestureHandler = this.c;
        l.c(gestureHandler);
        registry.f(gestureHandler.O());
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
