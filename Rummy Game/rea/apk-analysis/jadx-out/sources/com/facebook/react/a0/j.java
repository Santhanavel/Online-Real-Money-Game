package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: AndroidSwipeRefreshLayoutManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface j<T extends View> {
    void setColors(T t2, ReadableArray readableArray);

    void setEnabled(T t2, boolean z);

    void setNativeRefreshing(T t2, boolean z);

    void setProgressBackgroundColor(T t2, Integer num);

    void setProgressViewOffset(T t2, float f);

    void setRefreshing(T t2, boolean z);

    void setSize(T t2, String str);
}
