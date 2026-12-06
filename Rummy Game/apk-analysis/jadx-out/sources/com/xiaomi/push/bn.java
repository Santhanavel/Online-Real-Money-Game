package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes3.dex */
public final class bn {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f206a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String f207a = XMJobService.class.getCanonicalName();
    private static int a = 0;

    interface a {
        void a();

        void a(boolean z);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean mo215a();
    }

    public static synchronized void a() {
        if (f206a == null) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] stop alarm.");
        f206a.a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    public static void a(Context context) {
        bo boVar;
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            boVar = new bo(applicationContext);
        } else {
            int i = 0;
            try {
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4);
                if (packageInfo.services != null) {
                    ServiceInfo[] serviceInfoArr = packageInfo.services;
                    int length = serviceInfoArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i < length) {
                            try {
                                ServiceInfo serviceInfo = serviceInfoArr[i];
                                if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                    if (f207a.equals(serviceInfo.name)) {
                                        i2 = 1;
                                    } else {
                                        try {
                                            if (f207a.equals(r.a(applicationContext, serviceInfo.name).getSuperclass().getCanonicalName())) {
                                                i2 = 1;
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                if (f207a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                    i = 1;
                                    break;
                                }
                                i++;
                            } catch (Exception e2) {
                                e = e2;
                                i = i2;
                                com.xiaomi.channel.commonutils.logger.b.m28a("check service err : " + e.getMessage());
                            }
                        }
                        i = i2;
                        break;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
            if (i == 0 && r.m447a(applicationContext)) {
                throw new RuntimeException("Should export service: " + f207a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
            }
            int i3 = Build.VERSION.SDK_INT;
            boVar = new bo(applicationContext);
        }
        f206a = boVar;
    }

    public static synchronized void a(Context context, int i) {
        int i2 = a;
        if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
            if (i == 2) {
                a = 2;
            } else {
                a = 0;
            }
        }
        if (i2 != a && a == 2) {
            a();
            f206a = new bq(context);
        }
    }

    public static synchronized void a(boolean z) {
        if (f206a == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("timer is not initialized");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] register alarm. (" + z + ")");
        f206a.a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m214a() {
        if (f206a == null) {
            return false;
        }
        return f206a.mo215a();
    }
}
