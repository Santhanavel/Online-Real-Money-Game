package com.facebook.react.uimanager;

import com.facebook.react.uimanager.w;
import com.facebook.yoga.YogaDirection;

/* JADX INFO: compiled from: ReactShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public interface w<T extends w> {
    void addChildAt(T t2, int i);

    void addNativeChildAt(T t2, int i);

    void calculateLayout();

    void calculateLayout(float f, float f3);

    Iterable<? extends w> calculateLayoutOnChildren();

    void dirty();

    boolean dispatchUpdates(float f, float f3, r0 r0Var, m mVar);

    void dispose();

    T getChildAt(int i);

    int getChildCount();

    Integer getHeightMeasureSpec();

    float getLayoutHeight();

    T getLayoutParent();

    float getLayoutWidth();

    float getLayoutX();

    float getLayoutY();

    int getNativeChildCount();

    NativeKind getNativeKind();

    int getNativeOffsetForChild(T t2);

    T getNativeParent();

    T getParent();

    int getReactTag();

    int getRootTag();

    int getScreenHeight();

    int getScreenWidth();

    int getScreenX();

    int getScreenY();

    com.facebook.yoga.l getStyleHeight();

    com.facebook.yoga.l getStyleWidth();

    g0 getThemedContext();

    String getViewClass();

    Integer getWidthMeasureSpec();

    boolean hasUpdates();

    int indexOf(T t2);

    int indexOfNativeChild(T t2);

    boolean isDescendantOf(T t2);

    boolean isLayoutOnly();

    boolean isVirtual();

    void markUpdateSeen();

    void onBeforeLayout(m mVar);

    void removeAllNativeChildren();

    void removeAndDisposeAllChildren();

    T removeChildAt(int i);

    T removeNativeChildAt(int i);

    void setIsLayoutOnly(boolean z);

    void setLayoutDirection(YogaDirection yogaDirection);

    void setLayoutParent(T t2);

    void setLocalData(Object obj);

    void setMeasureSpecs(int i, int i2);

    void setReactTag(int i);

    void setRootTag(int i);

    void setStyleHeight(float f);

    void setStyleWidth(float f);

    void setThemedContext(g0 g0Var);

    void setViewClassName(String str);

    boolean shouldNotifyOnLayout();

    void updateProperties(y yVar);
}
