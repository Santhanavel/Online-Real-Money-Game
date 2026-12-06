package com.clevertap.android.sdk.pushnotification.fcm;

import com.clevertap.android.sdk.pushnotification.PushConstants;

/* JADX INFO: compiled from: IFcmSdkHandler.java */
/* JADX INFO: loaded from: classes.dex */
public interface e {
    PushConstants.PushType getPushType();

    boolean isAvailable();

    boolean isSupported();

    void requestToken();
}
