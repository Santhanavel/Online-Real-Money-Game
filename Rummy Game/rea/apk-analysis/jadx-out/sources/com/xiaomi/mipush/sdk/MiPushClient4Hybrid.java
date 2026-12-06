package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.aq;
import com.xiaomi.push.br;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dw;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.eg;
import com.xiaomi.push.el;
import com.xiaomi.push.em;
import com.xiaomi.push.ep;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.bj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, a.C0310a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    private static void addPullNotificationTime(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        int iIntValue = TextUtils.isEmpty(str) ? 0 : Integer.valueOf(str).intValue();
        if (!z) {
            iIntValue = (iIntValue & (-4)) + com.xiaomi.push.g.a.NOT_ALLOWED.a();
        }
        return (short) iIntValue;
    }

    public static boolean isRegistered(Context context, String str) {
        return a.m34a(context).a(str) != null;
    }

    public static void onReceiveRegisterResult(Context context, eg egVar) {
        a.C0310a c0310a;
        String strC = egVar.c();
        if (egVar.a() == 0 && (c0310a = dataMap.get(strC)) != null) {
            c0310a.a(egVar.f512e, egVar.f513f);
            a.m34a(context).a(strC, c0310a);
        }
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(egVar.f512e)) {
            arrayList = new ArrayList();
            arrayList.add(egVar.f512e);
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(br.COMMAND_REGISTER.f213a, arrayList, egVar.f502a, egVar.f511d, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strC, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void onReceiveUnregisterResult(Context context, em emVar) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(br.COMMAND_UNREGISTER.f213a, null, emVar.f578a, emVar.f586d, null);
        String strA = emVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strA, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        if (a.m34a(context).m39a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            a.C0310a c0310aA = a.m34a(context).a(str);
            if (c0310aA != null) {
                arrayList.add(c0310aA.c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(br.COMMAND_REGISTER.f213a, arrayList, 0L, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                ee eeVar = new ee();
                eeVar.b(str2);
                eeVar.c(dq.PullOfflineMessage.f321a);
                eeVar.a(aw.a());
                eeVar.a(false);
                ag.a(context).a(eeVar, dk.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - (sRegisterTimeMap.get(str) != null ? sRegisterTimeMap.get(str).longValue() : 0L)) < 5000) {
            com.xiaomi.channel.commonutils.logger.b.m28a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strA = aq.a(6);
        a.C0310a c0310a = new a.C0310a(context);
        c0310a.c(str2, str3, strA);
        dataMap.put(str, c0310a);
        ef efVar = new ef();
        efVar.a(aw.a());
        efVar.b(str2);
        efVar.e(str3);
        efVar.d(str);
        efVar.f(strA);
        efVar.c(com.xiaomi.push.g.m428a(context, context.getPackageName()));
        efVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        efVar.h("4_8_2");
        efVar.a(40082);
        efVar.a(du.Init);
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            efVar.c(iA);
        }
        ee eeVar2 = new ee();
        eeVar2.c(dq.HybridRegister.f321a);
        eeVar2.b(a.m34a(context).m35a());
        eeVar2.d(context.getPackageName());
        eeVar2.a(ep.a(efVar));
        eeVar2.a(aw.a());
        ag.a(context).a(eeVar2, dk.Notification, (dt) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        ae.a(context, messageId);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("do not ack message, message is null");
            return;
        }
        try {
            dw dwVar = new dw();
            dwVar.b(a.m34a(context).m35a());
            dwVar.a(miPushMessage.getMessageId());
            dwVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
            dwVar.a(getDeviceStatus(miPushMessage, z));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                dwVar.c(miPushMessage.getTopic());
            }
            ag.a(context).a(dwVar, dk.AckMessage, false, bj.a(PushMessageHelper.generateMessage(miPushMessage)));
            com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } catch (Throwable th) {
            try {
                com.xiaomi.channel.commonutils.logger.b.a(th);
            } finally {
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS);
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
            }
        }
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb = new StringBuilder();
        sb.append("last_pull_notification_");
        sb.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb.toString(), -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        a.C0310a c0310aA = a.m34a(context).a(str);
        if (c0310aA == null) {
            return;
        }
        el elVar = new el();
        elVar.a(aw.a());
        elVar.d(str);
        elVar.b(c0310aA.f48a);
        elVar.c(c0310aA.c);
        elVar.e(c0310aA.f5342b);
        ee eeVar = new ee();
        eeVar.c(dq.HybridUnregister.f321a);
        eeVar.b(a.m34a(context).m35a());
        eeVar.d(context.getPackageName());
        eeVar.a(ep.a(elVar));
        eeVar.a(aw.a());
        ag.a(context).a(eeVar, dk.Notification, (dt) null);
        a.m34a(context).b(str);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        com.xiaomi.push.service.ag.a(context, linkedList);
    }
}
