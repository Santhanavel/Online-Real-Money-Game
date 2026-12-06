package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.internal.y1;
import com.google.android.gms.common.util.j;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static final int a = g.GOOGLE_PLAY_SERVICES_VERSION_CODE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f3559b = new f();

    f() {
    }

    public static f h() {
        return f3559b;
    }

    public void a(Context context) {
        g.cancelAvailabilityErrorNotifications(context);
    }

    public int b(Context context) {
        return g.getApkVersion(context);
    }

    @Deprecated
    public Intent c(int i) {
        return d(null, i, null);
    }

    public Intent d(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            return y1.c("com.google.android.gms");
        }
        if (context != null && j.e(context)) {
            return y1.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(a);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (context != null) {
            try {
                sb.append(com.google.android.gms.common.l.c.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return y1.b("com.google.android.gms", sb.toString());
    }

    public PendingIntent e(Context context, int i, int i2) {
        return f(context, i, i2, null);
    }

    public PendingIntent f(Context context, int i, int i2, String str) {
        Intent intentD = d(context, i, str);
        if (intentD == null) {
            return null;
        }
        return p1.c.a.c.b.f.d.a(context, i2, intentD, p1.c.a.c.b.f.d.a | 134217728);
    }

    public String g(int i) {
        return g.getErrorString(i);
    }

    public int i(Context context) {
        return j(context, a);
    }

    public int j(Context context, int i) {
        int iIsGooglePlayServicesAvailable = g.isGooglePlayServicesAvailable(context, i);
        if (g.isPlayServicesPossiblyUpdating(context, iIsGooglePlayServicesAvailable)) {
            return 18;
        }
        return iIsGooglePlayServicesAvailable;
    }

    public boolean k(Context context, int i) {
        return g.isPlayServicesPossiblyUpdating(context, i);
    }

    public boolean l(Context context, String str) {
        return g.zza(context, str);
    }

    public boolean m(int i) {
        return g.isUserRecoverableError(i);
    }

    public void n(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        g.ensurePlayServicesAvailable(context, i);
    }
}
