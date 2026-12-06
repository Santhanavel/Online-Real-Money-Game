package com.clevertap.android.sdk.pushnotification.fcm;

import android.os.Bundle;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.google.firebase.messaging.v0;
import java.util.Map;

/* JADX INFO: compiled from: FcmNotificationParser.java */
/* JADX INFO: loaded from: classes.dex */
class b implements com.clevertap.android.sdk.l0.b<v0> {
    b() {
    }

    @Override // com.clevertap.android.sdk.l0.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bundle a(v0 v0Var) {
        try {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : v0Var.H().entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            d0.b("PushProvider", PushConstants.a + "Found Valid Notification Message ");
            return bundle;
        } catch (Throwable th) {
            th.printStackTrace();
            d0.c("PushProvider", PushConstants.a + "Invalid Notification Message ", th);
            return null;
        }
    }
}
