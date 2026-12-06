package com.swmansion.gesturehandler;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final DeviceEventManagerModule.RCTDeviceEventEmitter a(ReactContext reactContext) {
        kotlin.u.d.l.e(reactContext, "<this>");
        JavaScriptModule jSModule = reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.u.d.l.d(jSModule, "this.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    public static final UIManagerModule b(ReactContext reactContext) {
        kotlin.u.d.l.e(reactContext, "<this>");
        NativeModule nativeModule = reactContext.getNativeModule(UIManagerModule.class);
        kotlin.u.d.l.c(nativeModule);
        kotlin.u.d.l.d(nativeModule, "this.getNativeModule(UIManagerModule::class.java)!!");
        return (UIManagerModule) nativeModule;
    }
}
