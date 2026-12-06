package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.push.ap;
import com.xiaomi.push.eb;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    private static HashMap<String, String> a = new HashMap<>();

    public static int a() {
        Integer num = (Integer) com.xiaomi.push.am.a("com.xiaomi.assemble.control.AssembleConstants", "ASSEMBLE_VERSION_CODE");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int a(Context context, c cVar, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(cVar);
        String string = sharedPreferences.getString(strA, "");
        String strM42c = a.m34a(context).m42c();
        String string2 = sharedPreferences.getString("last_check_token", "");
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return 0;
        }
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (!string.equals(str)) {
            return 2;
        }
        if (!TextUtils.equals(strM42c, string2)) {
            return 3;
        }
        if (m78a(cVar)) {
            if (a() != sharedPreferences.getInt(b(cVar), 0)) {
                return 4;
            }
        }
        return 0;
    }

    public static MiPushMessage a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has("description")) {
                    miPushMessage.setDescription(jSONObject.getString("description"));
                }
                if (jSONObject.has("title")) {
                    miPushMessage.setTitle(jSONObject.getString("title"));
                }
                if (jSONObject.has("content")) {
                    miPushMessage.setContent(jSONObject.getString("content"));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has("messageType")) {
                    miPushMessage.setMessageType(jSONObject.getInt("messageType"));
                }
                if (jSONObject.has("alias")) {
                    miPushMessage.setAlias(jSONObject.getString("alias"));
                }
                if (jSONObject.has("topic")) {
                    miPushMessage.setTopic(jSONObject.getString("topic"));
                }
                if (jSONObject.has("user_account")) {
                    miPushMessage.setUserAccount(jSONObject.getString("user_account"));
                }
                if (jSONObject.has("notifyId")) {
                    miPushMessage.setNotifyId(jSONObject.getInt("notifyId"));
                }
                if (jSONObject.has("category")) {
                    miPushMessage.setCategory(jSONObject.getString("category"));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has("extra")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.getString(next));
                    }
                    if (map.size() > 0) {
                        miPushMessage.setExtra(map);
                    }
                }
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d(e2.toString());
            }
        }
        return miPushMessage;
    }

    protected static PushMessageReceiver a(Context context) {
        ResolveInfo next;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.activityInfo == null || !next.activityInfo.packageName.equals(context.getPackageName())) {
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if (next != null) {
                return (PushMessageReceiver) com.xiaomi.push.r.a(context, next.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d(e2.toString());
            return null;
        }
    }

    static String a(Context context, c cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return sharedPreferences.getString(strA, "");
    }

    protected static synchronized String a(Context context, String str) {
        String str2;
        str2 = a.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public static String a(c cVar) {
        int i = i.a[cVar.ordinal()];
        if (i == 1) {
            return "hms_push_token";
        }
        if (i == 2) {
            return "fcm_push_token_v2";
        }
        if (i == 3) {
            return "cos_push_token";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_token";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static HashMap<String, String> m72a(Context context, c cVar) {
        com.xiaomi.push.s.a aVarA;
        int iA;
        HashMap<String, String> map = new HashMap<>();
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            return map;
        }
        int i = i.a[cVar.ordinal()];
        String string = null;
        ApplicationInfo applicationInfo = null;
        if (i != 1) {
            if (i == 2) {
                aVarA = new com.xiaomi.push.s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).a(Constants.PHONE_BRAND, y.FCM.name()).a("token", a(context, strA)).a("package_name", context.getPackageName());
                iA = a();
                if (iA == 0) {
                    iA = 40082;
                }
            } else if (i == 3) {
                string = "brand:" + y.OPPO.name() + Constants.WAVE_SEPARATOR + "token" + Constants.COLON_SEPARATOR + a(context, strA) + Constants.WAVE_SEPARATOR + "package_name" + Constants.COLON_SEPARATOR + context.getPackageName();
            } else if (i == 4) {
                aVarA = new com.xiaomi.push.s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).a(Constants.PHONE_BRAND, y.VIVO.name()).a("token", a(context, strA)).a("package_name", context.getPackageName());
                iA = a();
                if (iA != 0) {
                }
                string = aVarA.toString();
            }
            aVarA.a(Constants.VERSION, Integer.valueOf(iA));
            string = aVarA.toString();
        } else {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d(e2.toString());
            }
            string = "brand:" + l.a(context).name() + Constants.WAVE_SEPARATOR + "token" + Constants.COLON_SEPARATOR + a(context, strA) + Constants.WAVE_SEPARATOR + "package_name" + Constants.COLON_SEPARATOR + context.getPackageName() + Constants.WAVE_SEPARATOR + Constants.APP_ID + Constants.COLON_SEPARATOR + (applicationInfo != null ? applicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID) : -1);
        }
        map.put(Constants.ASSEMBLE_PUSH_REG_INFO, string);
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m73a(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(c.ASSEMBLE_PUSH_HUAWEI);
        String strA2 = a(c.ASSEMBLE_PUSH_FCM);
        if (!TextUtils.isEmpty(sharedPreferences.getString(strA, "")) && TextUtils.isEmpty(sharedPreferences.getString(strA2, ""))) {
            z = true;
        }
        if (z) {
            ag.a(context).a(2, strA);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m74a(Context context, c cVar) {
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.xiaomi.push.p.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strA, ""));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m75a(Context context, c cVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iA = a(context, cVar, str);
        if (iA == 0) {
            com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : do not need to send token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : send token upload, check:" + iA);
        a(cVar, str);
        am amVarA = j.a(cVar);
        if (amVarA == null) {
            return;
        }
        ag.a(context).a((String) null, amVarA, cVar);
    }

    public static void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("pushMsg")) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, a(extras.getString("pushMsg")));
    }

    private static synchronized void a(c cVar, String str) {
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : token is null");
        } else {
            a.put(strA, str);
        }
    }

    public static void a(String str, int i) {
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m76a(Context context) {
        if (context == null) {
            return false;
        }
        return com.xiaomi.push.al.m94a(context);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m77a(Context context, c cVar) {
        j.m80a(cVar);
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m78a(c cVar) {
        return cVar == c.ASSEMBLE_PUSH_FTOS || cVar == c.ASSEMBLE_PUSH_FCM;
    }

    public static boolean a(eb ebVar, c cVar) {
        if (ebVar == null || ebVar.m342a() == null || ebVar.m342a().m310a() == null) {
            return false;
        }
        return (cVar == c.ASSEMBLE_PUSH_FCM ? "FCM" : "").equalsIgnoreCase(ebVar.m342a().m310a().get("assemble_push_type"));
    }

    public static byte[] a(Context context, eb ebVar, c cVar) {
        if (a(ebVar, cVar)) {
            return ap.m96a(a(context, cVar));
        }
        return null;
    }

    public static String b(c cVar) {
        return a(cVar) + "_version";
    }

    public static void b(Context context) {
        d.a(context).register();
    }

    public static void b(Context context, c cVar, String str) {
        com.xiaomi.push.ab.a(context).a(new h(str, context, cVar));
    }

    public static void c(Context context) {
        d.a(context).unregister();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context, c cVar, String str) {
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString(strA, str).putString("last_check_token", a.m34a(context).m42c());
        if (m78a(cVar)) {
            editorEdit.putInt(b(cVar), a());
        }
        com.xiaomi.push.p.a(editorEdit);
        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : update sp file success!  " + str);
    }
}
