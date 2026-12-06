package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.facebook.react.bridge.BaseJavaModule;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class q {
    public final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5530b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5531e;
    public final String f;

    public q(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f797a = str;
        this.f5530b = str2;
        this.c = str3;
        this.d = str4;
        this.f5531e = str5;
        this.f = str6;
        this.a = i;
    }

    private static String a(Context context) {
        if (!"com.xiaomi.xmsf".equals(context)) {
            return com.xiaomi.push.l.b();
        }
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        String strM436a = com.xiaomi.push.l.m436a("ro.miui.region");
        return TextUtils.isEmpty(strM436a) ? com.xiaomi.push.l.m436a("ro.product.locale.region") : strM436a;
    }

    public static boolean a() {
        try {
            return com.xiaomi.push.r.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m554a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && a();
    }

    private static boolean b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public az.b a(XMPushService xMPushService) {
        az.b bVar = new az.b(xMPushService);
        a(bVar, xMPushService, xMPushService.m473b(), "c");
        return bVar;
    }

    public az.b a(az.b bVar, Context context, j jVar, String str) {
        bVar.f731a = context.getPackageName();
        bVar.f734b = this.f797a;
        bVar.h = this.c;
        bVar.c = this.f5530b;
        bVar.g = "5";
        bVar.d = "XMPUSH-PASS";
        bVar.f733a = false;
        if (b(context)) {
            com.xiaomi.push.g.m427a(context);
        }
        com.xiaomi.push.s.a aVar = new com.xiaomi.push.s.a();
        aVar.a("sdk_ver", 48).a("cpvn", "4_8_2").a("cpvc", 40082).a("country_code", a.a(context).b()).a("region", a.a(context).a()).a("miui_vn", com.xiaomi.push.l.c()).a("miui_vc", Integer.valueOf(com.xiaomi.push.l.a(context))).a("xmsf_vc", Integer.valueOf(com.xiaomi.push.g.a(context, "com.xiaomi.xmsf"))).a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT)).a("n_belong_to_app", Boolean.valueOf(aq.m498a(context))).a("systemui_vc", Integer.valueOf(com.xiaomi.push.g.a(context)));
        String strA = a(context);
        if (!TextUtils.isEmpty(strA)) {
            aVar.a("latest_country_code", strA);
        }
        bVar.f5511e = aVar.toString();
        String str2 = b(context) ? "1000271" : this.d;
        com.xiaomi.push.s.a aVar2 = new com.xiaomi.push.s.a();
        aVar2.a(AppsFlyerProperties.APP_ID, str2).a("locale", Locale.getDefault().toString()).a(BaseJavaModule.METHOD_TYPE_SYNC, 1);
        if (m554a(context)) {
            aVar2.a("ab", str);
        }
        bVar.f = aVar2.toString();
        bVar.f730a = jVar;
        return bVar;
    }
}
