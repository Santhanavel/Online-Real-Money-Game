package com.gameskraft.rummyculture;

import android.content.Context;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.IllegalViewOperationException;

/* JADX INFO: loaded from: classes2.dex */
public class RNSystemNavigation extends ReactContextBaseJavaModule {
    private Context context;

    RNSystemNavigation(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.context = reactApplicationContext;
    }

    private void setSystemUIFlags(final int i, final Promise promise) {
        try {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.gameskraft.rummyculture.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(promise, i);
                }
            });
            promise.resolve("true");
        } catch (IllegalViewOperationException e2) {
            e2.printStackTrace();
            promise.reject("Error: ", "false");
        }
    }

    public /* synthetic */ void a(Promise promise, int i) {
        if (getCurrentActivity() == null || getCurrentActivity().getWindow() == null || getCurrentActivity().getWindow().getDecorView() == null) {
            promise.reject("Error: ", "false");
        } else {
            getCurrentActivity().getWindow().getDecorView().setSystemUiVisibility(i);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSystemNavigation";
    }

    @ReactMethod
    public void navigationHide(Promise promise) {
        setSystemUIFlags(4610, promise);
    }

    @ReactMethod
    public void navigationShow(Promise promise) {
        setSystemUIFlags(0, promise);
    }
}
