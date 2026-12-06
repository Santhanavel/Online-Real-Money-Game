package com.facebook.react.uimanager;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewGroupManager<T extends ViewGroup> extends BaseViewManager<T, i> implements g {
    private static WeakHashMap<View, Integer> mZIndexHash = new WeakHashMap<>();

    public static Integer getViewZIndex(View view) {
        return mZIndexHash.get(view);
    }

    public static void setViewZIndex(View view, int i) {
        mZIndexHash.put(view, Integer.valueOf(i));
    }

    public void addView(T t2, View view, int i) {
        t2.addView(view, i);
    }

    public void addViews(T t2, List<View> list) {
        UiThreadUtil.assertOnUiThread();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            addView(t2, list.get(i), i);
        }
    }

    public View getChildAt(T t2, int i) {
        return t2.getChildAt(i);
    }

    public int getChildCount(T t2) {
        return t2.getChildCount();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends i> getShadowNodeClass() {
        return i.class;
    }

    @Override // com.facebook.react.uimanager.g
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    public void removeAllViews(T t2) {
        UiThreadUtil.assertOnUiThread();
        for (int childCount = getChildCount(t2) - 1; childCount >= 0; childCount--) {
            removeViewAt(t2, childCount);
        }
    }

    public void removeView(T t2, View view) {
        UiThreadUtil.assertOnUiThread();
        for (int i = 0; i < getChildCount(t2); i++) {
            if (getChildAt(t2, i) == view) {
                removeViewAt(t2, i);
                return;
            }
        }
    }

    public void removeViewAt(T t2, int i) {
        UiThreadUtil.assertOnUiThread();
        t2.removeViewAt(i);
    }

    public boolean shouldPromoteGrandchildren() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(T t2, Object obj) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public i createShadowNodeInstance() {
        return new i();
    }
}
