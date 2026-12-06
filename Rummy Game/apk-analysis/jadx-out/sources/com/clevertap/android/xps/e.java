package com.clevertap.android.xps;

import android.os.Bundle;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.pushnotification.h;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* JADX INFO: compiled from: XiaomiNotificationParser.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements c {
    @Override // com.clevertap.android.xps.c
    public Bundle a(MiPushMessage miPushMessage) {
        try {
            Bundle bundleW = j0.w(miPushMessage.getContent());
            h hVarG0 = CleverTapAPI.g0(bundleW);
            d0.b("PushProvider", g.a + "Found Valid Notification Message ");
            if (hVarG0.a) {
                return bundleW;
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            d0.c("PushProvider", g.a + "Invalid Notification Message ", th);
            return null;
        }
    }
}
