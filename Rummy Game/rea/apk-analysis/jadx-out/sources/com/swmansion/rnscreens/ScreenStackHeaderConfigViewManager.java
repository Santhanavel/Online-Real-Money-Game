package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.a0.t;
import com.facebook.react.a0.u;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.u0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;

/* JADX INFO: compiled from: ScreenStackHeaderConfigViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<l> implements u<l> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final u0<l> mDelegate = new t(this);

    /* JADX INFO: compiled from: ScreenStackHeaderConfigViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    private final void logNotAvailable(String str) {
        Log.w("RN SCREENS", str + " prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<l> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("onAttached", com.facebook.react.common.c.d("registrationName", "onAttached"));
        bVarA.b("onDetached", com.facebook.react.common.c.d("registrationName", "onDetached"));
        return bVarA.a();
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
    public void addView(l lVar, View view, int i) {
        kotlin.u.d.l.e(lVar, "parent");
        kotlin.u.d.l.e(view, "child");
        if (!(view instanceof ScreenStackHeaderSubview)) {
            throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
        }
        lVar.b((ScreenStackHeaderSubview) view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public l createViewInstance(g0 g0Var) {
        kotlin.u.d.l.e(g0Var, "reactContext");
        return new l(g0Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(l lVar, int i) {
        kotlin.u.d.l.e(lVar, "parent");
        return lVar.d(i);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(l lVar) {
        kotlin.u.d.l.e(lVar, "parent");
        return lVar.getConfigSubviewsCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(l lVar) {
        kotlin.u.d.l.e(lVar, "parent");
        super.onAfterUpdateTransaction(lVar);
        lVar.f();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(l lVar) {
        kotlin.u.d.l.e(lVar, "view");
        lVar.c();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeAllViews(l lVar) {
        kotlin.u.d.l.e(lVar, "parent");
        lVar.g();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(l lVar, int i) {
        kotlin.u.d.l.e(lVar, "parent");
        lVar.h(i);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "backButtonInCustomView")
    public void setBackButtonInCustomView(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setBackButtonInCustomView(z);
    }

    @Override // com.facebook.react.a0.u
    public void setBackTitle(l lVar, String str) {
        logNotAvailable("backTitle");
    }

    @Override // com.facebook.react.a0.u
    public void setBackTitleFontFamily(l lVar, String str) {
        logNotAvailable("backTitleFontFamily");
    }

    @Override // com.facebook.react.a0.u
    public void setBackTitleFontSize(l lVar, int i) {
        logNotAvailable("backTitleFontSize");
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(l lVar, Integer num) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setBackgroundColor(num);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "color")
    public void setColor(l lVar, Integer num) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTintColor(num != null ? num.intValue() : 0);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "direction")
    public void setDirection(l lVar, String str) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setDirection(str);
    }

    @Override // com.facebook.react.a0.u
    public void setDisableBackButtonMenu(l lVar, boolean z) {
        logNotAvailable("disableBackButtonMenu");
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "hidden")
    public void setHidden(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setHidden(z);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "hideBackButton")
    public void setHideBackButton(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setHideBackButton(z);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "hideShadow")
    public void setHideShadow(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setHideShadow(z);
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitle(l lVar, boolean z) {
        logNotAvailable("largeTitle");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleBackgroundColor(l lVar, Integer num) {
        logNotAvailable("largeTitleBackgroundColor");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleColor(l lVar, Integer num) {
        logNotAvailable("largeTitleColor");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleFontFamily(l lVar, String str) {
        logNotAvailable("largeTitleFontFamily");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleFontSize(l lVar, int i) {
        logNotAvailable("largeTitleFontSize");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleFontWeight(l lVar, String str) {
        logNotAvailable("largeTitleFontWeight");
    }

    @Override // com.facebook.react.a0.u
    public void setLargeTitleHideShadow(l lVar, boolean z) {
        logNotAvailable("largeTitleHideShadow");
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "title")
    public void setTitle(l lVar, String str) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTitle(str);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "titleColor")
    public void setTitleColor(l lVar, Integer num) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        if (num != null) {
            lVar.setTitleColor(num.intValue());
        }
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "titleFontFamily")
    public void setTitleFontFamily(l lVar, String str) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTitleFontFamily(str);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "titleFontSize")
    public void setTitleFontSize(l lVar, int i) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTitleFontSize(i);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "titleFontWeight")
    public void setTitleFontWeight(l lVar, String str) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTitleFontWeight(str);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "topInsetEnabled")
    public void setTopInsetEnabled(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTopInsetEnabled(z);
    }

    @Override // com.facebook.react.a0.u
    @com.facebook.react.uimanager.b1.a(name = "translucent")
    public void setTranslucent(l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        lVar.setTranslucent(z);
    }
}
