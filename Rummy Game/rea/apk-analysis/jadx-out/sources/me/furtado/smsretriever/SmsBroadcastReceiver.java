package me.furtado.smsretriever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public final class SmsBroadcastReceiver extends BroadcastReceiver {
    private ReactApplicationContext a;

    public SmsBroadcastReceiver(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    private void a(String str, String str2) {
        ReactApplicationContext reactApplicationContext = this.a;
        if (reactApplicationContext != null && reactApplicationContext.hasActiveCatalystInstance()) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString(str, str2);
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("me.furtado.smsretriever:SmsEvent", writableNativeMap);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                a("extras", "Extras is null.");
                return;
            }
            Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            if (status == null) {
                a("status", "Status is null.");
                return;
            }
            int iH = status.H();
            if (iH == 0) {
                a("message", (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"));
            } else {
                if (iH != 15) {
                    return;
                }
                a("timeout", "Timeout error.");
            }
        }
    }
}
