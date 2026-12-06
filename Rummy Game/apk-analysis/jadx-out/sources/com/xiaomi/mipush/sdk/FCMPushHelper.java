package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.dk;
import com.xiaomi.push.eb;
import com.xiaomi.push.ei;
import com.xiaomi.push.ep;
import com.xiaomi.push.service.bd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FCMPushHelper {
    private static Map<String, String> a(Context context) {
        HashMap map = new HashMap();
        map.put("actionType", String.valueOf(dk.AckMessage.a()));
        map.put("deviceStatus", String.valueOf((int) ep.a(context, context.getPackageName())));
        map.put("mat", Long.toString(System.currentTimeMillis()));
        return map;
    }

    private static void a(Context context, eb ebVar) {
        try {
            MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage((ei) aa.a(context, ebVar), ebVar.m342a(), false);
            PushMessageReceiver pushMessageReceiverA = g.a(context);
            if (pushMessageReceiverA != null) {
                pushMessageReceiverA.onNotificationMessageArrived(context, miPushMessageGenerateMessage);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a("fcm broadcast notification come error ", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0089  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    private static void a(Context context, byte[] bArr) {
        String str;
        boolean zM62a = ag.a(context).m62a();
        boolean z = true;
        boolean z2 = !"com.xiaomi.xmsf".equals(context.getPackageName());
        boolean zM30a = m30a(context);
        boolean z3 = false;
        if (zM62a && z2 && zM30a) {
            bArr = com.xiaomi.push.service.m.a(bArr, a.m34a(context).d());
            if (bArr == null) {
                str = "fcm message encrypt failed";
            } else {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("fcm message buf base64 encode failed");
                    z = false;
                } else {
                    Intent intent = new Intent(bd.n);
                    intent.setPackage("com.xiaomi.xmsf");
                    intent.setClassName("com.xiaomi.xmsf", "com.xiaomi.push.service.XMPushService");
                    intent.putExtra("ext_fcm_container_buffer", strEncodeToString);
                    intent.putExtra("mipush_app_package", context.getPackageName());
                    context.startService(intent);
                    com.xiaomi.channel.commonutils.logger.b.m28a("fcm message reroute to xmsf");
                }
                z3 = z;
            }
            if (z3) {
            }
            com.xiaomi.channel.commonutils.logger.b.b("fcm message post local");
            com.xiaomi.push.service.ag.m483a(context, com.xiaomi.push.service.v.a(bArr), bArr);
        }
        str = String.format("xmsf can not receive fcm msg - shouldUseMIUIPush=%s;isNotXmsf=%s;xmsfSupport=%s", Boolean.valueOf(zM62a), Boolean.valueOf(z2), Boolean.valueOf(zM30a));
        com.xiaomi.channel.commonutils.logger.b.m28a(str);
        if (z3) {
            com.xiaomi.channel.commonutils.logger.b.b("fcm message post local");
            com.xiaomi.push.service.ag.m483a(context, com.xiaomi.push.service.v.a(bArr), bArr);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m30a(Context context) {
        return ((long) com.xiaomi.push.l.b(context)) >= 50002000 && b(context);
    }

    private static boolean b(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getBoolean("is_xmsf_sup_decrypt", false);
    }

    public static void clearToken(Context context) {
        g.m74a(context, c.ASSEMBLE_PUSH_FCM);
    }

    public static void convertMessage(Intent intent) {
        g.a(intent);
    }

    public static boolean isFCMSwitchOpen(Context context) {
        return g.m77a(context, c.ASSEMBLE_PUSH_FCM) && MiPushClient.getOpenFCMPush(context);
    }

    public static void notifyFCMNotificationCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get("pushMsg");
        if (TextUtils.isEmpty(str) || (pushMessageReceiverA = g.a(context)) == null) {
            return;
        }
        pushMessageReceiverA.onNotificationMessageArrived(context, g.a(str));
    }

    public static Map<String, String> notifyFCMPassThoughMessageCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (pushMessageReceiverA = g.a(context)) != null) {
            pushMessageReceiverA.onReceivePassThroughMessage(context, g.a(str));
        }
        String str2 = map.get("mipushContainer");
        if (TextUtils.isEmpty(str2)) {
            return new HashMap();
        }
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            a(context, com.xiaomi.push.service.v.a(bArrDecode));
            a(context, bArrDecode);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a("fcm notify notification error ", th);
        }
        return a(context);
    }

    public static void persistIfXmsfSupDecrypt(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putBoolean("is_xmsf_sup_decrypt", ((long) com.xiaomi.push.l.b(context)) >= 50002000).apply();
    }

    public static void reportFCMMessageDelete() {
    }

    public static void uploadToken(Context context, String str) {
        g.m75a(context, c.ASSEMBLE_PUSH_FCM, str);
    }
}
