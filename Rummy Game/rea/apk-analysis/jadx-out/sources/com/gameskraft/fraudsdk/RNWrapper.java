package com.gameskraft.fraudsdk;

import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class RNWrapper extends ReactContextBaseJavaModule {
    private final ReactApplicationContext appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNWrapper(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        l.e(reactApplicationContext, PaymentConstants.LogCategory.CONTEXT);
        this.appContext = reactApplicationContext;
    }

    private final String getFDdataStr() {
        FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.appContext);
        return fraudDetectionBootup.convertFDdataToJSONstring(fraudDetectionBootup.getDataFromLocalStorage());
    }

    public static /* synthetic */ void start$default(RNWrapper rNWrapper, String str, String str2, String str3, Boolean bool, Promise promise, int i, Object obj) {
        if ((i & 1) != 0) {
            str = FraudDetectionBootupKt.getSESSION_ID_NOT_SET();
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = FraudDetectionBootupKt.getSESSION_ID_NOT_SET();
        }
        rNWrapper.start(str4, str2, str3, bool, promise);
    }

    @ReactMethod
    public final void get(Promise promise) {
        l.e(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        promise.resolve(getFDdataStr());
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNFDsdk";
    }

    @ReactMethod
    public final void start(String str, String str2, String str3, Boolean bool, Promise promise) {
        l.e(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.appContext);
        if (str3 == null) {
            System.out.println((Object) "FSDK !Important: please set the build environment variable");
            System.out.println((Object) "FSDK : sdk started in prod mode");
        }
        if (bool == null) {
            System.out.println((Object) "FSDK !Important: please set the print_logs variable");
            System.out.println((Object) "FSDK : print_logs disabled");
        }
        fraudDetectionBootup.start(str, str2, (l.a(str3, ENVIRONMENT_MODE.dev.toString()) ? ENVIRONMENT_MODE.dev : ENVIRONMENT_MODE.prod).toString(), l.a(bool, Boolean.TRUE));
        promise.resolve(getFDdataStr());
    }

    @ReactMethod
    public final void startWithSessionId(String str, String str2, Boolean bool, Promise promise) {
        l.e(str, "appSessionId");
        l.e(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        start(FraudDetectionBootupKt.getSESSION_ID_NOT_SET(), str, str2, bool, promise);
    }

    @ReactMethod
    public final void startWithUserId(String str, String str2, Boolean bool, Promise promise) {
        l.e(str, "userId");
        l.e(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        start(str, FraudDetectionBootupKt.getSESSION_ID_NOT_SET(), str2, bool, promise);
    }
}
