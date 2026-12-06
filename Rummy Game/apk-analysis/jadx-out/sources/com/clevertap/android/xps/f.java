package com.clevertap.android.xps;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.n;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.List;

/* JADX INFO: compiled from: XiaomiSdkHandler.java */
/* JADX INFO: loaded from: classes.dex */
class f implements b {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2662b;
    private final n c;
    private e0 d;

    f(Context context, n nVar) {
        this.a = context.getApplicationContext();
        this.c = nVar;
        this.d = e0.h(context);
        d();
    }

    private void d() {
        if (f(this.a.getPackageName())) {
            try {
                e(b(), c());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.clevertap.android.xps.b
    public String a() {
        if (!this.f2662b) {
            d();
        }
        String regId = null;
        try {
            regId = MiPushClient.getRegId(this.a);
            this.c.y("PushProvider", g.a + "Xiaomi Token Success- " + regId);
            return regId;
        } catch (Throwable unused) {
            this.c.y("PushProvider", g.a + "Xiaomi Token Failed");
            return regId;
        }
    }

    public String b() {
        return this.d.m();
    }

    public String c() {
        return this.d.n();
    }

    public void e(String str, String str2) throws RegistrationException {
        try {
            MiPushClient.registerPush(this.a, str, str2);
            this.f2662b = true;
            this.c.y("PushProvider", g.a + "Xiaomi Registeration success for appId-" + str + " and appKey-" + str2);
        } catch (Throwable unused) {
            this.f2662b = false;
            this.c.y("PushProvider", g.a + "Xiaomi Registration failed for appId-" + str + " appKey-" + str2);
            throw new RegistrationException("Registration failed for appId " + str + " and appKey " + str2);
        }
    }

    boolean f(String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.a.getSystemService("activity")).getRunningAppProcesses();
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid && str.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.clevertap.android.xps.b
    public boolean isAvailable() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(c())) ? false : true;
    }
}
