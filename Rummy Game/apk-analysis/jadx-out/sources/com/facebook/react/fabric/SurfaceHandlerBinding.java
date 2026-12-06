package com.facebook.react.fabric;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.NativeMap;

/* JADX INFO: loaded from: classes2.dex */
public class SurfaceHandlerBinding {

    @p1.b.i.a.a
    private final HybridData mHybridData;

    static {
        b.a();
    }

    private native String getModuleNameNative();

    private native int getSurfaceIdNative();

    private static native HybridData initHybrid(int i, String str);

    private native boolean isRunningNative();

    private native void setDisplayModeNative(int i);

    private native void setLayoutConstraintsNative(float f, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2, float f8);

    private native void setPropsNative(NativeMap nativeMap);

    private native void setSurfaceIdNative(int i);

    private native void startNative();

    private native void stopNative();
}
