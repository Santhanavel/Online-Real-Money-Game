package com.google.firebase.perf.util;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.recyclerview.widget.RecyclerView;
import okhttp3.x;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static Boolean a;

    public static void a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean b(Context context) {
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            com.google.firebase.perf.g.a.e().a("No perf logcat meta data found " + e2.getMessage());
            return false;
        }
    }

    public static int c(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j < -2147483648L ? RecyclerView.UNDEFINED_DURATION : (int) j;
    }

    public static String d(String str) {
        x xVarL = x.l(str);
        if (xVarL == null) {
            return str;
        }
        x.a aVarJ = xVarL.j();
        aVarJ.x("");
        aVarJ.j("");
        aVarJ.n(null);
        aVarJ.d(null);
        return aVarJ.toString();
    }

    public static String e(String str, int i) {
        int iLastIndexOf;
        if (str.length() <= i) {
            return str;
        }
        if (str.charAt(i) == '/') {
            return str.substring(0, i);
        }
        x xVarL = x.l(str);
        if (xVarL == null) {
            return str.substring(0, i);
        }
        return (xVarL.d().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i + (-1))) < 0) ? str.substring(0, i) : str.substring(0, iLastIndexOf);
    }
}
