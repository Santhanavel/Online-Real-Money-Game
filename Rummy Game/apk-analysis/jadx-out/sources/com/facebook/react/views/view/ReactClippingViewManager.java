package com.facebook.react.views.view;

import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.b1.a;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ReactClippingViewManager<T extends ReactViewGroup> extends ViewGroupManager<T> {
    @a(name = "removeClippedSubviews")
    public void setRemoveClippedSubviews(T t2, boolean z) {
        UiThreadUtil.assertOnUiThread();
        t2.setRemoveClippedSubviews(z);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(T t2, View view, int i) {
        UiThreadUtil.assertOnUiThread();
        if (t2.getRemoveClippedSubviews()) {
            t2.addViewWithSubviewClippingEnabled(view, i);
        } else {
            t2.addView(view, i);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(T t2, int i) {
        return t2.getRemoveClippedSubviews() ? t2.getChildAtWithSubviewClippingEnabled(i) : t2.getChildAt(i);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(T t2) {
        return t2.getRemoveClippedSubviews() ? t2.getAllChildrenCount() : t2.getChildCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeAllViews(T t2) {
        UiThreadUtil.assertOnUiThread();
        if (t2.getRemoveClippedSubviews()) {
            t2.removeAllViewsWithSubviewClippingEnabled();
        } else {
            t2.removeAllViews();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(T t2, int i) {
        UiThreadUtil.assertOnUiThread();
        if (!t2.getRemoveClippedSubviews()) {
            t2.removeViewAt(i);
            return;
        }
        View childAt = getChildAt((ReactViewGroup) t2, i);
        if (childAt.getParent() != null) {
            t2.removeView(childAt);
        }
        t2.removeViewWithSubviewClippingEnabled(childAt);
    }
}
