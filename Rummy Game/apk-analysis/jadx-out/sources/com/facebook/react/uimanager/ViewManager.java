package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.w;
import com.facebook.yoga.YogaMeasureMode;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewManager<T extends View, C extends w> extends BaseJavaModule {
    protected void addEventEmitters(g0 g0Var, T t2) {
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public T createView(int i, g0 g0Var, y yVar, f0 f0Var, com.facebook.react.z.a aVar) {
        T t2 = (T) createViewInstance(i, g0Var, yVar, f0Var);
        if (t2 instanceof com.facebook.react.z.d) {
            ((com.facebook.react.z.d) t2).setOnInterceptTouchEventListener(aVar);
        }
        return t2;
    }

    protected T createViewInstance(int i, g0 g0Var, y yVar, f0 f0Var) {
        Object objUpdateState;
        T t2 = (T) createViewInstance(g0Var);
        t2.setId(i);
        addEventEmitters(g0Var, t2);
        if (yVar != null) {
            updateProperties(t2, yVar);
        }
        if (f0Var != null && (objUpdateState = updateState(t2, yVar, f0Var)) != null) {
            updateExtraData(t2, objUpdateState);
        }
        return t2;
    }

    protected abstract T createViewInstance(g0 g0Var);

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    protected u0<T> getDelegate() {
        return null;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        return v0.e(getClass(), getShadowNodeClass());
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, YogaMeasureMode yogaMeasureMode, float f3, YogaMeasureMode yogaMeasureMode2, float[] fArr) {
        return 0L;
    }

    protected void onAfterUpdateTransaction(T t2) {
    }

    public void onDropViewInstance(T t2) {
    }

    @Deprecated
    public void receiveCommand(T t2, int i, ReadableArray readableArray) {
    }

    public void receiveCommand(T t2, String str, ReadableArray readableArray) {
    }

    public void setPadding(T t2, int i, int i2, int i3, int i4) {
    }

    public abstract void updateExtraData(T t2, Object obj);

    public void updateProperties(T t2, y yVar) {
        u0<T> delegate;
        if (!com.facebook.react.v.a.c || (delegate = getDelegate()) == null) {
            v0.g(this, t2, yVar);
        } else {
            v0.h(delegate, t2, yVar);
        }
        onAfterUpdateTransaction(t2);
    }

    public Object updateState(T t2, y yVar, f0 f0Var) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }
}
