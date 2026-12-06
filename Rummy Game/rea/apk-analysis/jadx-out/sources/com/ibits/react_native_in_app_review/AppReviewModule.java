package com.ibits.react_native_in_app_review;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.google.android.gms.common.e;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.tasks.d;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class AppReviewModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    private final ReactApplicationContext mContext;
    private Promise pendingInAppCommentPromise;
    private Promise pendingPromise;

    public AppReviewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private boolean isGooglePlayServicesAvailable() {
        return e.r().i(this.mContext) == 0;
    }

    private void rejectPromise(String str, Error error) {
        Promise promise = this.pendingPromise;
        if (promise != null) {
            promise.reject(str, error);
            this.pendingPromise = null;
        }
    }

    private void rejectPromiseHMS(String str, Error error) {
        Promise promise = this.pendingInAppCommentPromise;
        if (promise != null) {
            promise.reject(str, error);
            this.pendingInAppCommentPromise = null;
        }
    }

    private void resolvePromise(boolean z) {
        Promise promise = this.pendingPromise;
        if (promise != null) {
            promise.resolve(Boolean.valueOf(z));
            this.pendingPromise = null;
        }
    }

    private void resolvePromiseHMS(int i) {
        Promise promise = this.pendingInAppCommentPromise;
        if (promise != null) {
            promise.resolve(Integer.valueOf(i));
        }
    }

    public /* synthetic */ void a(d dVar) {
        resolvePromise(dVar.g());
    }

    public /* synthetic */ void b(com.google.android.play.core.review.a aVar, d dVar) {
        if (!dVar.g()) {
            rejectPromise("23", new Error(((Exception) Objects.requireNonNull(dVar.d())).getMessage()));
            return;
        }
        ReviewInfo reviewInfo = (ReviewInfo) dVar.e();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            rejectPromise("24", new Error("ACTIVITY_DOESN'T_EXIST"));
        } else {
            aVar.a(currentActivity, reviewInfo).a(new com.google.android.play.core.tasks.a() { // from class: com.ibits.react_native_in_app_review.b
                @Override // com.google.android.play.core.tasks.a
                public final void a(d dVar2) {
                    this.a.a(dVar2);
                }
            });
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "InAppReviewModule";
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (i == 1001) {
            if (i2 == 101) {
                Log.e("huawei_errorrr1 Ensure that your app has been correctly released on AppGallery", isGooglePlayServicesAvailable() + "");
                rejectPromiseHMS("101", new Error("Ensure that your app has been correctly released on AppGallery"));
                return;
            }
            if (i2 == 0) {
                Log.e("huawei_errorrr1 in app comment Unknown error.", "Unknown error");
                rejectPromiseHMS("0", new Error("in app comment Unknown error"));
                return;
            }
            if (i2 == 102) {
                Log.e("huawei_errorrr1 rating submitted", "rating done");
                resolvePromiseHMS(102);
                return;
            }
            if (i2 == 103) {
                Log.e("huawei_errorrr1 Comment submitted", "rating done");
                resolvePromiseHMS(103);
                return;
            }
            if (i2 == 104) {
                rejectPromiseHMS("104", new Error("check the HUAWEI ID sign-in status"));
                Log.e("huawei_errorrr1 check the HUAWEI ID sign-in status", "");
                return;
            }
            if (i2 == 105) {
                rejectPromiseHMS("105", new Error("The user does not meet the conditions for displaying the comment pop-up"));
                Log.e("huawei_errorrr1 The user does not meet the conditions for displaying the comment pop-up", "");
                return;
            }
            if (i2 == 106) {
                rejectPromiseHMS("106", new Error("The commenting function is disabled"));
                Log.e(" huawei_errorrr1 The commenting function is disabled", "disabled");
            } else if (i2 == 107) {
                rejectPromiseHMS("107", new Error("The in-app commenting service is not supported. (Apps released in the Chinese mainland do not support this service.)"));
                Log.e("huawei_errorrr1 The in-app commenting service is not supported. (Apps released in the Chinese mainland do not support this service.)", "in-app commenting service is not supported");
            } else if (i2 == 108) {
                rejectPromiseHMS("108", new Error("The user canceled the comment"));
                Log.e("huawei_errorrr1 The user canceled the comment.", "user canceled");
            }
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    @ReactMethod
    public void show(Promise promise) {
        this.pendingPromise = promise;
        if (Build.VERSION.SDK_INT < 21) {
            rejectPromise("21", new Error("ERROR_DEVICE_VERSION"));
            return;
        }
        if (!isGooglePlayServicesAvailable()) {
            Log.e("isGooglePlaySerAvail._NOTTTT", isGooglePlayServicesAvailable() + "");
            return;
        }
        Log.e("isGooglePlaySerAvail.", isGooglePlayServicesAvailable() + "");
        final com.google.android.play.core.review.a aVarA = com.google.android.play.core.review.b.a(this.mContext);
        aVarA.b().a(new com.google.android.play.core.tasks.a() { // from class: com.ibits.react_native_in_app_review.a
            @Override // com.google.android.play.core.tasks.a
            public final void a(d dVar) {
                this.a.b(aVarA, dVar);
            }
        });
    }

    @ReactMethod
    public void showInAppCommentHMS(Promise promise) {
        this.pendingInAppCommentPromise = promise;
        Activity currentActivity = getCurrentActivity();
        Intent intent = new Intent("com.huawei.appmarket.intent.action.guidecomment");
        intent.setPackage("com.huawei.appmarket");
        if (currentActivity != null) {
            currentActivity.startActivityForResult(intent, RNCWebViewManager.COMMAND_CLEAR_CACHE);
        } else {
            rejectPromiseHMS("24", new Error("ACTIVITY_DOESN'T_EXIST"));
        }
    }
}
