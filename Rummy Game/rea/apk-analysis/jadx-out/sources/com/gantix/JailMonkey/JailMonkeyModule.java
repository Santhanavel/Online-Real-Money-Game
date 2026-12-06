package com.gantix.JailMonkey;

import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.gantix.JailMonkey.c.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class JailMonkeyModule extends ReactContextBaseJavaModule {
    ReactApplicationContext reactContext;

    public JailMonkeyModule(ReactApplicationContext reactApplicationContext, boolean z) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        HashMap map = new HashMap();
        map.put("isJailBroken", Boolean.valueOf(com.gantix.JailMonkey.f.d.a(reactApplicationContext)));
        map.put("hookDetected", Boolean.valueOf(a.c(reactApplicationContext)));
        map.put("canMockLocation", Boolean.valueOf(com.gantix.JailMonkey.e.a.a(reactApplicationContext)));
        map.put("isOnExternalStorage", Boolean.valueOf(com.gantix.JailMonkey.b.a.a(reactApplicationContext)));
        map.put("AdbEnabled", Boolean.valueOf(com.gantix.JailMonkey.a.a.a(reactApplicationContext)));
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "JailMonkey";
    }

    @ReactMethod
    public void isDebuggedMode(Promise promise) {
        boolean z = true;
        if (!Debug.isDebuggerConnected() && (this.reactContext.getApplicationContext().getApplicationInfo().flags & 2) == 0) {
            z = false;
        }
        promise.resolve(Boolean.valueOf(z));
    }

    @ReactMethod
    public void isDevelopmentSettingsMode(Promise promise) {
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 17 ? Settings.Global.getInt(this.reactContext.getContentResolver(), "development_settings_enabled", 0) != 1 : Settings.System.getInt(this.reactContext.getContentResolver(), "development_settings_enabled", 0) == 1) {
            z = false;
        }
        promise.resolve(Boolean.valueOf(z));
    }
}
