package com.facebook.cache.common;

/* JADX INFO: compiled from: NoOpCacheErrorLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements CacheErrorLogger {
    private static e a;

    private e() {
    }

    public static synchronized e b() {
        if (a == null) {
            a = new e();
        }
        return a;
    }

    @Override // com.facebook.cache.common.CacheErrorLogger
    public void a(CacheErrorLogger.CacheErrorCategory cacheErrorCategory, Class<?> cls, String str, Throwable th) {
    }
}
