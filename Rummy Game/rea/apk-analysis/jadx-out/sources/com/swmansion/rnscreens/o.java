package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.j0;

/* JADX INFO: compiled from: ScreensShadowNode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends com.facebook.react.uimanager.i {
    private ReactContext a;

    /* JADX INFO: compiled from: ScreensShadowNode.kt */
    static final class a implements j0 {
        a() {
        }

        @Override // com.facebook.react.uimanager.j0
        public final void a(com.facebook.react.uimanager.l lVar) {
            kotlin.u.d.l.e(lVar, "nativeViewHierarchyManager");
            View viewW = lVar.w(o.this.getReactTag());
            if (viewW instanceof f) {
                ((f) viewW).n();
            }
        }
    }

    public o(ReactContext reactContext) {
        kotlin.u.d.l.e(reactContext, "mContext");
        this.a = reactContext;
    }

    @Override // com.facebook.react.uimanager.x, com.facebook.react.uimanager.w
    public void onBeforeLayout(com.facebook.react.uimanager.m mVar) {
        kotlin.u.d.l.e(mVar, "nativeViewHierarchyOptimizer");
        super.onBeforeLayout(mVar);
        UIManagerModule uIManagerModule = (UIManagerModule) this.a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new a());
        }
    }
}
