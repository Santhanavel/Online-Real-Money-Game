package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m7 {
    static int a(byte[] bArr, int i, l7 l7Var) throws zzkm {
        int iJ = j(bArr, i, l7Var);
        int i2 = l7Var.a;
        if (i2 < 0) {
            throw zzkm.d();
        }
        if (i2 > bArr.length - iJ) {
            throw zzkm.f();
        }
        if (i2 == 0) {
            l7Var.c = w7.f3795b;
            return iJ;
        }
        l7Var.c = w7.q(bArr, iJ, i2);
        return iJ + i2;
    }

    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(ia iaVar, byte[] bArr, int i, int i2, int i3, l7 l7Var) throws IOException {
        aa aaVar = (aa) iaVar;
        Object objF = aaVar.f();
        int iD = aaVar.D(objF, bArr, i, i2, i3, l7Var);
        aaVar.a(objF);
        l7Var.c = objF;
        return iD;
    }

    static int d(ia iaVar, byte[] bArr, int i, int i2, l7 l7Var) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, l7Var);
            i3 = l7Var.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzkm.f();
        }
        Object objF = iaVar.f();
        int i5 = i3 + i4;
        iaVar.b(objF, bArr, i4, i5, l7Var);
        iaVar.a(objF);
        l7Var.c = objF;
        return i5;
    }

    static int e(ia iaVar, int i, byte[] bArr, int i2, int i3, a9 a9Var, l7 l7Var) throws IOException {
        int iD = d(iaVar, bArr, i2, i3, l7Var);
        a9Var.add(l7Var.c);
        while (iD < i3) {
            int iJ = j(bArr, iD, l7Var);
            if (i != l7Var.a) {
                break;
            }
            iD = d(iaVar, bArr, iJ, i3, l7Var);
            a9Var.add(l7Var.c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i, a9 a9Var, l7 l7Var) throws IOException {
        w8 w8Var = (w8) a9Var;
        int iJ = j(bArr, i, l7Var);
        int i2 = l7Var.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, l7Var);
            w8Var.e(l7Var.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw zzkm.f();
    }

    static int g(byte[] bArr, int i, l7 l7Var) throws zzkm {
        int iJ = j(bArr, i, l7Var);
        int i2 = l7Var.a;
        if (i2 < 0) {
            throw zzkm.d();
        }
        if (i2 == 0) {
            l7Var.c = "";
            return iJ;
        }
        l7Var.c = new String(bArr, iJ, i2, b9.a);
        return iJ + i2;
    }

    static int h(byte[] bArr, int i, l7 l7Var) throws zzkm {
        int iJ = j(bArr, i, l7Var);
        int i2 = l7Var.a;
        if (i2 < 0) {
            throw zzkm.d();
        }
        if (i2 == 0) {
            l7Var.c = "";
            return iJ;
        }
        l7Var.c = pb.d(bArr, iJ, i2);
        return iJ + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, ab abVar, l7 l7Var) throws zzkm {
        if ((i >>> 3) == 0) {
            throw zzkm.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, l7Var);
            abVar.h(i, Long.valueOf(l7Var.f3727b));
            return iM;
        }
        if (i4 == 1) {
            abVar.h(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, l7Var);
            int i5 = l7Var.a;
            if (i5 < 0) {
                throw zzkm.d();
            }
            if (i5 > bArr.length - iJ) {
                throw zzkm.f();
            }
            if (i5 == 0) {
                abVar.h(i, w7.f3795b);
            } else {
                abVar.h(i, w7.q(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzkm.b();
            }
            abVar.h(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        ab abVarE = ab.e();
        int i7 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, l7Var);
            int i8 = l7Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iJ2;
                break;
            }
            i7 = i8;
            i2 = i(i8, bArr, iJ2, i3, abVarE, l7Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzkm.e();
        }
        abVar.h(i, abVarE);
        return i2;
    }

    static int j(byte[] bArr, int i, l7 l7Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return k(b2, bArr, i2, l7Var);
        }
        l7Var.a = b2;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, l7 l7Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            l7Var.a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            l7Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            l7Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            l7Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                l7Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, a9 a9Var, l7 l7Var) {
        w8 w8Var = (w8) a9Var;
        int iJ = j(bArr, i2, l7Var);
        w8Var.e(l7Var.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, l7Var);
            if (i != l7Var.a) {
                break;
            }
            iJ = j(bArr, iJ2, l7Var);
            w8Var.e(l7Var.a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, l7 l7Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            l7Var.f3727b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        l7Var.f3727b = j2;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }
}
