package com.airbnb.lottie.model;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f2064b = new f();
    private final u.b.e<String, com.airbnb.lottie.e> a = new u.b.e<>(20);

    f() {
    }

    public static f b() {
        return f2064b;
    }

    public com.airbnb.lottie.e a(String str) {
        if (str == null) {
            return null;
        }
        return this.a.c(str);
    }

    public void c(String str, com.airbnb.lottie.e eVar) {
        if (str == null) {
            return;
        }
        this.a.d(str, eVar);
    }
}
