package com.clevertap.android.sdk.pushnotification.fcm;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.v0;

/* JADX INFO: loaded from: classes.dex */
public class FcmMessageListenerService extends FirebaseMessagingService {
    private d a = new a();

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(v0 v0Var) {
        this.a.b(getApplicationContext(), v0Var);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        this.a.a(getApplicationContext(), str);
    }
}
