package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: BaseViewManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface b<T extends View> {
    void setAccessibilityActions(T t2, ReadableArray readableArray);

    void setAccessibilityHint(T t2, String str);

    void setAccessibilityLabel(T t2, String str);

    void setAccessibilityLiveRegion(T t2, String str);

    void setAccessibilityRole(T t2, String str);

    void setBackgroundColor(T t2, int i);

    void setBorderBottomLeftRadius(T t2, float f);

    void setBorderBottomRightRadius(T t2, float f);

    void setBorderRadius(T t2, float f);

    void setBorderTopLeftRadius(T t2, float f);

    void setBorderTopRightRadius(T t2, float f);

    void setElevation(T t2, float f);

    void setImportantForAccessibility(T t2, String str);

    void setNativeId(T t2, String str);

    void setOpacity(T t2, float f);

    void setRenderToHardwareTexture(T t2, boolean z);

    void setRotation(T t2, float f);

    void setScaleX(T t2, float f);

    void setScaleY(T t2, float f);

    void setShadowColor(T t2, int i);

    void setTestId(T t2, String str);

    void setTransform(T t2, ReadableArray readableArray);

    void setTranslateX(T t2, float f);

    void setTranslateY(T t2, float f);

    void setViewState(T t2, ReadableMap readableMap);

    void setZIndex(T t2, float f);
}
