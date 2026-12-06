package com.clevertap.android.sdk.pushnotification.fcm;

import android.content.Context;
import android.os.Bundle;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.clevertap.android.sdk.pushnotification.i;
import com.google.firebase.messaging.v0;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<com.google.firebase.messaging.v0>] */
/* JADX INFO: compiled from: CTFcmMessageHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {
    private final com.clevertap.android.sdk.l0.b<v0> a;

    public a() {
        this(new b());
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.d
    public boolean a(Context context, String str) {
        try {
            i.d().a(context, str, PushConstants.PushType.FCM.getType());
            d0.b("PushProvider", PushConstants.a + "New token received from FCM - " + str);
            return true;
        } catch (Throwable th) {
            d0.c("PushProvider", PushConstants.a + "Error onNewToken", th);
            return false;
        }
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.d
    public boolean b(Context context, v0 v0Var) {
        Bundle bundleA = this.a.a(v0Var);
        if (bundleA != null) {
            return i.d().c(context, bundleA, PushConstants.PushType.FCM.toString());
        }
        return false;
    }

    a(com.clevertap.android.sdk.l0.b<v0> bVar) {
        this.a = bVar;
    }
}
