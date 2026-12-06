package com.facebook.react.a0;

import android.view.View;

/* JADX INFO: compiled from: RNSScreenManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface s<T extends View> {
    void setActivityState(T t2, int i);

    void setGestureEnabled(T t2, boolean z);

    void setNativeBackButtonDismissalEnabled(T t2, boolean z);

    void setNavigationBarColor(T t2, Integer num);

    void setNavigationBarHidden(T t2, boolean z);

    void setReplaceAnimation(T t2, String str);

    void setScreenOrientation(T t2, String str);

    void setStackAnimation(T t2, String str);

    void setStackPresentation(T t2, String str);

    void setStatusBarAnimation(T t2, String str);

    void setStatusBarColor(T t2, Integer num);

    void setStatusBarHidden(T t2, boolean z);

    void setStatusBarStyle(T t2, String str);

    void setStatusBarTranslucent(T t2, boolean z);
}
