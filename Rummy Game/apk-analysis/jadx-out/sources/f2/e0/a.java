package f2.e0;

import f2.f;
import f2.t;
import f2.x;
import java.io.EOFException;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final byte[] a = f2.b.a("0123456789abcdef");

    public static final byte[] a() {
        return a;
    }

    public static final boolean b(x xVar, int i, byte[] bArr, int i2, int i3) {
        l.e(xVar, "segment");
        l.e(bArr, "bytes");
        int i4 = xVar.c;
        byte[] bArr2 = xVar.a;
        while (i2 < i3) {
            if (i == i4) {
                xVar = xVar.f;
                l.c(xVar);
                byte[] bArr3 = xVar.a;
                bArr2 = bArr3;
                i = xVar.f5624b;
                i4 = xVar.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(f fVar, long j) throws EOFException {
        l.e(fVar, "$this$readUtf8Line");
        if (j > 0) {
            long j2 = j - 1;
            if (fVar.p(j2) == ((byte) 13)) {
                String strA0 = fVar.A0(j2);
                fVar.e(2L);
                return strA0;
            }
        }
        String strA1 = fVar.A0(j);
        fVar.e(1L);
        return strA1;
    }

    public static final int d(f fVar, t tVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        x xVar;
        l.e(fVar, "$this$selectPrefix");
        l.e(tVar, "options");
        x xVar2 = fVar.a;
        if (xVar2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = xVar2.a;
        int i5 = xVar2.f5624b;
        int i6 = xVar2.c;
        int[] iArrH = tVar.h();
        x xVar3 = xVar2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = iArrH[i7];
            int i11 = i9 + 1;
            int i12 = iArrH[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (xVar3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == iArrH[i11]) {
                        i2 = iArrH[i11 + i10];
                        if (i == i6) {
                            xVar3 = xVar3.f;
                            l.c(xVar3);
                            i = xVar3.f5624b;
                            bArr = xVar3.a;
                            i6 = xVar3.c;
                            if (xVar3 == xVar2) {
                                xVar3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & 255) != iArrH[i11]) {
                    return i8;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    l.c(xVar3);
                    x xVar4 = xVar3.f;
                    l.c(xVar4);
                    i4 = xVar4.f5624b;
                    byte[] bArr2 = xVar4.a;
                    i3 = xVar4.c;
                    if (xVar4 != xVar2) {
                        xVar = xVar4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        xVar = null;
                    }
                } else {
                    x xVar5 = xVar3;
                    i3 = i6;
                    i4 = i16;
                    xVar = xVar5;
                }
                if (z2) {
                    i2 = iArrH[i17];
                    i = i4;
                    i6 = i3;
                    xVar3 = xVar;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                xVar3 = xVar;
            }
            if (i2 >= 0) {
                return i2;
            }
            i7 = -i2;
            i5 = i;
        }
        if (z) {
            return -2;
        }
        return i8;
    }

    public static /* synthetic */ int e(f fVar, t tVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return d(fVar, tVar, z);
    }
}
