package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T> {
    private final T a;

    private c() {
        this.a = null;
    }

    public static <T> c<T> a() {
        return new c<>();
    }

    public static <T> c<T> b(T t2) {
        return t2 == null ? a() : e(t2);
    }

    public static <T> c<T> e(T t2) {
        return new c<>(t2);
    }

    public T c() {
        T t2 = this.a;
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean d() {
        return this.a != null;
    }

    private c(T t2) {
        if (t2 != null) {
            this.a = t2;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
