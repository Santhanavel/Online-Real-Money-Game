package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f626a = {"--", "a-", "u-", "v-", "o-", "g-"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5491b;
    private static String c;

    @TargetApi(17)
    public static int a() {
        Object objA = am.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objA == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objA)).intValue();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m432a() {
        String[] strArr = f626a;
        return 5 >= strArr.length ? strArr[0] : strArr[5];
    }

    public static String a(Context context) {
        if (f5491b == null) {
            f5491b = m432a() + aq.b(c(context));
        }
        return f5491b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m433a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public static boolean a(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo = (PackageInfo) am.a((Object) context.getPackageManager(), "getPackageInfoAsUser", str, 0, 999);
        if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
            int i = applicationInfo.flags;
            if ((i & 2097152) != 2097152 || (i & 8388608) == 8388608) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f626a) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String b(Context context) {
        try {
            return j.a(context).a();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("failure to get gaid:" + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m434b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    public static String c(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        try {
            a = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m28a("failure to get androidId: " + th);
        }
        return a;
    }

    public static synchronized String d(Context context) {
        if (c != null) {
            return c;
        }
        String strB = aq.b(c(context));
        c = strB;
        return strB;
    }

    public static synchronized String e(Context context) {
        return aq.b(c(context));
    }
}
