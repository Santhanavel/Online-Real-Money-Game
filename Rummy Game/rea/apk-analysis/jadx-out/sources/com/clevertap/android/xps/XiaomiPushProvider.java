package com.clevertap.android.xps;

import android.annotation.SuppressLint;
import android.content.Context;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.pushnotification.PushConstants;

/* JADX INFO: loaded from: classes.dex */
public class XiaomiPushProvider implements com.clevertap.android.sdk.pushnotification.b {
    private final com.clevertap.android.sdk.pushnotification.c ctPushListener;
    private b miSdkHandler;

    @SuppressLint({"unused"})
    public XiaomiPushProvider(com.clevertap.android.sdk.pushnotification.c cVar, Context context, n nVar) {
        this.ctPushListener = cVar;
        this.miSdkHandler = new f(context, nVar);
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public int getPlatform() {
        return 1;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public PushConstants.PushType getPushType() {
        return PushConstants.PushType.XPS;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public boolean isAvailable() {
        return this.miSdkHandler.isAvailable();
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public boolean isSupported() {
        return true;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public int minSDKSupportVersionCode() {
        return 30800;
    }

    @Override // com.clevertap.android.sdk.pushnotification.b
    public void requestToken() {
        this.ctPushListener.a(this.miSdkHandler.a(), getPushType());
    }

    void setMiSdkHandler(b bVar) {
        this.miSdkHandler = bVar;
    }
}
