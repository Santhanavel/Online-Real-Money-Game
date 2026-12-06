package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.g0;
import com.facebook.react.views.view.ReactViewManager;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes3.dex */
public class SafeAreaViewManager extends ReactViewManager {
    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCSafeAreaView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends com.facebook.react.uimanager.i> getShadowNodeClass() {
        return h.class;
    }

    @com.facebook.react.uimanager.b1.a(name = "edges")
    public void setEdges(f fVar, ReadableArray readableArray) {
        EnumSet<SafeAreaViewEdges> enumSetNoneOf = EnumSet.noneOf(SafeAreaViewEdges.class);
        if (readableArray != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                String string = readableArray.getString(i);
                if ("top".equals(string)) {
                    enumSetNoneOf.add(SafeAreaViewEdges.TOP);
                } else if ("right".equals(string)) {
                    enumSetNoneOf.add(SafeAreaViewEdges.RIGHT);
                } else if ("bottom".equals(string)) {
                    enumSetNoneOf.add(SafeAreaViewEdges.BOTTOM);
                } else if ("left".equals(string)) {
                    enumSetNoneOf.add(SafeAreaViewEdges.LEFT);
                }
            }
        }
        fVar.setEdges(enumSetNoneOf);
    }

    @com.facebook.react.uimanager.b1.a(name = "mode")
    public void setMode(f fVar, String str) {
        if ("padding".equals(str)) {
            fVar.setMode(SafeAreaViewMode.PADDING);
        } else if ("margin".equals(str)) {
            fVar.setMode(SafeAreaViewMode.MARGIN);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public h createShadowNodeInstance() {
        return new h();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public f createViewInstance(g0 g0Var) {
        return new f(g0Var);
    }
}
