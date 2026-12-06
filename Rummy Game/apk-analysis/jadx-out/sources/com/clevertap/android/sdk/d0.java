package com.clevertap.android.sdk;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    private int a;

    d0(int i) {
        this.a = i;
    }

    public static void a(String str) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap", str);
        }
    }

    public static void b(String str, String str2) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap:" + str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap:" + str, str2, th);
        }
    }

    public static void d(String str, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap", str, th);
        }
    }

    private int h() {
        return this.a;
    }

    private static int i() {
        return CleverTapAPI.R();
    }

    public static void j(String str) {
        if (i() >= CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.i("CleverTap", str);
        }
    }

    public static void k(String str, Throwable th) {
        if (i() >= CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.i("CleverTap", str, th);
        }
    }

    public static void n(String str) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap", str);
        }
    }

    public static void o(String str, String str2) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap:" + str, str2);
        }
    }

    public static void p(String str, String str2, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap:" + str, str2, th);
        }
    }

    public static void q(String str, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap", str, th);
        }
    }

    public void e(String str) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap", str);
        }
    }

    public void f(String str, String str2) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            if (str2.length() <= 4000) {
                Log.d("CleverTap:" + str, str2);
                return;
            }
            Log.d("CleverTap:" + str, str2.substring(0, 4000));
            f(str, str2.substring(4000));
        }
    }

    public void g(String str, String str2, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.d("CleverTap:" + str, str2, th);
        }
    }

    public void l(String str) {
        if (h() >= CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.i("CleverTap", str);
        }
    }

    public void m(String str, String str2) {
        if (h() >= CleverTapAPI.LogLevel.INFO.intValue()) {
            Log.i("CleverTap:" + str, str2);
        }
    }

    public void r(String str) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap", str);
        }
    }

    public void s(String str, String str2) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            if (str2.length() <= 4000) {
                Log.v("CleverTap:" + str, str2);
                return;
            }
            Log.v("CleverTap:" + str, str2.substring(0, 4000));
            s(str, str2.substring(4000));
        }
    }

    public void t(String str, String str2, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap:" + str, str2, th);
        }
    }

    public void u(String str, Throwable th) {
        if (i() > CleverTapAPI.LogLevel.DEBUG.intValue()) {
            Log.v("CleverTap", str, th);
        }
    }
}
