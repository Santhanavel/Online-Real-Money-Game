package com.bumptech.glide.p;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {
    private final Map<T, a<Y>> a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2401b;
    private long c;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {
        final Y a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2402b;

        a(Y y, int i) {
            this.a = y;
            this.f2402b = i;
        }
    }

    public g(long j) {
        this.f2401b = j;
    }

    private void f() {
        m(this.f2401b);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t2) {
        a<Y> aVar;
        aVar = this.a.get(t2);
        return aVar != null ? aVar.a : null;
    }

    public synchronized long h() {
        return this.f2401b;
    }

    protected int i(Y y) {
        return 1;
    }

    protected void j(T t2, Y y) {
    }

    public synchronized Y k(T t2, Y y) {
        int i = i(y);
        long j = i;
        if (j >= this.f2401b) {
            j(t2, y);
            return null;
        }
        if (y != null) {
            this.c += j;
        }
        a<Y> aVarPut = this.a.put(t2, y == null ? null : new a<>(y, i));
        if (aVarPut != null) {
            this.c -= (long) aVarPut.f2402b;
            if (!aVarPut.a.equals(y)) {
                j(t2, aVarPut.a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.a : null;
    }

    public synchronized Y l(T t2) {
        a<Y> aVarRemove = this.a.remove(t2);
        if (aVarRemove == null) {
            return null;
        }
        this.c -= (long) aVarRemove.f2402b;
        return aVarRemove.a;
    }

    protected synchronized void m(long j) {
        while (this.c > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.c -= (long) value.f2402b;
            T key = next.getKey();
            it.remove();
            j(key, value.a);
        }
    }
}
