package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes2.dex */
public class SoftAssertions {
    public static void assertCondition(boolean z, String str) {
        if (z) {
            return;
        }
        ReactSoftException.logSoftException("SoftAssertions", new AssertionException(str));
    }

    public static <T> T assertNotNull(T t2) {
        if (t2 == null) {
            ReactSoftException.logSoftException("SoftAssertions", new AssertionException("Expected object to not be null!"));
        }
        return t2;
    }

    public static void assertUnreachable(String str) {
        ReactSoftException.logSoftException("SoftAssertions", new AssertionException(str));
    }
}
