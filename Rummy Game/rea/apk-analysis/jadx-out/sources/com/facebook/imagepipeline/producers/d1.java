package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: ThumbnailSizeChecker.java */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public static int a(int i) {
        return (int) (i * 1.3333334f);
    }

    public static boolean b(int i, int i2, com.facebook.imagepipeline.common.d dVar) {
        if (dVar == null) {
            return ((float) a(i)) >= 2048.0f && a(i2) >= 2048;
        }
        return a(i) >= dVar.a && a(i2) >= dVar.f2837b;
    }

    public static boolean c(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.d dVar2) {
        if (dVar == null) {
            return false;
        }
        int iD = dVar.D();
        return (iD == 90 || iD == 270) ? b(dVar.w(), dVar.G(), dVar2) : b(dVar.G(), dVar.w(), dVar2);
    }
}
