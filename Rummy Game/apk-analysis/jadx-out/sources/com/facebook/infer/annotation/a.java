package com.facebook.infer.annotation;

/* JADX INFO: compiled from: Assertions.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(boolean z) {
        if (!z) {
            throw new AssertionError();
        }
    }

    public static void b(boolean z, String str) {
        if (!z) {
            throw new AssertionError(str);
        }
    }

    public static <T> T c(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw new AssertionError();
    }

    public static <T> T d(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new AssertionError(str);
    }

    public static <T> T e(T t2) {
        return t2;
    }
}
