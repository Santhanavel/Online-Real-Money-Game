package com.rnimmersive;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;

/* JADX INFO: loaded from: classes3.dex */
public class RNImmersiveModule extends ReactContextBaseJavaModule {
    private static final String ERROR_NO_ACTIVITY = "E_NO_ACTIVITY";
    private static final String ERROR_NO_ACTIVITY_MESSAGE = "Tried to set immersive while not attached to an Activity";
    private static RNImmersiveModule SINGLETON = null;
    private static final int UI_FLAG_IMMERSIVE = 5894;
    private boolean _isImmersiveOn;
    private ReactContext _reactContext;

    class a implements Runnable {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f5180b;
        final /* synthetic */ Promise c;

        a(boolean z, Activity activity, Promise promise) {
            this.a = z;
            this.f5180b = activity;
            this.c = promise;
        }

        @Override // java.lang.Runnable
        @TargetApi(19)
        public void run() {
            RNImmersiveModule.this._isImmersiveOn = this.a;
            this.f5180b.getWindow().getDecorView().setSystemUiVisibility(this.a ? RNImmersiveModule.UI_FLAG_IMMERSIVE : 0);
            this.c.resolve(null);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5181b;

        b(RNImmersiveModule rNImmersiveModule, Activity activity, Promise promise) {
            this.a = activity;
            this.f5181b = promise;
        }

        @Override // java.lang.Runnable
        @TargetApi(19)
        public void run() {
            boolean z = (this.a.getWindow().getDecorView().getSystemUiVisibility() & RNImmersiveModule.UI_FLAG_IMMERSIVE) != 0;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("isImmersiveOn", z);
            this.f5181b.resolve(writableMapCreateMap);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Activity a;

        class a implements View.OnSystemUiVisibilityChangeListener {
            a() {
            }

            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (((i & RNImmersiveModule.UI_FLAG_IMMERSIVE) != 0) != RNImmersiveModule.this._isImmersiveOn) {
                    RNImmersiveModule.this.emitImmersiveStateChangeEvent();
                }
            }
        }

        c(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        @TargetApi(19)
        public void run() {
            this.a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a());
        }
    }

    public RNImmersiveModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this._reactContext = null;
        this._isImmersiveOn = false;
        this._reactContext = reactApplicationContext;
        SINGLETON = this;
    }

    private void _addImmersiveListener() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null && Build.VERSION.SDK_INT >= 19) {
            UiThreadUtil.runOnUiThread(new c(currentActivity));
        }
    }

    private void _getImmersive(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.reject(ERROR_NO_ACTIVITY, ERROR_NO_ACTIVITY_MESSAGE);
        } else if (Build.VERSION.SDK_INT >= 19) {
            UiThreadUtil.runOnUiThread(new b(this, currentActivity, promise));
        }
    }

    private void _setImmersive(boolean z, Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.reject(ERROR_NO_ACTIVITY, ERROR_NO_ACTIVITY_MESSAGE);
        } else if (Build.VERSION.SDK_INT >= 19) {
            UiThreadUtil.runOnUiThread(new a(z, currentActivity, promise));
        }
    }

    public static RNImmersiveModule getInstance() {
        return SINGLETON;
    }

    @ReactMethod
    public void addImmersiveListener() {
        _addImmersiveListener();
    }

    public void emitImmersiveStateChangeEvent() {
        ReactContext reactContext = this._reactContext;
        if (reactContext == null || !reactContext.hasActiveCatalystInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this._reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("@@IMMERSIVE_STATE_CHANGED", null);
    }

    @ReactMethod
    public void getImmersive(Promise promise) {
        _getImmersive(promise);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNImmersive";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        this._reactContext = null;
        SINGLETON = null;
    }

    @ReactMethod
    public void setImmersive(boolean z, Promise promise) {
        _setImmersive(z, promise);
    }
}
