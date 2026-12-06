package me.furtado.smsretriever;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.e;

/* JADX INFO: compiled from: GooglePlayServicesHelper.java */
/* JADX INFO: loaded from: classes4.dex */
final class a {
    static boolean a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode >= 10200000;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static boolean b(Context context) {
        int i = e.r().i(context);
        return (i == 1 || i == 3 || i == 9) ? false : true;
    }
}
