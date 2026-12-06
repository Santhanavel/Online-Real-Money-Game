package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements b<T>, com.google.android.datatransport.runtime.w.a<T> {
    private final T a;

    private c(T t2) {
        this.a = t2;
    }

    public static <T> b<T> a(T t2) {
        d.c(t2, "instance cannot be null");
        return new c(t2);
    }

    @Override // javax.inject.Provider
    public T get() {
        return this.a;
    }
}
