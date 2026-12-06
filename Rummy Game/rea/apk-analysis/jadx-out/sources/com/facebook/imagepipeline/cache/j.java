package com.facebook.imagepipeline.cache;

import android.app.ActivityManager;
import android.os.Build;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultBitmapMemoryCacheParamsSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements p1.b.d.c.n<t> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f2824b = TimeUnit.MINUTES.toMillis(5);
    private final ActivityManager a;

    public j(ActivityManager activityManager) {
        this.a = activityManager;
    }

    private int b() {
        int iMin = Math.min(this.a.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        if (Build.VERSION.SDK_INT < 11) {
            return 8388608;
        }
        return iMin / 4;
    }

    @Override // p1.b.d.c.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t get() {
        return new t(b(), 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, f2824b);
    }
}
