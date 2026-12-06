package com.swmansion.gesturehandler;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: ReactContextExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final void a(ReactContext reactContext, com.facebook.react.uimanager.events.c<?> cVar) throws Exception {
        kotlin.u.d.l.e(reactContext, "<this>");
        kotlin.u.d.l.e(cVar, "event");
        try {
            NativeModule nativeModule = reactContext.getNativeModule(UIManagerModule.class);
            kotlin.u.d.l.c(nativeModule);
            ((UIManagerModule) nativeModule).getEventDispatcher().c(cVar);
        } catch (NullPointerException e2) {
            throw new Exception("Couldn't get an instance of UIManagerModule. Gesture Handler is unable to send an event.", e2);
        }
    }
}
