package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import io.sentry.protocol.OperatingSystem;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static q a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f798a;

    public interface a {
        void a();
    }

    private static int a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized q m555a(Context context) {
        if (a != null) {
            return a;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
        String string = sharedPreferences.getString("uuid", null);
        String string2 = sharedPreferences.getString("token", null);
        String string3 = sharedPreferences.getString("security", null);
        String string4 = sharedPreferences.getString(Constants.APP_ID, null);
        String string5 = sharedPreferences.getString("app_token", null);
        String string6 = sharedPreferences.getString("package_name", null);
        String string7 = sharedPreferences.getString("device_id", null);
        int i = sharedPreferences.getInt("env_type", 1);
        if (!TextUtils.isEmpty(string7) && com.xiaomi.push.i.a(string7)) {
            string7 = com.xiaomi.push.i.d(context);
            sharedPreferences.edit().putString("device_id", string7).commit();
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return null;
        }
        String strD = com.xiaomi.push.i.d(context);
        if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strD) && !TextUtils.isEmpty(string7) && !string7.equals(strD)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("read_phone_state permission changes.");
        }
        q qVar = new q(string, string2, string3, string4, string5, string6, i);
        a = qVar;
        return qVar;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0282  */
    public static synchronized q a(Context context, String str, String str2, String str3) {
        PackageInfo packageInfo;
        boolean z;
        com.xiaomi.push.aj ajVarA;
        String str4;
        int iLastIndexOf;
        TreeMap treeMap = new TreeMap();
        treeMap.put("devid", com.xiaomi.push.i.a(context));
        String strSubstring = (a == null || TextUtils.isEmpty(a.f797a) || (iLastIndexOf = a.f797a.lastIndexOf("/")) == -1) ? null : a.f797a.substring(iLastIndexOf + 1);
        String strB = com.xiaomi.push.i.b(context);
        if (!TextUtils.isEmpty(strB)) {
            treeMap.put("gaid", strB);
        }
        String str5 = m557a(context) ? "1000271" : str2;
        String str6 = m557a(context) ? "420100086271" : str3;
        String str7 = m557a(context) ? "com.xiaomi.xmsf" : str;
        treeMap.put(AppsFlyerProperties.APP_ID, str5);
        treeMap.put("apptoken", str6);
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str7, 16384);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            packageInfo = null;
        }
        treeMap.put("appversion", packageInfo != null ? String.valueOf(packageInfo.versionCode) : "0");
        treeMap.put("sdkversion", Integer.toString(40082));
        treeMap.put("packagename", str7);
        treeMap.put("model", Build.MODEL);
        treeMap.put(OperatingSystem.TYPE, Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            treeMap.put("space_id", Integer.toString(iA));
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : treeMap.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e3) {
                com.xiaomi.channel.commonutils.logger.b.d("failed to add data in json format: k=" + ((String) entry.getKey()) + ",v=" + ((String) entry.getValue()) + ". " + e3);
            }
        }
        String strA = bk.a(jSONObject.toString());
        TreeMap treeMap2 = new TreeMap();
        treeMap2.put("requestData", strA);
        treeMap2.put("keyPairVer", BuildConfig.DISABLE_CONSOLE);
        if (a(context) >= 2 || TextUtils.isEmpty(strA)) {
            z = false;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m28a("r.data = " + strA);
            z = true;
        }
        String strA2 = a(context, z);
        if (z) {
            treeMap = treeMap2;
        }
        try {
            ajVarA = com.xiaomi.push.al.a(context, strA2, treeMap);
        } catch (IOException e4) {
            com.xiaomi.channel.commonutils.logger.b.d("device registration request failed. " + e4);
            ajVarA = null;
        }
        if (ajVarA == null || ajVarA.a != 200) {
            z = z;
        } else {
            String strA3 = ajVarA.a();
            if (TextUtils.isEmpty(strA3)) {
                z = z;
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(strA3);
                    try {
                        if (jSONObject2.getInt("code") == 0) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(Labels.Device.DATA);
                            String string = jSONObject3.getString("ssecurity");
                            String string2 = jSONObject3.getString("token");
                            String string3 = jSONObject3.getString("userId");
                            if (TextUtils.isEmpty(strSubstring)) {
                                strSubstring = "an" + com.xiaomi.push.aq.a(6);
                            }
                            q qVar = new q(string3 + "@xiaomi.com/" + strSubstring, string2, string, str5, str6, str7, com.xiaomi.push.w.a());
                            a(context, qVar);
                            a = qVar;
                            a(context, 0);
                            com.xiaomi.channel.commonutils.logger.b.m28a("device registration is successful. " + string3);
                            return qVar;
                        }
                        z = z;
                        u.a(context, jSONObject2.getInt("code"), jSONObject2.optString("description"));
                        com.xiaomi.channel.commonutils.logger.b.m28a("device registration resp: " + strA3);
                    } catch (JSONException e5) {
                        e = e5;
                        str4 = "failed to parse respone json data. " + e;
                        com.xiaomi.channel.commonutils.logger.b.d(str4);
                    } catch (Throwable th) {
                        th = th;
                        str4 = "unknow throwable. " + th;
                        com.xiaomi.channel.commonutils.logger.b.d(str4);
                    }
                } catch (JSONException e6) {
                    e = e6;
                } catch (Throwable th2) {
                    th = th2;
                }
                str4 = "failed to parse respone json data. " + e;
                com.xiaomi.channel.commonutils.logger.b.d(str4);
            }
        }
        if (z && com.xiaomi.push.al.b(context)) {
            a(context, a(context) + 1);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("fail to register push account. meet error.");
        return null;
    }

    private static String a(Context context, boolean z) {
        StringBuilder sb;
        String str;
        String strA = com.xiaomi.push.service.a.a(context).a();
        String str2 = z ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (com.xiaomi.push.w.b()) {
            sb = new StringBuilder();
            sb.append("http://");
            sb.append(com.xiaomi.push.cf.a);
            str = ":9085";
        } else if (com.xiaomi.push.o.Global.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Europe.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://fr.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Russia.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://ru.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.India.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://idmb.register.xmpush.global.xiaomi.com";
        } else {
            sb = new StringBuilder();
            sb.append("https://");
            com.xiaomi.push.w.m563a();
            str = "";
        }
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void a() {
        a aVar = f798a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m556a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        a = null;
        a();
    }

    private static void a(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putInt("enc_req_fail_count", i);
        editorEdit.commit();
    }

    public static void a(Context context, q qVar) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString("uuid", qVar.f797a);
        editorEdit.putString("security", qVar.c);
        editorEdit.putString("token", qVar.f5530b);
        editorEdit.putString(Constants.APP_ID, qVar.d);
        editorEdit.putString("package_name", qVar.f);
        editorEdit.putString("app_token", qVar.f5531e);
        editorEdit.putString("device_id", com.xiaomi.push.i.d(context));
        editorEdit.putInt("env_type", qVar.a);
        editorEdit.commit();
        a();
    }

    public static void a(a aVar) {
        f798a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m557a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
