package com.facebook.imagepipeline.k;

import android.graphics.Matrix;

/* JADX INFO: compiled from: JpegTranscoderUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final p1.b.d.c.f<Integer> a = p1.b.d.c.f.a(2, 7, 4, 5);

    public static int a(int i) {
        return Math.max(1, 8 / i);
    }

    public static float b(com.facebook.imagepipeline.common.d dVar, int i, int i2) {
        if (dVar == null) {
            return 1.0f;
        }
        float f = i;
        float f3 = i2;
        float fMax = Math.max(dVar.a / f, dVar.f2837b / f3);
        float f4 = f * fMax;
        float f5 = dVar.c;
        if (f4 > f5) {
            fMax = f5 / f;
        }
        float f6 = f3 * fMax;
        float f7 = dVar.c;
        return f6 > f7 ? f7 / f3 : fMax;
    }

    private static int c(com.facebook.imagepipeline.image.d dVar) {
        int iD = dVar.D();
        if (iD == 90 || iD == 180 || iD == 270) {
            return dVar.D();
        }
        return 0;
    }

    public static int d(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.image.d dVar) {
        int iIndexOf = a.indexOf(Integer.valueOf(dVar.p()));
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        int iE = eVar.g() ? 0 : eVar.e();
        p1.b.d.c.f<Integer> fVar = a;
        return fVar.get((iIndexOf + (iE / 90)) % fVar.size()).intValue();
    }

    public static int e(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.image.d dVar) {
        if (!eVar.f()) {
            return 0;
        }
        int iC = c(dVar);
        return eVar.g() ? iC : (iC + eVar.e()) % 360;
    }

    public static int f(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.image.d dVar2, boolean z) {
        if (!z || dVar == null) {
            return 8;
        }
        int iE = e(eVar, dVar2);
        int iD = a.contains(Integer.valueOf(dVar2.p())) ? d(eVar, dVar2) : 0;
        boolean z2 = iE == 90 || iE == 270 || iD == 5 || iD == 7;
        int iK = k(b(dVar, z2 ? dVar2.w() : dVar2.G(), z2 ? dVar2.G() : dVar2.w()), dVar.d);
        if (iK > 8) {
            return 8;
        }
        if (iK < 1) {
            return 1;
        }
        return iK;
    }

    public static Matrix g(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.e eVar) {
        if (a.contains(Integer.valueOf(dVar.p()))) {
            return h(d(eVar, dVar));
        }
        int iE = e(eVar, dVar);
        if (iE == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iE);
        return matrix;
    }

    private static Matrix h(int i) {
        Matrix matrix = new Matrix();
        if (i == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else if (i == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else {
            if (i != 5) {
                return null;
            }
            matrix.setRotate(90.0f);
            matrix.postScale(-1.0f, 1.0f);
        }
        return matrix;
    }

    public static boolean i(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static boolean j(int i) {
        return i >= 0 && i <= 270 && i % 90 == 0;
    }

    public static int k(float f, float f3) {
        return (int) (f3 + (f * 8.0f));
    }
}
