package com.clevertap.android.sdk.pushnotification.fcm;

import android.annotation.SuppressLint;
import android.content.Context;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.pushnotification.PushConstants;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"unused"})
public class FcmPushProvider implements com.clevertap.android.sdk.pushnotification.b {
    private e handler;

    @SuppressLint({"unused"})
    public FcmPushProvider(com.clevertap.android.sdk.pushnotification.c cVar, Context context, n nVar) {
        this.handler = new c(cVar, context, nVar);
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public int getPlatform() {
        return 1;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public PushConstants.PushType getPushType() {
        return this.handler.getPushType();
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public boolean isAvailable() {
        return this.handler.isAvailable();
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public boolean isSupported() {
        return this.handler.isSupported();
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public int minSDKSupportVersionCode() {
        return 0;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public void requestToken() {
        this.handler.requestToken();
    }

    void setHandler(e eVar) {
        this.handler = eVar;
    }
}
