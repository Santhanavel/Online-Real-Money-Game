package com.clevertap.android.xps;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;

/* JADX INFO: loaded from: classes.dex */
public class XiaomiMessageReceiver extends PushMessageReceiver {
    private a a = new d(new e());

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
        super.onNotificationMessageArrived(context, miPushMessage);
        d0.b("PushProvider", g.a + "onNotificationMessageArrived is called");
        this.a.a(context, miPushMessage);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
        d0.b("PushProvider", g.a + "onReceivePassThroughMessage is called");
        this.a.a(context, miPushMessage);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceiveRegisterResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        super.onReceiveRegisterResult(context, miPushCommandMessage);
        d0.b("PushProvider", g.a + "onReceiveRegisterResult is called");
        this.a.b(context, miPushCommandMessage);
    }
}
