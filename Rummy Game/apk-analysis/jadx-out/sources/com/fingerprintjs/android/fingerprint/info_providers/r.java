package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;

/* JADX INFO: compiled from: GpuInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements q {
    private final ActivityManager a;

    /* JADX INFO: compiled from: GpuInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String glEsVersion = r.this.a.getDeviceConfigurationInfo().getGlEsVersion();
            kotlin.u.d.l.d(glEsVersion, "activityManager.deviceConfigurationInfo.glEsVersion");
            return glEsVersion;
        }
    }

    public r(ActivityManager activityManager) {
        kotlin.u.d.l.e(activityManager, "activityManager");
        this.a = activityManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.q
    public String a() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(), "");
    }
}
