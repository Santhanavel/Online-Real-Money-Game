package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import com.xiaomi.push.service.aw;
import in.juspay.hypersdk.core.Labels;

/* JADX INFO: loaded from: classes3.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        ee eeVar = new ee();
        eeVar.c(dq.VRUpload.f321a);
        eeVar.b(a.m34a(context).m35a());
        eeVar.d(context.getPackageName());
        eeVar.a(Labels.Device.DATA, str);
        eeVar.a(aw.a());
        ag.a(context).a(eeVar, dk.Notification, (dt) null);
    }
}
