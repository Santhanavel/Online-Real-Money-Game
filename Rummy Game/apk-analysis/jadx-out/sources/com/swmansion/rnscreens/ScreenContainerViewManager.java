package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: ScreenContainerViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = ScreenContainerViewManager.REACT_CLASS)
public final class ScreenContainerViewManager extends ViewGroupManager<f<?>> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreenContainer";

    /* JADX INFO: compiled from: ScreenContainerViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.g
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(f<?> fVar, View view, int i) {
        kotlin.u.d.l.e(fVar, "parent");
        kotlin.u.d.l.e(view, "child");
        if (!(view instanceof Screen)) {
            throw new IllegalArgumentException("Attempt attach child that is not of type RNScreens".toString());
        }
        fVar.c((Screen) view, i);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.uimanager.i createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(reactApplicationContext, PaymentConstants.LogCategory.CONTEXT);
        return new o(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public f<ScreenFragment> createViewInstance(g0 g0Var) {
        kotlin.u.d.l.e(g0Var, "reactContext");
        return new f<>(g0Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(f<?> fVar, int i) {
        kotlin.u.d.l.e(fVar, "parent");
        return fVar.h(i);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(f<?> fVar) {
        kotlin.u.d.l.e(fVar, "parent");
        return fVar.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeAllViews(f<?> fVar) {
        kotlin.u.d.l.e(fVar, "parent");
        fVar.p();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(f<?> fVar, int i) {
        kotlin.u.d.l.e(fVar, "parent");
        fVar.r(i);
    }
}
