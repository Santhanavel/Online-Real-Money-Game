package com.facebook.imagepipeline.decoder;

/* JADX INFO: loaded from: classes.dex */
public class DecodeException extends RuntimeException {
    private final com.facebook.imagepipeline.image.d a;

    public DecodeException(String str, com.facebook.imagepipeline.image.d dVar) {
        super(str);
        this.a = dVar;
    }

    public com.facebook.imagepipeline.image.d a() {
        return this.a;
    }
}
