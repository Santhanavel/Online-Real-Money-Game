package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: ConfigurationChecker.java */
/* JADX INFO: loaded from: classes2.dex */
class b {
    public static String a = "MixpanelAPI.ConfigurationChecker";

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        if (packageManager == null || packageName == null) {
            com.mixpanel.android.util.c.k(a, "Can't check configuration when using a Context with null packageManager or packageName");
            return false;
        }
        if (packageManager.checkPermission("android.permission.INTERNET", packageName) == 0) {
            return true;
        }
        com.mixpanel.android.util.c.k(a, "Package does not have permission android.permission.INTERNET - Mixpanel will not work at all!");
        com.mixpanel.android.util.c.e(a, "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"android.permission.INTERNET\" />");
        return false;
    }
}
