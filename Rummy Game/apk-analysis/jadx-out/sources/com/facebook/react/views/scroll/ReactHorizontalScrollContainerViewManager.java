package com.facebook.react.views.scroll;

import com.facebook.react.uimanager.g0;
import com.facebook.react.views.view.ReactClippingViewManager;
import com.facebook.react.x.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a(name = ReactHorizontalScrollContainerViewManager.REACT_CLASS)
public class ReactHorizontalScrollContainerViewManager extends ReactClippingViewManager<ReactHorizontalScrollContainerView> {
    public static final String REACT_CLASS = "AndroidHorizontalScrollContentView";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactHorizontalScrollContainerView createViewInstance(g0 g0Var) {
        return new ReactHorizontalScrollContainerView(g0Var);
    }
}
