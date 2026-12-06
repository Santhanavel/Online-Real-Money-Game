package com.google.android.gms.common.l;

import android.content.Context;
import com.google.android.gms.common.util.m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3612b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = a;
        if (context2 != null && (bool = f3612b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f3612b = null;
        if (m.h()) {
            f3612b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f3612b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f3612b = Boolean.FALSE;
            }
        }
        a = applicationContext;
        return f3612b.booleanValue();
    }
}
