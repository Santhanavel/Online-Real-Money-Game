package com.facebook.common.references;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: OOMSoftReference.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> {
    SoftReference<T> a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SoftReference<T> f2685b = null;
    SoftReference<T> c = null;

    public void a() {
        SoftReference<T> softReference = this.a;
        if (softReference != null) {
            softReference.clear();
            this.a = null;
        }
        SoftReference<T> softReference2 = this.f2685b;
        if (softReference2 != null) {
            softReference2.clear();
            this.f2685b = null;
        }
        SoftReference<T> softReference3 = this.c;
        if (softReference3 != null) {
            softReference3.clear();
            this.c = null;
        }
    }

    public T b() {
        SoftReference<T> softReference = this.a;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public void c(T t2) {
        this.a = new SoftReference<>(t2);
        this.f2685b = new SoftReference<>(t2);
        this.c = new SoftReference<>(t2);
    }
}
