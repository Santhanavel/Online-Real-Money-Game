package com.facebook.react.common;

/* JADX INFO: compiled from: ClearableSynchronizedPool.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<T> implements androidx.core.util.e<T> {
    private final Object[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3012b = 0;

    public a(int i) {
        this.a = new Object[i];
    }

    @Override // androidx.core.util.e
    public synchronized boolean a(T t2) {
        if (this.f3012b == this.a.length) {
            return false;
        }
        this.a[this.f3012b] = t2;
        this.f3012b++;
        return true;
    }

    @Override // androidx.core.util.e
    public synchronized T b() {
        if (this.f3012b == 0) {
            return null;
        }
        int i = this.f3012b - 1;
        this.f3012b = i;
        T t2 = (T) this.a[i];
        this.a[i] = null;
        return t2;
    }

    public synchronized void c() {
        for (int i = 0; i < this.f3012b; i++) {
            this.a[i] = null;
        }
        this.f3012b = 0;
    }
}
