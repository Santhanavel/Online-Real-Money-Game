package com.facebook.imagepipeline.nativecode;

/* JADX INFO: compiled from: WebpTranscoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static e a;

    static {
        try {
            a = (e) Class.forName("com.facebook.imagepipeline.nativecode.WebpTranscoderImpl").newInstance();
        } catch (Throwable unused) {
        }
    }

    public static e a() {
        return a;
    }
}
