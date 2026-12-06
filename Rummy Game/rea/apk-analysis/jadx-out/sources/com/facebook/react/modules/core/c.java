package com.facebook.react.modules.core;

import com.facebook.react.bridge.WritableArray;

/* JADX INFO: compiled from: JavaScriptTimerManager.java */
/* JADX INFO: loaded from: classes2.dex */
public interface c {
    void callIdleCallbacks(double d);

    void callTimers(WritableArray writableArray);

    void emitTimeDriftWarning(String str);
}
