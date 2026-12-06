package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class l {
    private static volatile int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, o> f629a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5492b = -1;

    public static int a() {
        if (a == 0) {
            try {
                int i = 1;
                if (!((TextUtils.isEmpty(m436a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m436a("ro.miui.ui.version.name"))) ? false : true)) {
                    i = 2;
                }
                a = i;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                a = 0;
            }
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
        }
        return a;
    }

    public static int a(Context context) {
        String strM436a = m436a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM436a) || !TextUtils.isDigitsOnly(strM436a)) {
            return 0;
        }
        return Integer.parseInt(strM436a);
    }

    public static o a(String str) {
        o oVarB = b(str);
        return oVarB == null ? o.Global : oVarB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m435a() {
        int iA = r.a();
        if (!m438a() || iA <= 0) {
            return "";
        }
        if (iA < 2) {
            return "alpha";
        }
        return iA < 3 ? "development" : "stable";
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toString() + " " + a(intent.getExtras());
    }

    public static String a(Bundle bundle) {
        String strA;
        StringBuilder sb = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb.append("null");
        } else {
            boolean z = true;
            for (String str : bundle.keySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append('=');
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    strA = Arrays.toString((int[]) obj);
                } else if (obj instanceof byte[]) {
                    strA = Arrays.toString((byte[]) obj);
                } else if (obj instanceof boolean[]) {
                    strA = Arrays.toString((boolean[]) obj);
                } else if (obj instanceof short[]) {
                    strA = Arrays.toString((short[]) obj);
                } else if (obj instanceof long[]) {
                    strA = Arrays.toString((long[]) obj);
                } else if (obj instanceof float[]) {
                    strA = Arrays.toString((float[]) obj);
                } else if (obj instanceof double[]) {
                    strA = Arrays.toString((double[]) obj);
                } else if (obj instanceof String[]) {
                    strA = Arrays.toString((String[]) obj);
                } else if (obj instanceof CharSequence[]) {
                    strA = Arrays.toString((CharSequence[]) obj);
                } else if (obj instanceof Parcelable[]) {
                    strA = Arrays.toString((Parcelable[]) obj);
                } else {
                    if (obj instanceof Bundle) {
                        strA = a((Bundle) obj);
                    } else {
                        sb.append(obj);
                    }
                    z = false;
                }
                sb.append(strA);
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m436a(String str) {
        try {
            try {
                return (String) am.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to get property. " + e2);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m437a() {
        if (f629a != null) {
            return;
        }
        HashMap map = new HashMap();
        f629a = map;
        map.put("FI", o.Europe);
        f629a.put("SE", o.Europe);
        f629a.put("NO", o.Europe);
        f629a.put("FO", o.Europe);
        f629a.put("EE", o.Europe);
        f629a.put("LV", o.Europe);
        f629a.put("LT", o.Europe);
        f629a.put("BY", o.Europe);
        f629a.put("MD", o.Europe);
        f629a.put("UA", o.Europe);
        f629a.put("PL", o.Europe);
        f629a.put("CZ", o.Europe);
        f629a.put("SK", o.Europe);
        f629a.put("HU", o.Europe);
        f629a.put("DE", o.Europe);
        f629a.put("AT", o.Europe);
        f629a.put("CH", o.Europe);
        f629a.put("LI", o.Europe);
        f629a.put("GB", o.Europe);
        f629a.put("IE", o.Europe);
        f629a.put("NL", o.Europe);
        f629a.put("BE", o.Europe);
        f629a.put("LU", o.Europe);
        f629a.put("FR", o.Europe);
        f629a.put("RO", o.Europe);
        f629a.put("BG", o.Europe);
        f629a.put("RS", o.Europe);
        f629a.put("MK", o.Europe);
        f629a.put("AL", o.Europe);
        f629a.put("GR", o.Europe);
        f629a.put("SI", o.Europe);
        f629a.put("HR", o.Europe);
        f629a.put("IT", o.Europe);
        f629a.put("SM", o.Europe);
        f629a.put("MT", o.Europe);
        f629a.put("ES", o.Europe);
        f629a.put("PT", o.Europe);
        f629a.put("AD", o.Europe);
        f629a.put("CY", o.Europe);
        f629a.put("DK", o.Europe);
        f629a.put("IS", o.Europe);
        f629a.put("RU", o.Russia);
        f629a.put("IN", o.India);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m438a() {
        return a() == 1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m439a(Context context) {
        return context != null && m440a(context.getPackageName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m440a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static o b(String str) {
        m437a();
        return f629a.get(str.toUpperCase());
    }

    public static String b() {
        String strA = q.a("ro.miui.region", "");
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("ro.vendor.oplus.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = m441b(q.a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = q.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("get region from system, region = " + strA);
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String country = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m28a("locale.default.country = " + country);
        return country;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static String m441b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m442b() {
        if (f5492b < 0) {
            f5492b = !d() ? 1 : 0;
        }
        return f5492b > 0;
    }

    public static String c() {
        return m436a("ro.miui.ui.version.name");
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m443c() {
        return true;
    }

    public static boolean d() {
        String strA = "";
        try {
            strA = q.a("ro.miui.ui.version.code", "");
        } catch (Exception unused) {
        }
        return !TextUtils.isEmpty(strA);
    }
}
