package com.facebook.react.uimanager;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JSIModuleType;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.UIManager;

/* JADX INFO: compiled from: UIManagerHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class m0 {
    public static com.facebook.react.uimanager.events.d a(ReactContext reactContext, int i) {
        if (reactContext.isBridgeless()) {
            boolean z = reactContext instanceof g0;
            Object objB = reactContext;
            if (z) {
                objB = ((g0) reactContext).b();
            }
            return ((com.facebook.react.uimanager.events.g) objB).getEventDispatcher();
        }
        UIManager uIManagerG = g(reactContext, i, false);
        if (uIManagerG == null) {
            ReactSoftException.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Unable to find UIManager for UIManagerType " + i));
            return null;
        }
        com.facebook.react.uimanager.events.d dVar = (com.facebook.react.uimanager.events.d) uIManagerG.getEventDispatcher();
        if (dVar == null) {
            ReactSoftException.logSoftException("UIManagerHelper", new IllegalStateException("Cannot get EventDispatcher for UIManagerType " + i));
        }
        return dVar;
    }

    public static com.facebook.react.uimanager.events.d b(ReactContext reactContext, int i) {
        com.facebook.react.uimanager.events.d dVarA = a(reactContext, com.facebook.react.uimanager.c1.a.a(i));
        if (dVarA == null) {
            ReactSoftException.logSoftException("UIManagerHelper", new IllegalStateException("Cannot get EventDispatcher for reactTag " + i));
        }
        return dVarA;
    }

    public static ReactContext c(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (ReactContext) context;
    }

    public static int d(Context context) {
        if (context instanceof g0) {
            return ((g0) context).c();
        }
        return -1;
    }

    public static int e(View view) {
        int id = view.getId();
        if (com.facebook.react.uimanager.c1.a.a(id) == 1) {
            return -1;
        }
        Context context = view.getContext();
        if (!(context instanceof g0) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int iD = d(context);
        if (iD == -1) {
            ReactSoftException.logSoftException("UIManagerHelper", new IllegalStateException("Fabric View [" + id + "] does not have SurfaceId associated with it"));
        }
        return iD;
    }

    public static UIManager f(ReactContext reactContext, int i) {
        return g(reactContext, i, true);
    }

    private static UIManager g(ReactContext reactContext, int i, boolean z) {
        if (reactContext.isBridgeless()) {
            UIManager uIManager = (UIManager) reactContext.getJSIModule(JSIModuleType.UIManager);
            if (uIManager != null) {
                return uIManager;
            }
            ReactSoftException.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
            return null;
        }
        if (!reactContext.hasCatalystInstance()) {
            ReactSoftException.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain a CatalystInstance."));
            return null;
        }
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftException.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active CatalystInstance."));
            if (z) {
                return null;
            }
        }
        CatalystInstance catalystInstance = reactContext.getCatalystInstance();
        try {
            return i == 2 ? (UIManager) catalystInstance.getJSIModule(JSIModuleType.UIManager) : (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        } catch (IllegalArgumentException unused) {
            ReactSoftException.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager for UIManagerType: " + i));
            return (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        }
    }

    public static UIManager h(ReactContext reactContext, int i) {
        return f(reactContext, com.facebook.react.uimanager.c1.a.a(i));
    }
}
