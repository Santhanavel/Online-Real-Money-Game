package com.facebook.imagepipeline.memory;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LruBucketsPoolBackend.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class s<T> implements a0<T> {
    private final Set<T> a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<T> f2879b = new g<>();

    private T c(T t2) {
        if (t2 != null) {
            synchronized (this) {
                this.a.remove(t2);
            }
        }
        return t2;
    }

    @Override // com.facebook.imagepipeline.memory.a0
    public T b() {
        T tF = this.f2879b.f();
        c(tF);
        return tF;
    }

    @Override // com.facebook.imagepipeline.memory.a0
    public T get(int i) {
        T tA = this.f2879b.a(i);
        c(tA);
        return tA;
    }

    @Override // com.facebook.imagepipeline.memory.a0
    public void put(T t2) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.a.add(t2);
        }
        if (zAdd) {
            this.f2879b.e(a(t2), t2);
        }
    }
}
