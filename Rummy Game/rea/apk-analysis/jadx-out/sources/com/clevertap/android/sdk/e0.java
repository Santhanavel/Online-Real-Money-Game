package com.clevertap.android.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: ManifestInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2483b;
    private static String c;
    private static String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f2484e;
    private static boolean f;
    private static String g;
    private static e0 h;
    private static String i;
    private static boolean j;
    private static boolean k;
    private static boolean l;
    private static String m;
    private static String n;
    private static boolean o;
    private static String p;
    private static String q;
    private static String r;
    private final String[] a;

    private e0(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (Throwable unused) {
            bundle = null;
        }
        bundle = bundle == null ? new Bundle() : bundle;
        if (f2483b == null) {
            f2483b = a(bundle, "CLEVERTAP_ACCOUNT_ID");
        }
        if (c == null) {
            c = a(bundle, "CLEVERTAP_TOKEN");
        }
        if (d == null) {
            d = a(bundle, "CLEVERTAP_REGION");
        }
        g = a(bundle, "CLEVERTAP_NOTIFICATION_ICON");
        f2484e = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_USE_GOOGLE_AD_ID"));
        f = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_DISABLE_APP_LAUNCHED"));
        i = a(bundle, "CLEVERTAP_INAPP_EXCLUDE");
        j = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_SSL_PINNING"));
        k = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_BACKGROUND_SYNC"));
        l = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_USE_CUSTOM_ID"));
        String strA = a(bundle, "FCM_SENDER_ID");
        m = strA;
        if (strA != null) {
            m = strA.replace("id:", "");
        }
        n = a(bundle, "CLEVERTAP_APP_PACKAGE");
        o = com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(a(bundle, "CLEVERTAP_BETA"));
        if (p == null) {
            p = a(bundle, "CLEVERTAP_INTENT_SERVICE");
        }
        q = a(bundle, "CLEVERTAP_XIAOMI_APP_KEY");
        r = a(bundle, "CLEVERTAP_XIAOMI_APP_ID");
        this.a = r(bundle);
    }

    private static String a(Bundle bundle, String str) {
        try {
            Object obj = bundle.get(str);
            if (obj != null) {
                return obj.toString();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized e0 h(Context context) {
        if (h == null) {
            h = new e0(context);
        }
        return h;
    }

    private String[] r(Bundle bundle) {
        String strA = a(bundle, "CLEVERTAP_IDENTIFIER");
        return !TextUtils.isEmpty(strA) ? strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP) : q.d;
    }

    boolean b() {
        return o;
    }

    public String c() {
        return f2483b;
    }

    String d() {
        return d;
    }

    String e() {
        return c;
    }

    public String f() {
        return i;
    }

    public String g() {
        return m;
    }

    public String i() {
        return p;
    }

    public String j() {
        return g;
    }

    String k() {
        return n;
    }

    public String[] l() {
        return this.a;
    }

    public String m() {
        return r;
    }

    public String n() {
        return q;
    }

    boolean o() {
        return f;
    }

    boolean p() {
        return k;
    }

    boolean q() {
        return j;
    }

    boolean s() {
        return l;
    }

    boolean t() {
        return f2484e;
    }
}
