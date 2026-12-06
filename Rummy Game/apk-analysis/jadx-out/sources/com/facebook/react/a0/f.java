package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: AndroidDropdownPickerManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f<T extends View> {
    void setColor(T t2, Integer num);

    void setEnabled(T t2, boolean z);

    void setItems(T t2, ReadableArray readableArray);

    void setPrompt(T t2, String str);

    void setSelected(T t2, int i);
}
