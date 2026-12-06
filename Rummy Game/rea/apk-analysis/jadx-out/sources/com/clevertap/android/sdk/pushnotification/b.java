package com.clevertap.android.sdk.pushnotification;

/* JADX INFO: compiled from: CTPushProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    int getPlatform();

    PushConstants.PushType getPushType();

    boolean isAvailable();

    boolean isSupported();

    int minSDKSupportVersionCode();

    void requestToken();
}
