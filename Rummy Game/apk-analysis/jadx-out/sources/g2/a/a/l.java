package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
final class l {
    static final int[] i;
    p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f5649b;
    int[] c;
    private int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f5650e;
    private int f;
    private int g;
    private int[] h;

    static {
        a();
        int[] iArr = new int[202];
        for (int i2 = 0; i2 < 202; i2++) {
            iArr[i2] = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE".charAt(i2) - 'E';
        }
        i = iArr;
    }

    l() {
    }

    static /* synthetic */ void a() {
    }

    private int b() {
        int i2 = this.f;
        if (i2 > 0) {
            int[] iArr = this.f5650e;
            int i3 = i2 - 1;
            this.f = i3;
            return iArr[i3];
        }
        p pVar = this.a;
        int i4 = pVar.f - 1;
        pVar.f = i4;
        return 50331648 | (-i4);
    }

    private int c(int i2) {
        int[] iArr = this.d;
        if (iArr == null || i2 >= iArr.length) {
            return i2 | 33554432;
        }
        int i3 = iArr[i2];
        if (i3 != 0) {
            return i3;
        }
        int i4 = i2 | 33554432;
        iArr[i2] = i4;
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d A[LOOP:0: B:10:0x0022->B:21:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004c A[SYNTHETIC] */
    private int d(g gVar, int i2) {
        String str;
        int i3;
        if (i2 != 16777222) {
            if (((-1048576) & i2) == 25165824) {
                str = gVar.k[1048575 & i2].f5655e;
            }
            return i2;
        }
        str = gVar.o;
        int iD = gVar.D(str) | 24117248;
        for (int i4 = 0; i4 < this.g; i4++) {
            int i5 = this.h[i4];
            int i6 = (-268435456) & i5;
            int i7 = 251658240 & i5;
            if (i7 == 33554432) {
                i3 = this.f5649b[i5 & 8388607];
            } else {
                if (i7 == 50331648) {
                    int[] iArr = this.c;
                    i3 = iArr[iArr.length - (i5 & 8388607)];
                }
                if (i2 == i5) {
                    return iD;
                }
            }
            i5 = i3 + i6;
            if (i2 == i5) {
                return iD;
            }
        }
        return i2;
    }

    private void e(int i2, int i3) {
        if (this.d == null) {
            this.d = new int[10];
        }
        int length = this.d.length;
        if (i2 >= length) {
            int[] iArr = new int[Math.max(i2 + 1, length * 2)];
            System.arraycopy(this.d, 0, iArr, 0, length);
            this.d = iArr;
        }
        this.d[i2] = i3;
    }

    private void g(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            n((t.f(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            n(2);
        } else {
            n(1);
        }
    }

    private void i(g gVar, String str) {
        int iL = l(gVar, str);
        if (iL != 0) {
            m(iL);
            if (iL == 16777220 || iL == 16777219) {
                m(16777216);
            }
        }
    }

    private static boolean j(g gVar, int i2, int[] iArr, int i3) {
        int iMin;
        int i4 = iArr[i3];
        if (i4 == i2) {
            return false;
        }
        if ((268435455 & i2) == 16777221) {
            if (i4 == 16777221) {
                return false;
            }
            i2 = 16777221;
        }
        if (i4 == 0) {
            iArr[i3] = i2;
            return true;
        }
        int i5 = i4 & 267386880;
        int iD = 16777216;
        if (i5 == 24117248 || (i4 & (-268435456)) != 0) {
            if (i2 == 16777221) {
                return false;
            }
            if ((i2 & (-1048576)) != ((-1048576) & i4)) {
                int i6 = i2 & 267386880;
                if (i6 == 24117248 || (i2 & (-268435456)) != 0) {
                    int i7 = i2 & (-268435456);
                    int i8 = ((i7 == 0 || i6 == 24117248) ? 0 : -268435456) + i7;
                    int i9 = i4 & (-268435456);
                    iMin = Math.min(i8, ((i9 == 0 || i5 == 24117248) ? 0 : -268435456) + i9);
                    iD = iMin | 24117248 | gVar.D("java/lang/Object");
                }
            } else if (i5 == 24117248) {
                iD = (i2 & (-268435456)) | 24117248 | gVar.l(i2 & 1048575, 1048575 & i4);
            } else {
                iMin = (i4 & (-268435456)) - 268435456;
                iD = iMin | 24117248 | gVar.D("java/lang/Object");
            }
        } else if (i4 == 16777221) {
            if ((i2 & 267386880) != 24117248 && (i2 & (-268435456)) == 0) {
                i2 = 16777216;
            }
            iD = i2;
        }
        if (i4 == iD) {
            return false;
        }
        iArr[i3] = iD;
        return true;
    }

    private static int l(g gVar, String str) {
        int iIndexOf = str.charAt(0) == '(' ? str.indexOf(41) + 1 : 0;
        char cCharAt = str.charAt(iIndexOf);
        int iD = 16777218;
        if (cCharAt == 'F') {
            return 16777218;
        }
        if (cCharAt == 'L') {
            return gVar.D(str.substring(iIndexOf + 1, str.length() - 1)) | 24117248;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'Z' && cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return 16777220;
                }
                switch (cCharAt) {
                    case 'B':
                    case 'C':
                        break;
                    case 'D':
                        return 16777219;
                    default:
                        int i2 = iIndexOf + 1;
                        while (str.charAt(i2) == '[') {
                            i2++;
                        }
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 != 'F') {
                            if (cCharAt2 == 'S') {
                                iD = 16777228;
                            } else if (cCharAt2 == 'Z') {
                                iD = 16777225;
                            } else if (cCharAt2 == 'I') {
                                iD = 16777217;
                            } else if (cCharAt2 != 'J') {
                                switch (cCharAt2) {
                                    case 'B':
                                        iD = 16777226;
                                        break;
                                    case 'C':
                                        iD = 16777227;
                                        break;
                                    case 'D':
                                        iD = 16777219;
                                        break;
                                    default:
                                        iD = gVar.D(str.substring(i2 + 1, str.length() - 1)) | 24117248;
                                        break;
                                }
                            } else {
                                iD = 16777220;
                            }
                        }
                        return ((i2 - iIndexOf) << 28) | iD;
                }
            }
        }
        return 16777217;
    }

    private void m(int i2) {
        if (this.f5650e == null) {
            this.f5650e = new int[10];
        }
        int length = this.f5650e.length;
        int i3 = this.f;
        if (i3 >= length) {
            int[] iArr = new int[Math.max(i3 + 1, length * 2)];
            System.arraycopy(this.f5650e, 0, iArr, 0, length);
            this.f5650e = iArr;
        }
        int[] iArr2 = this.f5650e;
        int i4 = this.f;
        int i5 = i4 + 1;
        this.f = i5;
        iArr2[i4] = i2;
        p pVar = this.a;
        int i6 = pVar.f + i5;
        if (i6 > pVar.g) {
            pVar.g = i6;
        }
    }

    private void n(int i2) {
        int i3 = this.f;
        if (i3 >= i2) {
            this.f = i3 - i2;
            return;
        }
        this.a.f -= i2 - i3;
        this.f = 0;
    }

    private void o(int i2) {
        if (this.h == null) {
            this.h = new int[2];
        }
        int length = this.h.length;
        int i3 = this.g;
        if (i3 >= length) {
            int[] iArr = new int[Math.max(i3 + 1, length * 2)];
            System.arraycopy(this.h, 0, iArr, 0, length);
            this.h = iArr;
        }
        int[] iArr2 = this.h;
        int i4 = this.g;
        this.g = i4 + 1;
        iArr2[i4] = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:107:0x022f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0236  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:95:0x0203  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1.charAt(0) == '[') goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(int r17, int r18, g2.a.a.g r19, g2.a.a.o r20) {
        /*
            Method dump skipped, instruction units count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.a.a.l.f(int, int, g2.a.a.g, g2.a.a.o):void");
    }

    void h(g gVar, int i2, t[] tVarArr, int i3) {
        int[] iArr = new int[i3];
        this.f5649b = iArr;
        this.c = new int[0];
        int i4 = 1;
        if ((i2 & 8) != 0) {
            i4 = 0;
        } else if ((i2 & 524288) == 0) {
            iArr[0] = 24117248 | gVar.D(gVar.o);
        } else {
            iArr[0] = 16777222;
        }
        for (t tVar : tVarArr) {
            int iL = l(gVar, tVar.g());
            int i5 = i4 + 1;
            this.f5649b[i4] = iL;
            if (iL == 16777220 || iL == 16777219) {
                this.f5649b[i5] = 16777216;
                i4 = i5 + 1;
            } else {
                i4 = i5;
            }
        }
        while (i4 < i3) {
            this.f5649b[i4] = 16777216;
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a A[SYNTHETIC] */
    boolean k(g gVar, l lVar, int i2) {
        boolean zJ;
        boolean zJ2;
        int iD;
        boolean z;
        int i3;
        int length = this.f5649b.length;
        int length2 = this.c.length;
        if (lVar.f5649b == null) {
            lVar.f5649b = new int[length];
            zJ = true;
        } else {
            zJ = false;
        }
        int i4 = 0;
        while (true) {
            int iD2 = 16777216;
            if (i4 >= length) {
                break;
            }
            int[] iArr = this.d;
            if (iArr == null || i4 >= iArr.length || (i3 = iArr[i4]) == 0) {
                iD2 = this.f5649b[i4];
            } else {
                int i5 = i3 & (-268435456);
                int i6 = 251658240 & i3;
                if (i6 == 16777216) {
                    iD2 = i3;
                } else {
                    int i7 = i5 + (i6 == 33554432 ? this.f5649b[i3 & 8388607] : this.c[length2 - (i3 & 8388607)]);
                    if ((i3 & 8388608) == 0 || (i7 != 16777220 && i7 != 16777219)) {
                        iD2 = i7;
                    }
                }
            }
            if (this.h != null) {
                iD2 = d(gVar, iD2);
            }
            zJ |= j(gVar, iD2, lVar.f5649b, i4);
            i4++;
        }
        if (i2 > 0) {
            for (int i8 = 0; i8 < length; i8++) {
                zJ |= j(gVar, this.f5649b[i8], lVar.f5649b, i8);
            }
            if (lVar.c == null) {
                lVar.c = new int[1];
                z = true;
            } else {
                z = zJ;
            }
            return j(gVar, i2, lVar.c, 0) | z;
        }
        int length3 = this.c.length + this.a.f;
        if (lVar.c == null) {
            lVar.c = new int[this.f + length3];
            zJ2 = true;
        } else {
            zJ2 = zJ;
        }
        for (int i9 = 0; i9 < length3; i9++) {
            int iD3 = this.c[i9];
            if (this.h != null) {
                iD3 = d(gVar, iD3);
            }
            zJ2 |= j(gVar, iD3, lVar.c, i9);
        }
        for (int i10 = 0; i10 < this.f; i10++) {
            int i11 = this.f5650e[i10];
            int i12 = i11 & (-268435456);
            int i13 = i11 & 251658240;
            if (i13 == 16777216) {
                iD = i11;
            } else {
                iD = i12 + (i13 == 33554432 ? this.f5649b[i11 & 8388607] : this.c[length2 - (i11 & 8388607)]);
                if ((i11 & 8388608) != 0) {
                    if (iD == 16777220 || iD == 16777219) {
                        iD = 16777216;
                    }
                }
                if (this.h != null) {
                    iD = d(gVar, iD);
                }
                zJ2 |= j(gVar, iD, lVar.c, length3 + i10);
            }
            if (this.h != null) {
                iD = d(gVar, iD);
            }
            zJ2 |= j(gVar, iD, lVar.c, length3 + i10);
        }
        return zJ2;
    }
}
