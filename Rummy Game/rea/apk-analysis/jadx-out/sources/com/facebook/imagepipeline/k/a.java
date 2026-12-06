package com.facebook.imagepipeline.k;

import p1.b.d.c.k;

/* JADX INFO: compiled from: DownsampleUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static float a(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.image.d dVar2) {
        k.b(Boolean.valueOf(com.facebook.imagepipeline.image.d.N(dVar2)));
        if (dVar == null || dVar.f2837b <= 0 || dVar.a <= 0 || dVar2.G() == 0 || dVar2.w() == 0) {
            return 1.0f;
        }
        int iD = d(eVar, dVar2);
        boolean z = iD == 90 || iD == 270;
        int iW = z ? dVar2.w() : dVar2.G();
        int iG = z ? dVar2.G() : dVar2.w();
        float f = dVar.a / iW;
        float f3 = dVar.f2837b / iG;
        float fMax = Math.max(f, f3);
        p1.b.d.d.a.A("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(dVar.a), Integer.valueOf(dVar.f2837b), Integer.valueOf(iW), Integer.valueOf(iG), Float.valueOf(f), Float.valueOf(f3), Float.valueOf(fMax));
        return fMax;
    }

    public static int b(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.image.d dVar2, int i) {
        if (!com.facebook.imagepipeline.image.d.N(dVar2)) {
            return 1;
        }
        float fA = a(eVar, dVar, dVar2);
        int iF = dVar2.x() == p1.b.h.b.a ? f(fA) : e(fA);
        int iMax = Math.max(dVar2.w(), dVar2.G());
        float f = dVar != null ? dVar.c : i;
        while (iMax / iF > f) {
            iF = dVar2.x() == p1.b.h.b.a ? iF * 2 : iF + 1;
        }
        return iF;
    }

    public static int c(com.facebook.imagepipeline.image.d dVar, int i, int i2) {
        int iE = dVar.E();
        while ((((dVar.G() * dVar.w()) * i) / iE) / iE > i2) {
            iE *= 2;
        }
        return iE;
    }

    private static int d(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.image.d dVar) {
        if (!eVar.g()) {
            return 0;
        }
        int iD = dVar.D();
        k.b(Boolean.valueOf(iD == 0 || iD == 90 || iD == 180 || iD == 270));
        return iD;
    }

    public static int e(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            double d = i;
            if ((1.0d / d) + ((1.0d / (Math.pow(d, 2.0d) - d)) * 0.3333333432674408d) <= f) {
                return i - 1;
            }
            i++;
        }
    }

    public static int f(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            int i2 = i * 2;
            double d = 1.0d / ((double) i2);
            if (d + (0.3333333432674408d * d) <= f) {
                return i;
            }
            i = i2;
        }
    }
}
