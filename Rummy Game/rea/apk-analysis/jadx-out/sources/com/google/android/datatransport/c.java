package com.google.android.datatransport;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class c<T> {
    public static <T> c<T> d(T t2) {
        return new a(null, t2, Priority.DEFAULT);
    }

    public static <T> c<T> e(T t2) {
        return new a(null, t2, Priority.HIGHEST);
    }

    public abstract Integer a();

    public abstract T b();

    public abstract Priority c();
}
