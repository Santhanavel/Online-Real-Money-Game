package com.google.android.gms.iid;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, a> f3637b;
    private static h c;
    private String a;

    static {
        f.b().a("gcm_check_for_different_iid_in_token", true);
        f3637b = new u.b.a();
        TimeUnit.DAYS.toMillis(7L);
    }

    private a(Context context, String str) {
        this.a = "";
        context.getApplicationContext();
        this.a = str;
    }

    public static synchronized a a(Context context, Bundle bundle) {
        a aVar;
        String string = bundle == null ? "" : bundle.getString("subtype");
        if (string == null) {
            string = "";
        }
        Context applicationContext = context.getApplicationContext();
        if (c == null) {
            String packageName = applicationContext.getPackageName();
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 73);
            sb.append("Instance ID SDK is deprecated, ");
            sb.append(packageName);
            sb.append(" should update to use Firebase Instance ID");
            Log.w("InstanceID", sb.toString());
            c = new h(applicationContext);
            new e(applicationContext);
        }
        Integer.toString(b(applicationContext));
        aVar = f3637b.get(string);
        if (aVar == null) {
            aVar = new a(applicationContext, string);
            f3637b.put(string, aVar);
        }
        return aVar;
    }

    static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            String strValueOf = String.valueOf(e2);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(strValueOf);
            Log.w("InstanceID", sb.toString());
            return 0;
        }
    }

    public static h d() {
        return c;
    }

    final void c() {
        c.c(this.a);
    }
}
