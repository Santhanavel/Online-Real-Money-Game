package com.swmansion.gesturehandler.react;

import com.facebook.react.a0.q;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.u0;
import java.util.Map;
import kotlin.collections.g0;
import kotlin.o;
import kotlin.u.d.l;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<com.swmansion.gesturehandler.react.RNGestureHandlerRootView>] */
/* JADX INFO: compiled from: RNGestureHandlerRootViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = RNGestureHandlerRootViewManager.REACT_CLASS)
public final class RNGestureHandlerRootViewManager extends ViewGroupManager<RNGestureHandlerRootView> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNGestureHandlerRootView";
    private final u0<RNGestureHandlerRootView> mDelegate = new q(this);

    /* JADX INFO: compiled from: RNGestureHandlerRootViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<RNGestureHandlerRootView> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return g0.g(o.a("onGestureHandlerEvent", g0.g(o.a("registrationName", "onGestureHandlerEvent"))), o.a("onGestureHandlerStateChange", g0.g(o.a("registrationName", "onGestureHandlerStateChange"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public RNGestureHandlerRootView createViewInstance(com.facebook.react.uimanager.g0 g0Var) {
        l.e(g0Var, "reactContext");
        return new RNGestureHandlerRootView(g0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(RNGestureHandlerRootView rNGestureHandlerRootView) {
        l.e(rNGestureHandlerRootView, "view");
        rNGestureHandlerRootView.a();
    }
}
