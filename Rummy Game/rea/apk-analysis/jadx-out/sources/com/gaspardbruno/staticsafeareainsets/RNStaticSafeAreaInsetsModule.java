package com.gaspardbruno.staticsafeareainsets;

import android.os.Build;
import android.view.WindowInsets;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.o;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RNStaticSafeAreaInsetsModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;

    public RNStaticSafeAreaInsetsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    private Map<String, Object> _getSafeAreaInsets() {
        HashMap map = new HashMap();
        if (getCurrentActivity() == null || Build.VERSION.SDK_INT < 23) {
            map.put("safeAreaInsetsTop", 0);
            map.put("safeAreaInsetsBottom", 0);
            map.put("safeAreaInsetsLeft", 0);
            map.put("safeAreaInsetsRight", 0);
        } else {
            WindowInsets rootWindowInsets = getCurrentActivity().getWindow().getDecorView().getRootWindowInsets();
            map.put("safeAreaInsetsTop", Float.valueOf(o.a(rootWindowInsets.getSystemWindowInsetTop())));
            map.put("safeAreaInsetsBottom", Float.valueOf(o.a(rootWindowInsets.getSystemWindowInsetBottom())));
            map.put("safeAreaInsetsLeft", Float.valueOf(o.a(rootWindowInsets.getSystemWindowInsetLeft())));
            map.put("safeAreaInsetsRight", Float.valueOf(o.a(rootWindowInsets.getSystemWindowInsetRight())));
        }
        return map;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return _getSafeAreaInsets();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNStaticSafeAreaInsets";
    }

    @ReactMethod
    public void getSafeAreaInsets(Callback callback) {
        Map<String, Object> map_getSafeAreaInsets = _getSafeAreaInsets();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("safeAreaInsetsTop", ((Float) map_getSafeAreaInsets.get("safeAreaInsetsTop")).intValue());
        writableNativeMap.putInt("safeAreaInsetsBottom", ((Float) map_getSafeAreaInsets.get("safeAreaInsetsBottom")).intValue());
        writableNativeMap.putInt("safeAreaInsetsLeft", ((Float) map_getSafeAreaInsets.get("safeAreaInsetsLeft")).intValue());
        writableNativeMap.putInt("safeAreaInsetsRight", ((Float) map_getSafeAreaInsets.get("safeAreaInsetsRight")).intValue());
        callback.invoke(writableNativeMap);
    }
}
