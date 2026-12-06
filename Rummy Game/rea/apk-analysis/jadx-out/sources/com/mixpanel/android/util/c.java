package com.mixpanel.android.util;

import android.util.Log;

/* JADX INFO: compiled from: MPLog.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static int a = 5;

    public static void a(String str, String str2) {
        if (h(3)) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (h(3)) {
            Log.d(str, str2, th);
        }
    }

    public static void c(String str, String str2) {
        if (h(6)) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (h(6)) {
            Log.e(str, str2, th);
        }
    }

    public static void e(String str, String str2) {
        if (h(4)) {
            Log.i(str, str2);
        }
    }

    public static void f(String str, String str2, Throwable th) {
        if (h(4)) {
            Log.i(str, str2, th);
        }
    }

    public static void g(int i) {
        a = i;
    }

    private static boolean h(int i) {
        return a <= i;
    }

    public static void i(String str, String str2) {
        if (h(2)) {
            Log.v(str, str2);
        }
    }

    public static void j(String str, String str2, Throwable th) {
        if (h(2)) {
            Log.v(str, str2, th);
        }
    }

    public static void k(String str, String str2) {
        if (h(5)) {
            Log.w(str, str2);
        }
    }
}
