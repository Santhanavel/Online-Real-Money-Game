package com.facebook.react.a0;

import android.view.View;

/* JADX INFO: compiled from: AndroidDrawerLayoutManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d<T extends View> {
    void closeDrawer(T t2);

    void openDrawer(T t2);

    void setDrawerBackgroundColor(T t2, Integer num);

    void setDrawerLockMode(T t2, String str);

    void setDrawerPosition(T t2, String str);

    void setDrawerWidth(T t2, Float f);

    void setKeyboardDismissMode(T t2, String str);

    void setStatusBarBackgroundColor(T t2, Integer num);
}
