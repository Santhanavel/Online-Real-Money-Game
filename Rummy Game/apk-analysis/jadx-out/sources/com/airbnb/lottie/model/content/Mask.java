package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes.dex */
public class Mask {
    private final MaskMode a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.i.h f2038b;
    private final com.airbnb.lottie.model.i.d c;
    private final boolean d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, com.airbnb.lottie.model.i.h hVar, com.airbnb.lottie.model.i.d dVar, boolean z) {
        this.a = maskMode;
        this.f2038b = hVar;
        this.c = dVar;
        this.d = z;
    }

    public MaskMode a() {
        return this.a;
    }

    public com.airbnb.lottie.model.i.h b() {
        return this.f2038b;
    }

    public com.airbnb.lottie.model.i.d c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
