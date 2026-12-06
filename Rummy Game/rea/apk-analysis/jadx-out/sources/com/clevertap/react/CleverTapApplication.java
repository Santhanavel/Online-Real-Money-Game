package com.clevertap.react;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.clevertap.android.sdk.Application;
import com.clevertap.android.sdk.CleverTapAPI;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.i;
import com.facebook.react.k;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CleverTapApplication extends Application implements com.clevertap.android.sdk.pushnotification.a {

    class a implements Runnable {
        final /* synthetic */ HashMap a;

        /* JADX INFO: renamed from: com.clevertap.react.CleverTapApplication$a$a, reason: collision with other inner class name */
        class C0158a implements k.l {
            final /* synthetic */ k a;

            C0158a(k kVar) {
                this.a = kVar;
            }

            @Override // com.facebook.react.k.l
            public void onReactContextInitialized(ReactContext reactContext) {
                a aVar = a.this;
                CleverTapApplication.this.b("CleverTapPushNotificationClicked", b.a(aVar.a), reactContext);
                this.a.b0(this);
            }
        }

        a(HashMap map) {
            this.a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            k reactInstanceManager = ((i) CleverTapApplication.this.getApplicationContext()).getReactNativeHost().getReactInstanceManager();
            ReactContext reactContextY = reactInstanceManager.y();
            if (reactContextY != null) {
                CleverTapApplication.this.b("CleverTapPushNotificationClicked", b.a(this.a), reactContextY);
                return;
            }
            reactInstanceManager.m(new C0158a(reactInstanceManager));
            if (reactInstanceManager.C()) {
                return;
            }
            reactInstanceManager.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Object obj, ReactContext reactContext) {
        try {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, obj);
            Log.e("CleverTapApplication", "Sending event " + str);
        } catch (Throwable th) {
            Log.e("CleverTapApplication", th.getLocalizedMessage());
        }
    }

    @Override // com.clevertap.android.sdk.Application, android.app.Application
    public void onCreate() {
        super.onCreate();
        CleverTapAPI.T(this).i1(this);
    }

    @Override // com.clevertap.android.sdk.pushnotification.a
    public void onNotificationClickedPayloadReceived(HashMap<String, Object> map) {
        Log.e("CleverTapApplication", "onNotificationClickedPayloadReceived called");
        new Handler(Looper.getMainLooper()).post(new a(map));
    }
}
