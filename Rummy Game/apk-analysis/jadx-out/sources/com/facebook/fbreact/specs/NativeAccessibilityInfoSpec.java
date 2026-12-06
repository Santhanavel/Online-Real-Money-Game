package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReactModuleWithSpec;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeAccessibilityInfoSpec extends ReactContextBaseJavaModule implements ReactModuleWithSpec, TurboModule {
    public NativeAccessibilityInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @a
    public abstract void announceForAccessibility(String str);

    @ReactMethod
    @a
    public void getRecommendedTimeoutMillis(double d, Callback callback) {
    }

    @ReactMethod
    @a
    public abstract void isReduceMotionEnabled(Callback callback);

    @ReactMethod
    @a
    public abstract void isTouchExplorationEnabled(Callback callback);

    @ReactMethod
    @a
    public abstract void setAccessibilityFocus(double d);
}
