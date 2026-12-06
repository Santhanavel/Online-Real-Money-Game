package com.dropShadow;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;

/* JADX INFO: loaded from: classes.dex */
public class DropShadowModule extends ViewGroupManager<com.dropShadow.b.a> {
    public com.dropShadow.c.a imageListener;

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "DropShadow";
    }

    @com.facebook.react.uimanager.b1.a(name = "shadowColor")
    public void setShadowColor(com.dropShadow.b.a aVar, Integer num) {
        aVar.setShadowColor(num);
    }

    @com.facebook.react.uimanager.b1.a(name = "shadowOffset")
    public void setShadowOffset(com.dropShadow.b.a aVar, ReadableMap readableMap) {
        aVar.setShadowOffset(readableMap);
    }

    @com.facebook.react.uimanager.b1.a(name = "shadowOpacity")
    public void setShadowOpacity(com.dropShadow.b.a aVar, Dynamic dynamic) {
        aVar.setShadowOpacity(dynamic);
    }

    @com.facebook.react.uimanager.b1.a(name = "shadowRadius")
    public void setShadowRadius(com.dropShadow.b.a aVar, Dynamic dynamic) {
        aVar.setShadowRadius(dynamic);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(com.dropShadow.b.a aVar, View view, int i) {
        this.imageListener.e(aVar, view);
        super.addView(aVar, view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public com.dropShadow.b.a createViewInstance(g0 g0Var) {
        com.dropShadow.b.a aVar = new com.dropShadow.b.a(g0Var);
        if (this.imageListener == null) {
            this.imageListener = new com.dropShadow.c.a(g0Var);
        }
        return aVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(com.dropShadow.b.a aVar) {
        this.imageListener.f();
    }
}
