package com.facebook.imagepipeline.cache;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultEncodedMemoryCacheParamsSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements p1.b.d.c.n<t> {
    private static final long a = TimeUnit.MINUTES.toMillis(5);

    private int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 1048576;
        }
        return iMin < 33554432 ? 2097152 : 4194304;
    }

    @Override // p1.b.d.c.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t get() {
        int iB = b();
        return new t(iB, Integer.MAX_VALUE, iB, Integer.MAX_VALUE, iB / 8, a);
    }
}
