package me.furtado.smsretriever;

import android.app.Activity;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes4.dex */
final class RNSmsRetrieverModule extends ReactContextBaseJavaModule {
    private final b mPhoneNumberHelper;
    private final d mSmsHelper;

    class a implements b.c {
        final /* synthetic */ ReactApplicationContext a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActivityEventListener f6543b;

        a(RNSmsRetrieverModule rNSmsRetrieverModule, ReactApplicationContext reactApplicationContext, ActivityEventListener activityEventListener) {
            this.a = reactApplicationContext;
            this.f6543b = activityEventListener;
        }

        @Override // me.furtado.smsretriever.b.c
        public void a() {
            this.a.removeActivityEventListener(this.f6543b);
        }
    }

    RNSmsRetrieverModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mPhoneNumberHelper = new b();
        this.mSmsHelper = new d(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSmsRetrieverModule";
    }

    @ReactMethod
    public void requestPhoneNumber(Promise promise) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        Activity currentActivity = getCurrentActivity();
        ActivityEventListener activityEventListenerE = this.mPhoneNumberHelper.e();
        reactApplicationContext.addActivityEventListener(activityEventListenerE);
        this.mPhoneNumberHelper.j(new a(this, reactApplicationContext, activityEventListenerE));
        this.mPhoneNumberHelper.i(reactApplicationContext, currentActivity, promise);
    }

    @ReactMethod
    public void startSmsRetriever(Promise promise) {
        this.mSmsHelper.g(promise);
    }
}
