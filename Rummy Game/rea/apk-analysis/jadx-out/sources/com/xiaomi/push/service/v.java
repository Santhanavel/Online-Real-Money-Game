package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.co;
import com.xiaomi.push.cr;
import com.xiaomi.push.ct;
import com.xiaomi.push.cu;
import com.xiaomi.push.di;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.dw;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.eg;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.eu;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class v {
    public static Intent a(byte[] bArr, long j) {
        eb ebVarA = a(bArr);
        if (ebVarA == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(ebVarA.f446b);
        return intent;
    }

    public static eb a(Context context, eb ebVar) {
        return a(context, ebVar, (Map<String, String>) null);
    }

    public static eb a(Context context, eb ebVar, Map<String, String> map) {
        dw dwVar = new dw();
        dwVar.b(ebVar.m343a());
        dt dtVarM342a = ebVar.m342a();
        if (dtVarM342a != null) {
            dwVar.a(dtVarM342a.m309a());
            dwVar.a(dtVarM342a.m307a());
            if (!TextUtils.isEmpty(dtVarM342a.m314b())) {
                dwVar.c(dtVarM342a.m314b());
            }
        }
        dwVar.a(ep.a(context, ebVar));
        eb ebVarA = ad.a(ebVar.b(), ebVar.m343a(), dwVar, dk.AckMessage);
        dt dtVarM342a2 = ebVar.m342a();
        if (dtVarM342a2 != null) {
            dtVarM342a2 = bj.a(dtVarM342a2.m308a());
        }
        dtVarM342a2.a("mat", Long.toString(System.currentTimeMillis()));
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str : map.keySet()) {
                        dtVarM342a2.a(str, map.get(str));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        ebVarA.a(dtVarM342a2);
        return ebVarA;
    }

    public static eb a(byte[] bArr) {
        eb ebVar = new eb();
        try {
            ep.a(ebVar, bArr);
            return ebVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static void a(Context context, eb ebVar, byte[] bArr) {
        try {
            ag.a(ebVar);
            ebVar.m342a();
            ag.c cVarM483a = ag.m483a(context, ebVar, bArr);
            if (cVarM483a.a > 0 && !TextUtils.isEmpty(cVarM483a.f699a)) {
                di.a(context, cVarM483a.f699a, cVarM483a.a, true, false, System.currentTimeMillis());
            }
            if (!com.xiaomi.push.l.m439a(context) || !ac.a(context, ebVar, cVarM483a.f700a)) {
                b(context, ebVar, bArr);
            } else {
                ac.m478a(context, ebVar);
                com.xiaomi.channel.commonutils.logger.b.m28a("consume this broadcast by tts");
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("notify push msg error " + e2);
            e2.printStackTrace();
        }
    }

    private static void a(XMPushService xMPushService, eb ebVar) {
        xMPushService.a(new w(4, xMPushService, ebVar));
    }

    private static void a(XMPushService xMPushService, eb ebVar, ee eeVar) {
        xMPushService.a(new ab(4, eeVar, ebVar, xMPushService));
    }

    private static void a(XMPushService xMPushService, eb ebVar, String str) {
        xMPushService.a(new z(4, xMPushService, ebVar, str));
    }

    private static void a(XMPushService xMPushService, eb ebVar, String str, String str2) {
        xMPushService.a(new aa(4, xMPushService, ebVar, str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02ae  */
    public static void a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        boolean z;
        String str2;
        eb ebVarA = a(bArr);
        dt dtVarM342a = ebVarA.m342a();
        if (c(ebVarA) && a(xMPushService, str)) {
            b(xMPushService, ebVarA);
            return;
        }
        if (a(ebVarA) && !a(xMPushService, str) && !b(ebVarA)) {
            c(xMPushService, ebVarA);
            return;
        }
        if (!ag.m486a(ebVarA) && !a(xMPushService, intent)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("receive a mipush message, we can see the app, but we can't see the receiver.");
            return;
        }
        boolean zA = false;
        if (dk.Registration == ebVarA.a()) {
            String strB = ebVarA.b();
            SharedPreferences.Editor editorEdit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
            editorEdit.putString(strB, ebVarA.f442a);
            editorEdit.commit();
            eg egVarA = m.a(ebVarA);
            if (egVarA.a() != 0 || TextUtils.isEmpty(egVarA.b())) {
                com.xiaomi.channel.commonutils.logger.b.d("read regSecret failed");
            } else {
                m.a(xMPushService, strB, egVarA.b());
            }
            s.a(xMPushService).e(strB);
            s.a(xMPushService).f(strB);
            if (!TextUtils.isEmpty(dtVarM342a.m309a())) {
                intent.putExtra("messageId", dtVarM342a.m309a());
                intent.putExtra("eventMessageType", 6000);
            }
        }
        if (ag.c(ebVarA) && !TextUtils.isEmpty(dtVarM342a.m309a())) {
            intent.putExtra("messageId", dtVarM342a.m309a());
            intent.putExtra("eventMessageType", RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
        }
        if (ag.b(ebVarA) && !TextUtils.isEmpty(dtVarM342a.m309a())) {
            intent.putExtra("messageId", dtVarM342a.m309a());
            intent.putExtra("eventMessageType", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
        if (ag.m486a(ebVarA) && !TextUtils.isEmpty(dtVarM342a.m309a())) {
            intent.putExtra("messageId", dtVarM342a.m309a());
            intent.putExtra("eventMessageType", 3000);
        }
        eq eqVarA = null;
        String strM309a = null;
        if (dtVarM342a != null && !TextUtils.isEmpty(dtVarM342a.m317c()) && !TextUtils.isEmpty(dtVarM342a.d()) && dtVarM342a.f358b != 1 && (ag.m487a(dtVarM342a.m310a()) || !ag.m485a((Context) xMPushService, ebVarA.f446b))) {
            if (dtVarM342a != null) {
                Map<String, String> map = dtVarM342a.f356a;
                strM309a = map != null ? map.get("jobkey") : null;
                if (TextUtils.isEmpty(strM309a)) {
                    strM309a = dtVarM342a.m309a();
                }
                zA = ai.a(xMPushService, ebVarA.f446b, strM309a);
            }
            if (zA) {
                str2 = "drop a duplicate message, key=" + strM309a;
            } else {
                if (com.xiaomi.push.l.m439a((Context) xMPushService) && ac.m479a(ebVarA)) {
                    str2 = "receive pull down message";
                } else {
                    a(xMPushService, ebVarA, bArr);
                }
                a(xMPushService, ebVarA);
            }
            com.xiaomi.channel.commonutils.logger.b.m28a(str2);
            a(xMPushService, ebVarA);
        } else if ("com.xiaomi.xmsf".contains(ebVarA.f446b) && !ebVarA.m350b() && dtVarM342a != null && dtVarM342a.m310a() != null && dtVarM342a.m310a().containsKey("ab")) {
            a(xMPushService, ebVarA);
            com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + dtVarM342a.m309a());
        } else if (a(xMPushService, str, ebVarA, dtVarM342a)) {
            if (dk.Notification == ebVarA.f439a) {
                try {
                    eqVarA = bt.a(xMPushService, ebVarA);
                    if (eqVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized notification message. " + ebVarA.f439a);
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (eu e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. " + e2);
                }
                if (z && (eqVarA instanceof ee)) {
                    ee eeVar = (ee) eqVarA;
                    if (!dq.CancelPushMessage.f321a.equals(eeVar.f463d) || eeVar.m358a() == null) {
                        zA = true;
                    } else {
                        String str3 = eeVar.m358a().get(bd.N);
                        int i = -2;
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                i = Integer.parseInt(str3);
                            } catch (NumberFormatException e3) {
                                com.xiaomi.channel.commonutils.logger.b.m28a("parse notifyId from STRING to INT failed: " + e3);
                            }
                        }
                        if (i >= -1) {
                            com.xiaomi.channel.commonutils.logger.b.m28a("try to retract a message by notifyId=" + i);
                            ag.a(xMPushService, ebVarA.f446b, i);
                        } else {
                            String str4 = eeVar.m358a().get(bd.L);
                            String str5 = eeVar.m358a().get(bd.M);
                            com.xiaomi.channel.commonutils.logger.b.m28a("try to retract a message by title&description.");
                            ag.a(xMPushService, ebVarA.f446b, str4, str5);
                        }
                        if (dtVarM342a != null && dtVarM342a.m310a() != null && com.xiaomi.push.l.m439a((Context) xMPushService) && "pulldown".equals(ar.a((Object) dtVarM342a.m310a()))) {
                            ac.a(ebVarA);
                        }
                        a(xMPushService, ebVarA, eeVar);
                    }
                } else {
                    zA = true;
                }
            } else {
                zA = true;
            }
            if (zA) {
                com.xiaomi.channel.commonutils.logger.b.m28a("broadcast passthrough message.");
                xMPushService.sendBroadcast(intent, ad.a(ebVarA.f446b));
            }
        }
        if (ebVarA.a() != dk.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
            return;
        }
        xMPushService.stopSelf();
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> mapM310a;
        eb ebVarA = a(bArr);
        if (ebVarA == null) {
            return;
        }
        if (TextUtils.isEmpty(ebVarA.f446b)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("receive a mipush message without package name");
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Intent intentA = a(bArr, lValueOf.longValue());
        String strA = ag.a(ebVarA);
        di.a(xMPushService, strA, j, true, true, System.currentTimeMillis());
        dt dtVarM342a = ebVarA.m342a();
        if (dtVarM342a != null && dtVarM342a.m309a() != null) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", ebVarA.m343a(), dtVarM342a.m309a(), ebVarA.a()));
        }
        if (dtVarM342a != null) {
            dtVarM342a.a("mrt", Long.toString(lValueOf.longValue()));
        }
        if (dk.SendMessage == ebVarA.a() && s.a(xMPushService).m558a(ebVarA.f446b) && !ag.m486a(ebVarA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Drop a message for unregistered, msgid=" + (dtVarM342a != null ? dtVarM342a.m309a() : ""));
            a(xMPushService, ebVarA, ebVarA.f446b);
            return;
        }
        if (dk.SendMessage == ebVarA.a() && s.a(xMPushService).m560c(ebVarA.f446b) && !ag.m486a(ebVarA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Drop a message for push closed, msgid=" + (dtVarM342a != null ? dtVarM342a.m309a() : ""));
            a(xMPushService, ebVarA, ebVarA.f446b);
            return;
        }
        if (dk.SendMessage != ebVarA.a() || TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") || TextUtils.equals(xMPushService.getPackageName(), ebVarA.f446b)) {
            if (dtVarM342a == null || (mapM310a = dtVarM342a.m310a()) == null || !mapM310a.containsKey("hide") || !"true".equalsIgnoreCase(mapM310a.get("hide"))) {
                a(xMPushService, strA, bArr, intentA);
                return;
            } else {
                a(xMPushService, ebVarA);
                return;
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + ebVarA.f446b);
        a(xMPushService, ebVarA, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + ebVarA.f446b);
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            return (packageManager.queryBroadcastReceivers(intent2, 32).isEmpty() && packageManager.queryIntentServices(intent, 32).isEmpty()) ? false : true;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            return false;
        }
    }

    public static boolean a(Context context, String str, byte[] bArr) {
        if (!com.xiaomi.push.g.m429a(context, str)) {
            return false;
        }
        Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        intent.putExtra("mipush_payload", bArr);
        intent.setPackage(str);
        try {
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty()) {
                return false;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("broadcast message arrived.");
            context.sendBroadcast(intent, ad.a(str));
            return true;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("meet error when broadcast message arrived. " + e2);
            return false;
        }
    }

    private static boolean a(eb ebVar) {
        return "com.xiaomi.xmsf".equals(ebVar.f446b) && ebVar.m342a() != null && ebVar.m342a().m310a() != null && ebVar.m342a().m310a().containsKey("miui_package_name");
    }

    private static boolean a(XMPushService xMPushService, String str, eb ebVar, dt dtVar) {
        boolean z = true;
        if (dtVar != null && dtVar.m310a() != null && dtVar.m310a().containsKey("__check_alive") && dtVar.m310a().containsKey("__awake")) {
            ee eeVar = new ee();
            eeVar.b(ebVar.m343a());
            eeVar.d(str);
            eeVar.c(dq.AwakeSystemApp.f321a);
            eeVar.a(dtVar.m309a());
            eeVar.f458a = new HashMap();
            boolean zM429a = com.xiaomi.push.g.m429a(xMPushService.getApplicationContext(), str);
            eeVar.f458a.put("app_running", Boolean.toString(zM429a));
            if (!zM429a) {
                boolean z2 = Boolean.parseBoolean(dtVar.m310a().get("__awake"));
                eeVar.f458a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                ad.a(xMPushService, ad.a(ebVar.b(), ebVar.m343a(), eeVar, dk.Notification));
            } catch (co e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
        return z;
    }

    private static void b(Context context, eb ebVar, byte[] bArr) {
        if (ag.m486a(ebVar)) {
            return;
        }
        String strA = ag.a(ebVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        a(context, strA, bArr);
    }

    private static void b(XMPushService xMPushService, eb ebVar) {
        xMPushService.a(new x(4, xMPushService, ebVar));
    }

    private static boolean b(eb ebVar) {
        Map<String, String> mapM310a = ebVar.m342a().m310a();
        return mapM310a != null && mapM310a.containsKey("notify_effect");
    }

    private static void c(XMPushService xMPushService, eb ebVar) {
        xMPushService.a(new y(4, xMPushService, ebVar));
    }

    private static boolean c(eb ebVar) {
        if (ebVar.m342a() == null || ebVar.m342a().m310a() == null) {
            return false;
        }
        return BuildConfig.DISABLE_CONSOLE.equals(ebVar.m342a().m310a().get("obslete_ads_message"));
    }

    public void a(Context context, az.b bVar, boolean z, int i, String str) {
        q qVarM555a;
        if (z || (qVarM555a = r.m555a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        r.a(context, qVarM555a.f, qVarM555a.d, qVarM555a.f5531e);
    }

    public void a(XMPushService xMPushService, com.xiaomi.push.bt btVar, az.b bVar) {
        try {
            a(xMPushService, btVar.m221a(bVar.h), btVar.c());
        } catch (IllegalArgumentException e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    public void a(XMPushService xMPushService, cu cuVar, az.b bVar) {
        if (!(cuVar instanceof ct)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("not a mipush message");
            return;
        }
        ct ctVar = (ct) cuVar;
        cr crVarA = ctVar.a("s");
        if (crVarA != null) {
            try {
                a(xMPushService, bh.a(bh.a(bVar.h, ctVar.j()), crVarA.c()), di.a(cuVar.mo272a()));
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }
}
