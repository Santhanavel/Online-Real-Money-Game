package com.gameskraft.rummyculture;

import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.gameskraft.rummyculture.utils.SharedPreferenceUtil;
import com.xiaomi.clientreport.data.Config;

/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesManager extends ReactContextBaseJavaModule {
    private Context context;

    public SharedPreferencesManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.context = reactApplicationContext;
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public void addNewKey(String str, String str2) {
        SharedPreferenceUtil.addNewKey(getReactApplicationContext().getApplicationContext(), str, str2);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "SharedPreferencesManager";
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public String getValueForKey(String str) {
        return SharedPreferenceUtil.getValueForKey(getReactApplicationContext().getApplicationContext(), str);
    }

    @ReactMethod
    public void removeKey(String str) {
        SharedPreferenceUtil.removeKey(getReactApplicationContext().getApplicationContext(), str);
    }
}
