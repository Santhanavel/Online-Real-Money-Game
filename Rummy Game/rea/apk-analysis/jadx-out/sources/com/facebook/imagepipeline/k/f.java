package com.facebook.imagepipeline.k;

import com.facebook.imagepipeline.c.m;

/* JADX INFO: compiled from: MultiImageTranscoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2851b;
    private final d c;
    private final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2852e;

    public f(int i, boolean z, d dVar, Integer num, boolean z2) {
        this.a = i;
        this.f2851b = z;
        this.c = dVar;
        this.d = num;
        this.f2852e = z2;
    }

    private c a(p1.b.h.c cVar, boolean z) {
        d dVar = this.c;
        if (dVar == null) {
            return null;
        }
        return dVar.createImageTranscoder(cVar, z);
    }

    private c b(p1.b.h.c cVar, boolean z) {
        Integer num = this.d;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return c(cVar, z);
        }
        if (iIntValue == 1) {
            return d(cVar, z);
        }
        throw new IllegalArgumentException("Invalid ImageTranscoderType");
    }

    private c c(p1.b.h.c cVar, boolean z) {
        return com.facebook.imagepipeline.nativecode.c.a(this.a, this.f2851b, this.f2852e).createImageTranscoder(cVar, z);
    }

    private c d(p1.b.h.c cVar, boolean z) {
        return new h(this.a).createImageTranscoder(cVar, z);
    }

    @Override // com.facebook.imagepipeline.k.d
    public c createImageTranscoder(p1.b.h.c cVar, boolean z) {
        c cVarA = a(cVar, z);
        if (cVarA == null) {
            cVarA = b(cVar, z);
        }
        if (cVarA == null && m.a()) {
            cVarA = c(cVar, z);
        }
        return cVarA == null ? d(cVar, z) : cVarA;
    }
}
