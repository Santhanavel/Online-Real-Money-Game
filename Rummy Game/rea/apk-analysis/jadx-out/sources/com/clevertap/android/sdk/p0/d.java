package com.clevertap.android.sdk.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.f;

/* JADX INFO: compiled from: PackageUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static boolean a(Context context) {
        try {
            Class.forName("com.google.android.gms.common.GooglePlayServicesUtil");
            return f.h().i(context) == 0;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        return c(context, "com.android.vending") || c(context, "com.google.market");
    }

    private static boolean c(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
