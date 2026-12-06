package com.gameskraft.rummyculture;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes2.dex */
public class Utilities extends ReactContextBaseJavaModule {
    public final String TAG;
    private Context context;

    public Utilities(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.TAG = "rummyculture/Utilities";
        this.context = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "Utilities";
    }

    @ReactMethod
    public void onExitApp() {
        try {
            if (MainActivity.reactContext != null && MainActivity.reactContext.getCurrentActivity() != null) {
                MainActivity.reactContext.getCurrentActivity().finishAndRemoveTask();
                System.exit(0);
            } else if (getCurrentActivity() != null) {
                getCurrentActivity().finishAndRemoveTask();
                System.exit(0);
            } else if (MainActivity.mainActivityRef != null) {
                MainActivity.mainActivityRef.finishAndRemoveTask();
                System.exit(0);
            }
        } catch (Exception unused) {
            Log.d("rummyculture/Utilities", "Failed to kill app");
        }
    }
}
