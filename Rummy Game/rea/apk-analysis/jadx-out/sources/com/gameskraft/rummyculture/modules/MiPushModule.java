package com.gameskraft.rummyculture.modules;

import android.os.Handler;
import android.util.Log;
import com.clevertap.android.sdk.CleverTapAPI;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushClient;

/* JADX INFO: loaded from: classes2.dex */
public class MiPushModule extends ReactContextBaseJavaModule {
    private static String TAG = "MiPushModule";
    private Handler handler;
    private ReactContext reactContext;
    private Runnable runnable;

    public MiPushModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "MiPushModule";
    }

    @ReactMethod
    public void register() {
        try {
            MiPushClient.registerPush(this.reactContext, BuildConfig.CLEVERTAP_XIAOMI_APP_ID, BuildConfig.CLEVERTAP_XIAOMI_APP_KEY);
            String regId = MiPushClient.getRegId(this.reactContext);
            CleverTapAPI cleverTapAPIT = CleverTapAPI.T(this.reactContext);
            if (cleverTapAPIT == null || regId == null) {
                Log.e(TAG, "clevertap or xiaomiToken not available");
            } else {
                cleverTapAPIT.W0(regId, true);
            }
        } catch (Exception unused) {
            Log.e(TAG, "Exception in MiPushHelper");
        }
    }
}
