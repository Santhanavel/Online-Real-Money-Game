package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.os.StatFs;

/* JADX INFO: compiled from: MemInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements w {
    private final ActivityManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StatFs f3253b;

    /* JADX INFO: compiled from: MemInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<Long> {
        a() {
            super(0);
        }

        public final long a() {
            return x.this.f3253b.getTotalBytes();
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Long c() {
            return Long.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: MemInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<Long> {
        b() {
            super(0);
        }

        public final long a() {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            x.this.a.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Long c() {
            return Long.valueOf(a());
        }
    }

    public x(ActivityManager activityManager, StatFs statFs, StatFs statFs2) {
        kotlin.u.d.l.e(activityManager, "activityManager");
        kotlin.u.d.l.e(statFs, "internalStorageStats");
        this.a = activityManager;
        this.f3253b = statFs;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.w
    public long a() {
        return ((Number) com.fingerprintjs.android.fingerprint.j.a.a(new a(), 0L)).longValue();
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.w
    public long b() {
        return ((Number) com.fingerprintjs.android.fingerprint.j.a.a(new b(), 0L)).longValue();
    }
}
