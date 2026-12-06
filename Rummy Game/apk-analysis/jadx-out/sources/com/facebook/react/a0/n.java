package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: ModalHostViewManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface n<T extends View> {
    void setAnimated(T t2, boolean z);

    void setAnimationType(T t2, String str);

    void setHardwareAccelerated(T t2, boolean z);

    void setIdentifier(T t2, int i);

    void setPresentationStyle(T t2, String str);

    void setStatusBarTranslucent(T t2, boolean z);

    void setSupportedOrientations(T t2, ReadableArray readableArray);

    void setTransparent(T t2, boolean z);
}
