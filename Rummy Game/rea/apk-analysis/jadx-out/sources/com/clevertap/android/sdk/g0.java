package com.clevertap.android.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: StorageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    static boolean a(Context context, String str, boolean z) {
        return g(context).getBoolean(str, z);
    }

    static boolean b(Context context, n nVar, String str) {
        if (!nVar.s()) {
            return a(context, t(nVar, str), false);
        }
        boolean zA = a(context, t(nVar, str), false);
        return !zA ? a(context, str, false) : zA;
    }

    public static int c(Context context, String str, int i) {
        return g(context).getInt(str, i);
    }

    public static int d(Context context, n nVar, String str, int i) {
        if (!nVar.s()) {
            return c(context, t(nVar, str), i);
        }
        int iC = c(context, t(nVar, str), -1000);
        return iC != -1000 ? iC : c(context, str, i);
    }

    static long e(Context context, String str, String str2, long j) {
        return h(context, str).getLong(str2, j);
    }

    public static long f(Context context, n nVar, String str, int i, String str2) {
        if (!nVar.s()) {
            return e(context, str2, t(nVar, str), i);
        }
        long jE = e(context, str2, t(nVar, str), -1000L);
        return jE != -1000 ? jE : e(context, str2, str, i);
    }

    public static SharedPreferences g(Context context) {
        return h(context, null);
    }

    public static SharedPreferences h(Context context, String str) {
        String str2 = "WizRocket";
        if (str != null) {
            str2 = "WizRocket_" + str;
        }
        return context.getSharedPreferences(str2, 0);
    }

    public static String i(Context context, String str, String str2) {
        return g(context).getString(str, str2);
    }

    static String j(Context context, String str, String str2, String str3) {
        return h(context, str).getString(str2, str3);
    }

    public static String k(Context context, n nVar, String str, String str2) {
        if (!nVar.s()) {
            return i(context, t(nVar, str), str2);
        }
        String strI = i(context, t(nVar, str), str2);
        return strI != null ? strI : i(context, str, str2);
    }

    public static void l(SharedPreferences.Editor editor) {
        try {
            editor.apply();
        } catch (Throwable th) {
            d0.q("CRITICAL: Failed to persist shared preferences!", th);
        }
    }

    public static void m(SharedPreferences.Editor editor) {
        try {
            editor.commit();
        } catch (Throwable th) {
            d0.q("CRITICAL: Failed to persist shared preferences!", th);
        }
    }

    static void n(Context context, String str, boolean z) {
        l(g(context).edit().putBoolean(str, z));
    }

    public static void o(Context context, String str, int i) {
        l(g(context).edit().putInt(str, i));
    }

    public static void p(Context context, n nVar, String str, String str2) {
        l(g(context).edit().putString(t(nVar, str), str2));
    }

    public static void q(Context context, String str, String str2) {
        l(g(context).edit().putString(str, str2));
    }

    public static void r(Context context, String str, String str2) {
        m(g(context).edit().putString(str, str2));
    }

    public static void s(Context context, String str) {
        l(g(context).edit().remove(str));
    }

    public static String t(n nVar, String str) {
        return str + Constants.COLON_SEPARATOR + nVar.d();
    }
}
