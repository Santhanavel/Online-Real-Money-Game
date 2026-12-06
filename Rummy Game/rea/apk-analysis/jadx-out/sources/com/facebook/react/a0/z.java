package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SliderManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface z<T extends View> {
    void setDisabled(T t2, boolean z);

    void setEnabled(T t2, boolean z);

    void setMaximumTrackImage(T t2, ReadableMap readableMap);

    void setMaximumTrackTintColor(T t2, Integer num);

    void setMaximumValue(T t2, double d);

    void setMinimumTrackImage(T t2, ReadableMap readableMap);

    void setMinimumTrackTintColor(T t2, Integer num);

    void setMinimumValue(T t2, double d);

    void setStep(T t2, double d);

    void setTestID(T t2, String str);

    void setThumbImage(T t2, ReadableMap readableMap);

    void setThumbTintColor(T t2, Integer num);

    void setTrackImage(T t2, ReadableMap readableMap);

    void setValue(T t2, double d);
}
