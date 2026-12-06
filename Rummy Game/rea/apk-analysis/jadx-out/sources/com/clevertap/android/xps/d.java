package com.clevertap.android.xps;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.clevertap.android.sdk.pushnotification.j;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* JADX INFO: compiled from: XiaomiMessageHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
class d implements a {
    private c a;

    d(c cVar) {
        this.a = cVar;
    }

    @Override // com.clevertap.android.xps.a
    public boolean a(Context context, MiPushMessage miPushMessage) {
        Bundle bundleA = this.a.a(miPushMessage);
        if (bundleA == null) {
            return false;
        }
        try {
            c(context, bundleA);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            d0.c("PushProvider", g.a + "Error Creating Notification", th);
            return false;
        }
    }

    @Override // com.clevertap.android.xps.a
    public int b(Context context, MiPushCommandMessage miPushCommandMessage) {
        try {
            d0.b("PushProvider", "onReceiveRegisterResult() : Message: " + miPushCommandMessage);
            if (!MiPushClient.COMMAND_REGISTER.equals(miPushCommandMessage.getCommand())) {
                d0.b("PushProvider", "onReceiveRegisterResult() : Received command is not register command.");
                return 3;
            }
            if (miPushCommandMessage.getResultCode() != 0) {
                d0.b("PushProvider", "onReceiveRegisterResult() : Registration failed.");
                return 1;
            }
            List<String> commandArguments = miPushCommandMessage.getCommandArguments();
            String str = (commandArguments == null || commandArguments.size() <= 0) ? null : commandArguments.get(0);
            if (TextUtils.isEmpty(str)) {
                d0.b("PushProvider", "onReceiveRegisterResult() : Token is null or empty");
                return 2;
            }
            CleverTapAPI.x1(context, str, PushConstants.PushType.XPS);
            return 0;
        } catch (Throwable th) {
            d0.c("PushProvider", "onReceiveRegisterResult() : Exception: ", th);
            return 4;
        }
    }

    void c(Context context, Bundle bundle) {
        CleverTapAPI cleverTapAPIZ = CleverTapAPI.Z(context, j.a(bundle));
        CleverTapAPI.l(context, bundle);
        if (cleverTapAPIZ == null) {
            d0.b("PushProvider", g.a + "Creating Notification");
            return;
        }
        cleverTapAPIZ.P().f().y("PushProvider", g.a + "Creating Notification");
    }
}
