package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public final byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f5637b;
    private final String[] c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5638e;

    public e(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public e(byte[] bArr, int i, int i2) {
        this.a = bArr;
        if (w(i + 6) > 52) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[y(i + 8)];
        this.f5637b = iArr;
        int length = iArr.length;
        this.c = new String[length];
        int i3 = 0;
        int i4 = i + 10;
        int i5 = 1;
        while (i5 < length) {
            int i6 = i4 + 1;
            this.f5637b[i5] = i6;
            byte b2 = bArr[i4];
            int iY = 5;
            if (b2 == 1) {
                iY = y(i6) + 3;
                if (iY > i3) {
                    i3 = iY;
                }
            } else if (b2 == 15) {
                iY = 4;
            } else if (b2 != 18 && b2 != 3 && b2 != 4) {
                if (b2 != 5 && b2 != 6) {
                    switch (b2) {
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            break;
                        default:
                            iY = 3;
                            break;
                    }
                } else {
                    iY = 9;
                    i5++;
                }
            }
            i4 += iY;
            i5++;
        }
        this.d = i3;
        this.f5638e = i4;
    }

    private int a() {
        int i = this.f5638e;
        int iY = i + 8 + (y(i + 6) * 2);
        for (int iY2 = y(iY); iY2 > 0; iY2--) {
            for (int iY3 = y(iY + 8); iY3 > 0; iY3--) {
                iY += t(iY + 12) + 6;
            }
            iY += 8;
        }
        int iT = iY + 2;
        for (int iY4 = y(iT); iY4 > 0; iY4--) {
            for (int iY5 = y(iT + 8); iY5 > 0; iY5--) {
                iT += t(iT + 12) + 6;
            }
            iT += 8;
        }
        return iT + 2;
    }

    private int b(int i, boolean z, boolean z2, h hVar) {
        int iG;
        int i2;
        char[] cArr = hVar.c;
        p[] pVarArr = hVar.h;
        if (z) {
            int i3 = i + 1;
            i2 = this.a[i] & 255;
            iG = i3;
        } else {
            hVar.k = -1;
            iG = i;
            i2 = 255;
        }
        hVar.q = 0;
        if (i2 < 64) {
            hVar.o = 3;
            hVar.s = 0;
        } else if (i2 < 128) {
            i2 -= 64;
            iG = g(hVar.f5645t, 0, iG, cArr, pVarArr);
            hVar.o = 4;
            hVar.s = 1;
        } else {
            int iY = y(iG);
            iG += 2;
            if (i2 == 247) {
                iG = g(hVar.f5645t, 0, iG, cArr, pVarArr);
                hVar.o = 4;
                hVar.s = 1;
            } else {
                if (i2 >= 248 && i2 < 251) {
                    hVar.o = 2;
                    int i4 = 251 - i2;
                    hVar.q = i4;
                    hVar.p -= i4;
                } else if (i2 == 251) {
                    hVar.o = 3;
                } else if (i2 < 255) {
                    int i5 = i2 - 251;
                    int i6 = z2 ? hVar.p : 0;
                    int i7 = i5;
                    while (i7 > 0) {
                        iG = g(hVar.r, i6, iG, cArr, pVarArr);
                        i7--;
                        i6++;
                    }
                    hVar.o = 1;
                    hVar.q = i5;
                    hVar.p += i5;
                } else {
                    hVar.o = 0;
                    int iY2 = y(iG);
                    int iG2 = iG + 2;
                    hVar.q = iY2;
                    hVar.p = iY2;
                    int i8 = 0;
                    while (iY2 > 0) {
                        iG2 = g(hVar.r, i8, iG2, cArr, pVarArr);
                        iY2--;
                        i8++;
                    }
                    int iY3 = y(iG2);
                    iG = iG2 + 2;
                    hVar.s = iY3;
                    int i9 = 0;
                    while (iY3 > 0) {
                        iG = g(hVar.f5645t, i9, iG, cArr, pVarArr);
                        iY3--;
                        i9++;
                    }
                }
                hVar.s = 0;
            }
            i2 = iY;
        }
        int i10 = hVar.k + i2 + 1;
        hVar.k = i10;
        u(i10, pVarArr);
        return iG;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01ec  */
    private int c(int i, char[] cArr, String str, a aVar) {
        Object objS;
        Object sh;
        int i2 = 0;
        if (aVar == null) {
            int i3 = this.a[i] & 255;
            if (i3 == 64) {
                return d(i + 3, cArr, true, null);
            }
            if (i3 != 91) {
                return i3 != 101 ? i + 3 : i + 5;
            }
            return d(i + 1, cArr, false, null);
        }
        int i4 = i + 1;
        int i5 = this.a[i] & 255;
        if (i5 == 64) {
            return d(i4 + 2, cArr, true, aVar.b(str, x(i4, cArr)));
        }
        if (i5 == 70) {
            objS = s(y(i4), cArr);
            aVar.a(str, objS);
        } else {
            if (i5 != 83) {
                if (i5 == 99) {
                    objS = t.p(x(i4, cArr));
                } else {
                    if (i5 == 101) {
                        aVar.e(str, x(i4, cArr), x(i4 + 2, cArr));
                        return i4 + 4;
                    }
                    if (i5 == 115) {
                        objS = x(i4, cArr);
                    } else if (i5 == 73 || i5 == 74) {
                        objS = s(y(i4), cArr);
                    } else if (i5 == 90) {
                        objS = t(this.f5637b[y(i4)]) == 0 ? Boolean.FALSE : Boolean.TRUE;
                    } else {
                        if (i5 == 91) {
                            int iY = y(i4);
                            int i6 = i4 + 2;
                            if (iY == 0) {
                                return d(i6 - 2, cArr, false, aVar.c(str));
                            }
                            int i7 = i6 + 1;
                            int i8 = this.a[i6] & 255;
                            if (i8 == 70) {
                                float[] fArr = new float[iY];
                                while (i2 < iY) {
                                    fArr[i2] = Float.intBitsToFloat(t(this.f5637b[y(i7)]));
                                    i7 += 3;
                                    i2++;
                                }
                                aVar.a(str, fArr);
                            } else if (i8 == 83) {
                                short[] sArr = new short[iY];
                                while (i2 < iY) {
                                    sArr[i2] = (short) t(this.f5637b[y(i7)]);
                                    i7 += 3;
                                    i2++;
                                }
                                aVar.a(str, sArr);
                            } else if (i8 == 90) {
                                boolean[] zArr = new boolean[iY];
                                for (int i9 = 0; i9 < iY; i9++) {
                                    zArr[i9] = t(this.f5637b[y(i7)]) != 0;
                                    i7 += 3;
                                }
                                aVar.a(str, zArr);
                            } else if (i8 == 73) {
                                int[] iArr = new int[iY];
                                while (i2 < iY) {
                                    iArr[i2] = t(this.f5637b[y(i7)]);
                                    i7 += 3;
                                    i2++;
                                }
                                aVar.a(str, iArr);
                            } else if (i8 != 74) {
                                switch (i8) {
                                    case 66:
                                        byte[] bArr = new byte[iY];
                                        while (i2 < iY) {
                                            bArr[i2] = (byte) t(this.f5637b[y(i7)]);
                                            i7 += 3;
                                            i2++;
                                        }
                                        aVar.a(str, bArr);
                                        break;
                                    case 67:
                                        char[] cArr2 = new char[iY];
                                        while (i2 < iY) {
                                            cArr2[i2] = (char) t(this.f5637b[y(i7)]);
                                            i7 += 3;
                                            i2++;
                                        }
                                        aVar.a(str, cArr2);
                                        break;
                                    case 68:
                                        double[] dArr = new double[iY];
                                        while (i2 < iY) {
                                            dArr[i2] = Double.longBitsToDouble(v(this.f5637b[y(i7)]));
                                            i7 += 3;
                                            i2++;
                                        }
                                        aVar.a(str, dArr);
                                        break;
                                    default:
                                        return d(i7 - 3, cArr, false, aVar.c(str));
                                }
                            } else {
                                long[] jArr = new long[iY];
                                while (i2 < iY) {
                                    jArr[i2] = v(this.f5637b[y(i7)]);
                                    i7 += 3;
                                    i2++;
                                }
                                aVar.a(str, jArr);
                            }
                            return i7 - 1;
                        }
                        switch (i5) {
                            case 66:
                                sh = new Byte((byte) t(this.f5637b[y(i4)]));
                                break;
                            case 67:
                                sh = new Character((char) t(this.f5637b[y(i4)]));
                                break;
                            case 68:
                                objS = s(y(i4), cArr);
                                break;
                            default:
                                return i4;
                        }
                    }
                }
                aVar.a(str, objS);
            } else {
                sh = new Short((short) t(this.f5637b[y(i4)]));
            }
            aVar.a(str, sh);
        }
        return i4 + 2;
    }

    private int d(int i, char[] cArr, boolean z, a aVar) {
        int iY = y(i);
        int iC = i + 2;
        if (z) {
            while (iY > 0) {
                iC = c(iC + 2, cArr, x(iC, cArr), aVar);
                iY--;
            }
        } else {
            while (iY > 0) {
                iC = c(iC, cArr, null, aVar);
                iY--;
            }
        }
        if (aVar != null) {
            aVar.d();
        }
        return iC;
    }

    private int e(f fVar, h hVar, int i) {
        int i2;
        h hVar2 = hVar;
        char[] cArr = hVar2.c;
        int iY = y(i);
        String strX = x(i + 2, cArr);
        String strX2 = x(i + 4, cArr);
        int i3 = i + 6;
        int iT = i3;
        int i4 = iY;
        int iY2 = y(i3);
        c cVarI = null;
        String strX3 = null;
        Object objS = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (iY2 > 0) {
            String strX4 = x(iT + 2, cArr);
            if ("ConstantValue".equals(strX4)) {
                int iY3 = y(iT + 8);
                objS = iY3 == 0 ? null : s(iY3, cArr);
            } else if ("Signature".equals(strX4)) {
                strX3 = x(iT + 8, cArr);
            } else {
                if ("Deprecated".equals(strX4)) {
                    i2 = 131072;
                } else if ("Synthetic".equals(strX4)) {
                    i2 = 266240;
                } else if ("RuntimeVisibleAnnotations".equals(strX4)) {
                    i8 = iT + 8;
                } else if ("RuntimeVisibleTypeAnnotations".equals(strX4)) {
                    i6 = iT + 8;
                } else if ("RuntimeInvisibleAnnotations".equals(strX4)) {
                    i7 = iT + 8;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(strX4)) {
                    i5 = iT + 8;
                } else {
                    c cVar = cVarI;
                    int i9 = i5;
                    int i10 = i6;
                    i7 = i7;
                    int i11 = i8;
                    cVarI = i(hVar2.a, strX4, iT + 8, t(iT + 4), cArr, -1, null);
                    if (cVarI != null) {
                        cVarI.c = cVar;
                    } else {
                        cVarI = cVar;
                    }
                    i8 = i11;
                    i5 = i9;
                    i6 = i10;
                }
                i4 |= i2;
            }
            iT += t(iT + 4) + 6;
            iY2--;
            hVar2 = hVar;
        }
        c cVar2 = cVarI;
        int i12 = i5;
        int i13 = i6;
        int i14 = i7;
        int i15 = i8;
        int i16 = iT + 2;
        j jVarE = fVar.e(i4, strX, strX2, strX3, objS);
        if (jVarE == null) {
            return i16;
        }
        if (i15 != 0) {
            int iD = i15 + 2;
            for (int iY4 = y(i15); iY4 > 0; iY4--) {
                iD = d(iD + 2, cArr, true, jVarE.a(x(iD, cArr), true));
            }
        }
        if (i14 != 0) {
            int iD2 = i14 + 2;
            for (int iY5 = y(i14); iY5 > 0; iY5--) {
                iD2 = d(iD2 + 2, cArr, true, jVarE.a(x(iD2, cArr), false));
            }
        }
        if (i13 != 0) {
            int iD3 = i13 + 2;
            for (int iY6 = y(i13); iY6 > 0; iY6--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, jVarE.d(hVar.i, hVar.j, x(iF, cArr), true));
            }
        }
        if (i12 != 0) {
            int iD4 = i12 + 2;
            for (int iY7 = y(i12); iY7 > 0; iY7--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, jVarE.d(hVar.i, hVar.j, x(iF2, cArr), false));
            }
        }
        while (cVar2 != null) {
            c cVar3 = cVar2.c;
            cVar2.c = null;
            jVarE.b(cVar2);
            cVar2 = cVar3;
        }
        jVarE.c();
        return i16;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    private int f(h hVar, int i) {
        int i2;
        int i3;
        int iT = t(i);
        int i4 = iT >>> 24;
        if (i4 == 0 || i4 == 1) {
            i2 = iT & (-65536);
            i3 = i + 2;
        } else if (i4 != 64 && i4 != 65) {
            switch (i4) {
                case 19:
                case 20:
                case 21:
                    i2 = iT & (-16777216);
                    i3 = i + 1;
                    break;
                case 22:
                    i2 = iT & (-65536);
                    i3 = i + 2;
                    break;
                default:
                    switch (i4) {
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            i2 = iT & (-16776961);
                            i3 = i + 4;
                            break;
                        default:
                            i2 = iT & (i4 < 67 ? -256 : -16777216);
                            i3 = i + 3;
                            break;
                    }
                    break;
            }
        } else {
            i2 = iT & (-16777216);
            int iY = y(i + 1);
            hVar.l = new p[iY];
            hVar.m = new p[iY];
            hVar.n = new int[iY];
            i3 = i + 3;
            for (int i5 = 0; i5 < iY; i5++) {
                int iY2 = y(i3);
                int iY3 = y(i3 + 2);
                hVar.l[i5] = u(iY2, hVar.h);
                hVar.m[i5] = u(iY2 + iY3, hVar.h);
                hVar.n[i5] = y(i3 + 4);
                i3 += 6;
            }
        }
        int iQ = q(i3);
        hVar.i = i2;
        hVar.j = iQ == 0 ? null : new u(this.a, i3);
        return i3 + 1 + (iQ * 2);
    }

    private int g(Object[] objArr, int i, int i2, char[] cArr, p[] pVarArr) {
        int i3 = i2 + 1;
        switch (this.a[i2] & 255) {
            case 0:
                objArr[i] = s.a;
                return i3;
            case 1:
                objArr[i] = s.f5662b;
                return i3;
            case 2:
                objArr[i] = s.c;
                return i3;
            case 3:
                objArr[i] = s.d;
                return i3;
            case 4:
                objArr[i] = s.f5663e;
                return i3;
            case 5:
                objArr[i] = s.f;
                return i3;
            case 6:
                objArr[i] = s.g;
                return i3;
            case 7:
                objArr[i] = r(i3, cArr);
                break;
            default:
                objArr[i] = u(y(i3), pVarArr);
                break;
        }
        return i3 + 2;
    }

    private String h(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.a;
        int i5 = 0;
        char c = 0;
        char c2 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b2 = bArr[i];
            if (c == 0) {
                int i7 = b2 & 255;
                if (i7 < 128) {
                    cArr[i5] = (char) i7;
                    i5++;
                } else if (i7 >= 224 || i7 <= 191) {
                    c2 = (char) (i7 & 15);
                    c = 2;
                } else {
                    i3 = i7 & 31;
                    c2 = (char) i3;
                    c = 1;
                }
            } else if (c == 1) {
                cArr[i5] = (char) ((b2 & 63) | (c2 << 6));
                i5++;
                c = 0;
            } else if (c == 2) {
                i3 = (b2 & 63) | (c2 << 6);
                c2 = (char) i3;
                c = 1;
            }
            i = i6;
        }
        return new String(cArr, 0, i5);
    }

    private c i(c[] cVarArr, String str, int i, int i2, char[] cArr, int i3, p[] pVarArr) {
        for (int i4 = 0; i4 < cVarArr.length; i4++) {
            if (cVarArr[i4].a.equals(str)) {
                return cVarArr[i4].f(this, i, i2, cArr, i3, pVarArr);
            }
        }
        return new c(str).f(this, i, i2, null, -1, null);
    }

    private void j(h hVar) {
        int i;
        String str = hVar.g;
        Object[] objArr = hVar.r;
        int i2 = 0;
        if ((hVar.f5644e & 8) == 0) {
            if ("<init>".equals(hVar.f)) {
                objArr[0] = s.g;
            } else {
                objArr[0] = r(this.f5638e + 2, hVar.c);
            }
            i2 = 1;
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt == 'F') {
                i = i2 + 1;
                objArr[i2] = s.c;
            } else if (cCharAt != 'L') {
                if (cCharAt != 'S' && cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        i = i2 + 1;
                        objArr[i2] = s.f5663e;
                    } else if (cCharAt != 'Z') {
                        if (cCharAt != '[') {
                            switch (cCharAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case 'D':
                                    i = i2 + 1;
                                    objArr[i2] = s.d;
                                    break;
                                default:
                                    hVar.p = i2;
                                    return;
                            }
                        } else {
                            while (str.charAt(i4) == '[') {
                                i4++;
                            }
                            if (str.charAt(i4) == 'L') {
                                do {
                                    i4++;
                                } while (str.charAt(i4) != ';');
                            }
                            int i5 = i4 + 1;
                            objArr[i2] = str.substring(i3, i5);
                            i3 = i5;
                            i2++;
                        }
                    }
                }
                i = i2 + 1;
                objArr[i2] = s.f5662b;
            } else {
                int i6 = i4;
                while (str.charAt(i6) != ';') {
                    i6++;
                }
                objArr[i2] = str.substring(i4, i6);
                i2++;
                i3 = i6 + 1;
            }
            i2 = i;
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:170:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:172:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:173:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:175:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:177:0x0514 A[LOOP:15: B:176:0x0512->B:177:0x0514, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x0538  */
    /* JADX WARN: Code duplicated, block: B:181:0x055f A[LOOP:16: B:180:0x055d->B:181:0x055f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x0575  */
    /* JADX WARN: Code duplicated, block: B:184:0x0587  */
    /* JADX WARN: Code duplicated, block: B:185:0x0599  */
    /* JADX WARN: Code duplicated, block: B:186:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:188:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:192:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:194:0x0612 A[LOOP:17: B:193:0x0610->B:194:0x0612, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x063a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0650  */
    /* JADX WARN: Code duplicated, block: B:199:0x0652  */
    /* JADX WARN: Code duplicated, block: B:202:0x066f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0678  */
    /* JADX WARN: Code duplicated, block: B:206:0x0688  */
    /* JADX WARN: Code duplicated, block: B:207:0x068c  */
    /* JADX WARN: Code duplicated, block: B:208:0x069f  */
    /* JADX WARN: Code duplicated, block: B:210:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:211:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:212:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:213:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:214:0x06e8 A[PHI: r34 r38
  0x06e8: PHI (r34v8 int) = (r34v2 int), (r34v7 int), (r9v10 int) binds: [B:213:0x06d6, B:207:0x068c, B:205:0x0686] A[DONT_GENERATE, DONT_INLINE]
  0x06e8: PHI (r38v9 boolean) = (r38v3 boolean), (r38v8 boolean), (r38v10 boolean) binds: [B:213:0x06d6, B:207:0x068c, B:205:0x0686] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:217:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:225:0x071b  */
    /* JADX WARN: Code duplicated, block: B:239:0x075e  */
    /* JADX WARN: Code duplicated, block: B:240:0x077e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:168:0x04a3. Please report as an issue. */
    private void k(q qVar, h hVar, int i) {
        p[] pVarArr;
        boolean z;
        h hVar2;
        char[] cArr;
        int i2;
        int[] iArr;
        String strX;
        q qVar2;
        int i3;
        p[] pVarArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        String strR;
        String strX2;
        String strX3;
        int iY;
        Object[] objArr;
        int i8;
        int i9;
        int i10;
        p[] pVarArr3;
        int i11;
        int i12;
        int iT;
        int[] iArr2;
        p[] pVarArr4;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iY2;
        int[] iArr3;
        int i18;
        int i19;
        p[] pVarArr5;
        int iY3;
        int[] iArr4;
        int[] iArr5;
        int i20;
        String str;
        boolean z3;
        p[] pVarArr6;
        int i21;
        int[] iArr6;
        int[] iArr7;
        q qVar3 = qVar;
        h hVar3 = hVar;
        byte[] bArr = this.a;
        char[] cArr2 = hVar3.c;
        int iY4 = y(i);
        int iY5 = y(i + 2);
        int iT2 = t(i + 4);
        int i22 = i + 8;
        int i23 = i22 + iT2;
        p[] pVarArr7 = new p[iT2 + 2];
        hVar3.h = pVarArr7;
        u(iT2 + 1, pVarArr7);
        int i24 = i22;
        while (i24 < i23) {
            int i25 = i24 - i22;
            switch (g.N[bArr[i24] & 255]) {
                case 0:
                case 4:
                    i24++;
                    break;
                case 1:
                case 3:
                case 11:
                    i24 += 2;
                    break;
                case 2:
                case 5:
                case 6:
                case 12:
                case 13:
                    i24 += 3;
                    break;
                case 7:
                case 8:
                    i24 += 5;
                    break;
                case 9:
                    u(i25 + w(i24 + 1), pVarArr7);
                    i24 += 3;
                    break;
                case 10:
                    u(i25 + t(i24 + 1), pVarArr7);
                    i24 += 5;
                    break;
                case 14:
                    int i26 = (i24 + 4) - (i25 & 3);
                    u(t(i26) + i25, pVarArr7);
                    for (int iT3 = (t(i26 + 8) - t(i26 + 4)) + 1; iT3 > 0; iT3--) {
                        u(t(i26 + 12) + i25, pVarArr7);
                        i26 += 4;
                    }
                    i24 = i26 + 12;
                    break;
                case 15:
                    int i27 = (i24 + 4) - (i25 & 3);
                    u(t(i27) + i25, pVarArr7);
                    for (int iT4 = t(i27 + 4); iT4 > 0; iT4--) {
                        u(t(i27 + 12) + i25, pVarArr7);
                        i27 += 8;
                    }
                    i24 = i27 + 8;
                    break;
                case 16:
                default:
                    break;
                case 17:
                    i24 = (bArr[i24 + 1] & 255) == 132 ? i24 + 6 : i24 + 4;
                    break;
            }
        }
        for (int iY6 = y(i24); iY6 > 0; iY6--) {
            p pVarU = u(y(i24 + 2), pVarArr7);
            p pVarU2 = u(y(i24 + 4), pVarArr7);
            p pVarU3 = u(y(i24 + 6), pVarArr7);
            i24 += 8;
            qVar3.B(pVarU, pVarU2, pVarU3, x(this.f5637b[y(i24)], cArr2));
        }
        int i28 = i24 + 2;
        boolean z4 = (hVar3.f5643b & 8) != 0;
        int iT5 = i28;
        int iY7 = y(i28);
        int[] iArrL = null;
        int[] iArr8 = null;
        int i29 = 0;
        int iT6 = 0;
        int i30 = 0;
        int i31 = 0;
        boolean z5 = true;
        c cVar = null;
        int iY8 = 0;
        int iY9 = -1;
        int iY10 = -1;
        while (iY7 > 0) {
            String strX4 = x(iT5 + 2, cArr2);
            if ("LocalVariableTable".equals(strX4)) {
                if ((hVar3.f5643b & 2) == 0) {
                    int i32 = iT5 + 8;
                    int iY11 = y(i32);
                    int i33 = iT5;
                    while (iY11 > 0) {
                        int[] iArr9 = iArrL;
                        int i34 = i33 + 10;
                        int[] iArr10 = iArr8;
                        int iY12 = y(i34);
                        if (pVarArr7[iY12] == null) {
                            u(iY12, pVarArr7).a |= 1;
                        }
                        int iY13 = iY12 + y(i33 + 12);
                        if (pVarArr7[iY13] == null) {
                            u(iY13, pVarArr7).a |= 1;
                        }
                        iY11--;
                        i33 = i34;
                        iArrL = iArr9;
                        iArr8 = iArr10;
                        i32 = i32;
                    }
                    z4 = z4;
                    pVarArr7 = pVarArr7;
                    i23 = i23;
                    i30 = i32;
                } else {
                    iArr4 = iArrL;
                    iArr5 = iArr8;
                }
                iT5 += t(iT5 + 4) + 6;
                iY7--;
                qVar3 = qVar;
                pVarArr7 = pVarArr7;
                z4 = z4;
                i23 = i23;
            } else {
                iArr4 = iArrL;
                iArr5 = iArr8;
                if ("LocalVariableTypeTable".equals(strX4)) {
                    i31 = iT5 + 8;
                } else {
                    if ("LineNumberTable".equals(strX4)) {
                        if ((hVar3.f5643b & 2) == 0) {
                            int i35 = iT5;
                            for (int iY14 = y(iT5 + 8); iY14 > 0; iY14--) {
                                int iY15 = y(i35 + 10);
                                if (pVarArr7[iY15] == null) {
                                    u(iY15, pVarArr7).a |= 1;
                                }
                                p pVar = pVarArr7[iY15];
                                while (pVar.f5656b > 0) {
                                    if (pVar.k == null) {
                                        pVar.k = new p();
                                    }
                                    pVar = pVar.k;
                                }
                                pVar.f5656b = y(i35 + 12);
                                i35 += 4;
                            }
                        }
                    } else if ("RuntimeVisibleTypeAnnotations".equals(strX4)) {
                        int[] iArrL2 = l(qVar3, hVar3, iT5 + 8, true);
                        iY9 = (iArrL2.length == 0 || q(iArrL2[0]) < 67) ? -1 : y(iArrL2[0] + 1);
                        z4 = z4;
                        pVarArr7 = pVarArr7;
                        i23 = i23;
                        iArr8 = iArrL2;
                        iArrL = iArr4;
                    } else if ("RuntimeInvisibleTypeAnnotations".equals(strX4)) {
                        iArrL = l(qVar3, hVar3, iT5 + 8, false);
                        iY10 = (iArrL.length == 0 || q(iArrL[0]) < 67) ? -1 : y(iArrL[0] + 1);
                        iArr8 = iArr5;
                    } else if ("StackMapTable".equals(strX4)) {
                        if ((hVar3.f5643b & 4) == 0) {
                            i29 = iT5 + 10;
                            iT6 = t(iT5 + 4);
                            iY8 = y(iT5 + 8);
                        }
                    } else if (!"StackMap".equals(strX4)) {
                        c cVar2 = cVar;
                        int i36 = 0;
                        while (true) {
                            c[] cVarArr = hVar3.a;
                            if (i36 < cVarArr.length) {
                                if (cVarArr[i36].a.equals(strX4)) {
                                    i20 = i36;
                                    iArr6 = iArr4;
                                    iArr7 = iArr5;
                                    str = strX4;
                                    z3 = z4;
                                    pVarArr6 = pVarArr7;
                                    i21 = i23;
                                    c cVarF = hVar3.a[i36].f(this, iT5 + 8, t(iT5 + 4), cArr2, i22 - 8, pVarArr6);
                                    if (cVarF != null) {
                                        cVarF.c = cVar2;
                                        cVar2 = cVarF;
                                    }
                                } else {
                                    i20 = i36;
                                    str = strX4;
                                    z3 = z4;
                                    pVarArr6 = pVarArr7;
                                    i21 = i23;
                                    iArr6 = iArr4;
                                    iArr7 = iArr5;
                                }
                                i36 = i20 + 1;
                                pVarArr7 = pVarArr6;
                                strX4 = str;
                                iArr5 = iArr7;
                                iArr4 = iArr6;
                                z4 = z3;
                                i23 = i21;
                            } else {
                                z4 = z4;
                                pVarArr7 = pVarArr7;
                                i23 = i23;
                                cVar = cVar2;
                                iArr8 = iArr5;
                                iArrL = iArr4;
                            }
                        }
                    } else if ((hVar3.f5643b & 4) == 0) {
                        i29 = iT5 + 10;
                        iT6 = t(iT5 + 4);
                        iY8 = y(iT5 + 8);
                        z4 = z4;
                        pVarArr7 = pVarArr7;
                        i23 = i23;
                        iArrL = iArr4;
                        iArr8 = iArr5;
                        z5 = false;
                    }
                    iT5 += t(iT5 + 4) + 6;
                    iY7--;
                    qVar3 = qVar;
                    pVarArr7 = pVarArr7;
                    z4 = z4;
                    i23 = i23;
                }
                iArrL = iArr4;
                iArr8 = iArr5;
                iT5 += t(iT5 + 4) + 6;
                iY7--;
                qVar3 = qVar;
                pVarArr7 = pVarArr7;
                z4 = z4;
                i23 = i23;
            }
            iArrL = iArr4;
            iArr8 = iArr5;
            iT5 += t(iT5 + 4) + 6;
            iY7--;
            qVar3 = qVar;
            pVarArr7 = pVarArr7;
            z4 = z4;
            i23 = i23;
        }
        int[] iArr11 = iArrL;
        int[] iArr12 = iArr8;
        boolean z6 = z4;
        p[] pVarArr8 = pVarArr7;
        int i37 = i23;
        if (i29 != 0) {
            hVar3.k = -1;
            hVar3.o = 0;
            hVar3.p = 0;
            hVar3.q = 0;
            hVar3.s = 0;
            hVar3.r = new Object[iY5];
            hVar3.f5645t = new Object[iY4];
            z = z6;
            if (z) {
                j(hVar3);
            }
            int i38 = i29;
            while (i38 < (i29 + iT6) - 2) {
                if (bArr[i38] != 8 || (iY3 = y(i38 + 1)) < 0 || iY3 >= iT2 || (bArr[i22 + iY3] & 255) != 187) {
                    pVarArr5 = pVarArr8;
                } else {
                    pVarArr5 = pVarArr8;
                    u(iY3, pVarArr5);
                }
                i38++;
                pVarArr8 = pVarArr5;
            }
            pVarArr = pVarArr8;
            hVar2 = hVar3;
        } else {
            pVarArr = pVarArr8;
            z = z6;
            hVar2 = null;
        }
        int i39 = i22;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int i42 = i37;
            if (i39 >= i42) {
                p[] pVarArr9 = pVarArr;
                int i43 = iT2;
                int i44 = iY5;
                int i45 = iY4;
                int[] iArr13 = iArr12;
                int[] iArr14 = iArr11;
                if (pVarArr9[i43] != null) {
                    qVar.n(pVarArr9[i43]);
                }
                if ((hVar3.f5643b & 2) == 0 && (i2 = i30) != 0) {
                    int i46 = i31;
                    if (i46 != 0) {
                        int i47 = i46 + 2;
                        int iY16 = y(i46) * 3;
                        int[] iArr15 = new int[iY16];
                        int i48 = i47;
                        while (iY16 > 0) {
                            int i49 = iY16 - 1;
                            iArr15[i49] = i48 + 6;
                            int i50 = i49 - 1;
                            iArr15[i50] = y(i48 + 8);
                            iY16 = i50 - 1;
                            iArr15[iY16] = y(i48);
                            i48 += 10;
                        }
                        iArr = iArr15;
                    } else {
                        iArr = null;
                    }
                    int iY17 = y(i2);
                    int i51 = i2 + 2;
                    while (iY17 > 0) {
                        int iY18 = y(i51);
                        int iY19 = y(i51 + 2);
                        int iY20 = y(i51 + 8);
                        if (iArr == null) {
                            strX = null;
                            break;
                            break;
                        }
                        int i52 = 0;
                        while (true) {
                            if (i52 >= iArr.length) {
                                strX = null;
                                break;
                            } else {
                                if (iArr[i52] == iY18 && iArr[i52 + 1] == iY20) {
                                    strX = x(iArr[i52 + 2], cArr2);
                                    break;
                                }
                                i52 += 3;
                            }
                        }
                        qVar.q(x(i51 + 4, cArr2), x(i51 + 6, cArr2), strX, pVarArr9[iY18], pVarArr9[iY18 + iY19], iY20);
                        i51 += 10;
                        iY17--;
                        iArr14 = iArr14;
                    }
                }
                int[] iArr16 = iArr14;
                int i53 = 1;
                int i54 = 32;
                if (iArr13 != null) {
                    int i55 = 0;
                    while (i55 < iArr13.length) {
                        if ((q(iArr13[i55]) >> i53) == i54) {
                            int iF = f(hVar3, iArr13[i55]);
                            cArr = cArr2;
                            d(iF + 2, cArr, true, qVar.r(hVar3.i, hVar3.j, hVar3.l, hVar3.m, hVar3.n, x(iF, cArr2), true));
                        } else {
                            cArr = cArr2;
                        }
                        i55++;
                        cArr2 = cArr;
                        i44 = i44;
                        hVar3 = hVar3;
                        iArr13 = iArr13;
                        i54 = 32;
                        i53 = 1;
                    }
                }
                char[] cArr3 = cArr2;
                h hVar4 = hVar3;
                int i56 = i44;
                int i57 = 1;
                if (iArr16 != null) {
                    int i58 = 0;
                    while (i58 < iArr16.length) {
                        if ((q(iArr16[i58]) >> i57) == 32) {
                            int iF2 = f(hVar4, iArr16[i58]);
                            d(iF2 + 2, cArr3, true, qVar.r(hVar4.i, hVar4.j, hVar4.l, hVar4.m, hVar4.n, x(iF2, cArr3), false));
                        }
                        i58++;
                        i57 = 1;
                    }
                }
                c cVar3 = cVar;
                while (cVar3 != null) {
                    c cVar4 = cVar3.c;
                    cVar3.c = null;
                    qVar.c(cVar3);
                    cVar3 = cVar4;
                }
                qVar.t(i45, i56);
                return;
            }
            int i59 = i39 - i22;
            p pVar2 = pVarArr[i59];
            if (pVar2 != null) {
                p pVar3 = pVar2.k;
                pVar2.k = null;
                qVar2 = qVar;
                qVar2.n(pVar2);
                if ((hVar3.f5643b & 2) == 0 && (i19 = pVar2.f5656b) > 0) {
                    qVar2.p(i19, pVar2);
                    p pVar4 = pVar3;
                    while (pVar4 != null) {
                        qVar2.p(pVar4.f5656b, pVar2);
                        pVar4 = pVar4.k;
                        i42 = i42;
                    }
                }
            } else {
                qVar2 = qVar;
            }
            int i60 = i42;
            h hVar5 = hVar2;
            int iB = i29;
            while (hVar5 != null) {
                int i61 = hVar5.k;
                if (i61 == i59 || i61 == -1) {
                    if (hVar5.k != -1) {
                        boolean z7 = z5;
                        if (!z7 || z) {
                            i39 = i39;
                            pVarArr = pVarArr;
                            z5 = z7;
                            i18 = iB;
                            qVar.g(-1, hVar5.p, hVar5.r, hVar5.s, hVar5.f5645t);
                        } else {
                            z5 = z7;
                            i18 = iB;
                            i39 = i39;
                            pVarArr = pVarArr;
                            qVar.g(hVar5.o, hVar5.q, hVar5.r, hVar5.s, hVar5.f5645t);
                        }
                    } else {
                        i39 = i39;
                        pVarArr = pVarArr;
                        z5 = z5;
                        i18 = iB;
                    }
                    if (iY8 > 0) {
                        iB = b(i18, z5, z, hVar5);
                        iY8--;
                    } else {
                        iB = i18;
                        hVar5 = null;
                    }
                } else {
                    i3 = i39;
                    pVarArr2 = pVarArr;
                    int i62 = iT2;
                    int i63 = iY5;
                    int i64 = iY4;
                    boolean z8 = z5;
                    int i65 = i60;
                    i4 = i59;
                    i5 = iB;
                    i6 = bArr[i3] & 255;
                    switch (g.N[i6]) {
                        case 0:
                            z = z;
                            i5 = i5;
                            qVar2.i(i6);
                            i39 = i3 + 1;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 1:
                            qVar2.k(i6, bArr[i3 + 1]);
                            i39 = i3 + 2;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 2:
                            z = z;
                            i5 = i5;
                            qVar2.k(i6, w(i3 + 1));
                            i39 = i3 + 3;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 3:
                            qVar2.E(i6, bArr[i3 + 1] & 255);
                            i39 = i3 + 2;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 4:
                            z = z;
                            i5 = i5;
                            if (i6 > 54) {
                                int i66 = i6 - 59;
                                qVar2.E((i66 >> 2) + 54, i66 & 3);
                            } else {
                                int i67 = i6 - 26;
                                qVar2.E((i67 >> 2) + 21, i67 & 3);
                            }
                            i39 = i3 + 1;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 5:
                            z = z;
                            i5 = i5;
                            qVar2.D(i6, r(i3 + 1, cArr2));
                            i39 = i3 + 3;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 6:
                        case 7:
                            z = z;
                            i7 = this.f5637b[y(i3 + 1)];
                            if (bArr[i7 - 1] == 11) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            strR = r(i7, cArr2);
                            int i68 = this.f5637b[y(i7 + 2)];
                            strX2 = x(i68, cArr2);
                            strX3 = x(i68 + 2, cArr2);
                            if (i6 < 182) {
                                qVar2.f(i6, strR, strX2, strX3);
                            } else {
                                qVar.v(i6, strR, strX2, strX3, z2);
                            }
                            if (i6 == 185) {
                                i39 = i3 + 5;
                            } else {
                                i39 = i3 + 3;
                            }
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 8:
                            int i69 = this.f5637b[y(i3 + 1)];
                            int i70 = hVar3.d[y(i69)];
                            m mVar = (m) s(y(i70), cArr2);
                            iY = y(i70 + 2);
                            objArr = new Object[iY];
                            i8 = i70 + 4;
                            for (i9 = 0; i9 < iY; i9++) {
                                objArr[i9] = s(y(i8), cArr2);
                                i8 += 2;
                            }
                            int i71 = this.f5637b[y(i69 + 2)];
                            qVar2.l(x(i71, cArr2), x(i71 + 2, cArr2), mVar, objArr);
                            i39 = i3 + 5;
                            break;
                        case 9:
                            qVar2.m(i6, pVarArr2[i4 + w(i3 + 1)]);
                            i39 = i3 + 3;
                            break;
                        case 10:
                            qVar2.m(i6 - 33, pVarArr2[i4 + t(i3 + 1)]);
                            i39 = i3 + 5;
                            break;
                        case 11:
                            z = z;
                            qVar2.o(s(bArr[i3 + 1] & 255, cArr2));
                            i39 = i3 + 2;
                            break;
                        case 12:
                            qVar2.o(s(y(i3 + 1), cArr2));
                            i39 = i3 + 3;
                            break;
                        case 13:
                            qVar2.h(bArr[i3 + 1] & 255, bArr[i3 + 2]);
                            i39 = i3 + 3;
                            break;
                        case 14:
                            int i72 = (i3 + 4) - (i4 & 3);
                            int iT7 = i4 + t(i72);
                            int iT8 = t(i72 + 4);
                            int iT9 = t(i72 + 8);
                            i10 = (iT9 - iT8) + 1;
                            pVarArr3 = new p[i10];
                            z = z;
                            i11 = i72 + 12;
                            for (i12 = 0; i12 < i10; i12++) {
                                pVarArr3[i12] = pVarArr2[i4 + t(i11)];
                                i11 += 4;
                            }
                            qVar2.z(iT8, iT9, pVarArr2[iT7], pVarArr3);
                            i39 = i11;
                            break;
                        case 15:
                            int i73 = (i3 + 4) - (i4 & 3);
                            int iT10 = t(i73) + i4;
                            iT = t(i73 + 4);
                            iArr2 = new int[iT];
                            pVarArr4 = new p[iT];
                            i13 = i73 + 8;
                            i14 = 0;
                            while (i14 < iT) {
                                iArr2[i14] = t(i13);
                                pVarArr4[i14] = pVarArr2[t(i13 + 4) + i4];
                                i13 += 8;
                                i14++;
                                iT = iT;
                            }
                            qVar2.s(pVarArr2[iT10], iArr2, pVarArr4);
                            i39 = i13;
                            z = z;
                            break;
                        case 16:
                        default:
                            z = z;
                            i5 = i5;
                            qVar2.w(r(i3 + 1, cArr2), bArr[i3 + 3] & 255);
                            i39 = i3 + 4;
                            i40 = i40;
                            iY9 = iY9;
                            iArr12 = iArr12;
                            break;
                        case 17:
                            i15 = bArr[i3 + 1] & 255;
                            if (i15 == 132) {
                                qVar2.h(y(i3 + 2), w(i3 + 4));
                                i16 = i3 + 6;
                            } else {
                                qVar2.E(i15, y(i3 + 2));
                                i16 = i3 + 4;
                            }
                            i39 = i16;
                            z = z;
                            break;
                    }
                    while (iArr12 != null && i40 < iArr12.length && iY9 <= i4) {
                        if (iY9 == i4) {
                            int iF3 = f(hVar3, iArr12[i40]);
                            d(iF3 + 2, cArr2, true, qVar2.j(hVar3.i, hVar3.j, x(iF3, cArr2), true));
                        }
                        i40++;
                        iY9 = (i40 < iArr12.length || q(iArr12[i40]) < 67) ? -1 : y(iArr12[i40] + 1);
                    }
                    i17 = i41;
                    iY2 = iY10;
                    iArr3 = iArr11;
                    while (iArr3 != null && i17 < iArr3.length && iY2 <= i4) {
                        if (iY2 == i4) {
                            int iF4 = f(hVar3, iArr3[i17]);
                            d(iF4 + 2, cArr2, true, qVar2.j(hVar3.i, hVar3.j, x(iF4, cArr2), false));
                        }
                        i17++;
                        iY2 = (i17 < iArr3.length || q(iArr3[i17]) < 67) ? -1 : y(iArr3[i17] + 1);
                        i40 = i40;
                        iY9 = iY9;
                        hVar5 = hVar5;
                    }
                    i40 = i40;
                    iY10 = iY2;
                    iArr11 = iArr3;
                    iArr12 = iArr12;
                    z5 = z8;
                    iY9 = iY9;
                    i37 = i65;
                    hVar2 = hVar5;
                    pVarArr = pVarArr2;
                    iY4 = i64;
                    iY5 = i63;
                    iT2 = i62;
                    i29 = i5;
                    z = z;
                    i41 = i17;
                }
            }
            i3 = i39;
            pVarArr2 = pVarArr;
            int i610 = iT2;
            int i611 = iY5;
            int i612 = iY4;
            boolean z9 = z5;
            int i613 = i60;
            i4 = i59;
            i5 = iB;
            i6 = bArr[i3] & 255;
            switch (g.N[i6]) {
                case 0:
                    z = z;
                    i5 = i5;
                    qVar2.i(i6);
                    i39 = i3 + 1;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 1:
                    qVar2.k(i6, bArr[i3 + 1]);
                    i39 = i3 + 2;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 2:
                    z = z;
                    i5 = i5;
                    qVar2.k(i6, w(i3 + 1));
                    i39 = i3 + 3;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 3:
                    qVar2.E(i6, bArr[i3 + 1] & 255);
                    i39 = i3 + 2;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 4:
                    z = z;
                    i5 = i5;
                    if (i6 > 54) {
                        int i614 = i6 - 59;
                        qVar2.E((i614 >> 2) + 54, i614 & 3);
                    } else {
                        int i615 = i6 - 26;
                        qVar2.E((i615 >> 2) + 21, i615 & 3);
                    }
                    i39 = i3 + 1;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 5:
                    z = z;
                    i5 = i5;
                    qVar2.D(i6, r(i3 + 1, cArr2));
                    i39 = i3 + 3;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 6:
                case 7:
                    z = z;
                    i7 = this.f5637b[y(i3 + 1)];
                    if (bArr[i7 - 1] == 11) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    strR = r(i7, cArr2);
                    int i616 = this.f5637b[y(i7 + 2)];
                    strX2 = x(i616, cArr2);
                    strX3 = x(i616 + 2, cArr2);
                    if (i6 < 182) {
                        qVar2.f(i6, strR, strX2, strX3);
                    } else {
                        qVar.v(i6, strR, strX2, strX3, z2);
                    }
                    if (i6 == 185) {
                        i39 = i3 + 5;
                    } else {
                        i39 = i3 + 3;
                    }
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 8:
                    int i617 = this.f5637b[y(i3 + 1)];
                    int i74 = hVar3.d[y(i617)];
                    m mVar2 = (m) s(y(i74), cArr2);
                    iY = y(i74 + 2);
                    objArr = new Object[iY];
                    i8 = i74 + 4;
                    while (i9 < iY) {
                        objArr[i9] = s(y(i8), cArr2);
                        i8 += 2;
                    }
                    int i75 = this.f5637b[y(i617 + 2)];
                    qVar2.l(x(i75, cArr2), x(i75 + 2, cArr2), mVar2, objArr);
                    i39 = i3 + 5;
                    break;
                case 9:
                    qVar2.m(i6, pVarArr2[i4 + w(i3 + 1)]);
                    i39 = i3 + 3;
                    break;
                case 10:
                    qVar2.m(i6 - 33, pVarArr2[i4 + t(i3 + 1)]);
                    i39 = i3 + 5;
                    break;
                case 11:
                    z = z;
                    qVar2.o(s(bArr[i3 + 1] & 255, cArr2));
                    i39 = i3 + 2;
                    break;
                case 12:
                    qVar2.o(s(y(i3 + 1), cArr2));
                    i39 = i3 + 3;
                    break;
                case 13:
                    qVar2.h(bArr[i3 + 1] & 255, bArr[i3 + 2]);
                    i39 = i3 + 3;
                    break;
                case 14:
                    int i76 = (i3 + 4) - (i4 & 3);
                    int iT11 = i4 + t(i76);
                    int iT12 = t(i76 + 4);
                    int iT13 = t(i76 + 8);
                    i10 = (iT13 - iT12) + 1;
                    pVarArr3 = new p[i10];
                    z = z;
                    i11 = i76 + 12;
                    while (i12 < i10) {
                        pVarArr3[i12] = pVarArr2[i4 + t(i11)];
                        i11 += 4;
                    }
                    qVar2.z(iT12, iT13, pVarArr2[iT11], pVarArr3);
                    i39 = i11;
                    break;
                case 15:
                    int i77 = (i3 + 4) - (i4 & 3);
                    int iT14 = t(i77) + i4;
                    iT = t(i77 + 4);
                    iArr2 = new int[iT];
                    pVarArr4 = new p[iT];
                    i13 = i77 + 8;
                    i14 = 0;
                    while (i14 < iT) {
                        iArr2[i14] = t(i13);
                        pVarArr4[i14] = pVarArr2[t(i13 + 4) + i4];
                        i13 += 8;
                        i14++;
                        iT = iT;
                    }
                    qVar2.s(pVarArr2[iT14], iArr2, pVarArr4);
                    i39 = i13;
                    z = z;
                    break;
                case 16:
                default:
                    z = z;
                    i5 = i5;
                    qVar2.w(r(i3 + 1, cArr2), bArr[i3 + 3] & 255);
                    i39 = i3 + 4;
                    i40 = i40;
                    iY9 = iY9;
                    iArr12 = iArr12;
                    break;
                case 17:
                    i15 = bArr[i3 + 1] & 255;
                    if (i15 == 132) {
                        qVar2.h(y(i3 + 2), w(i3 + 4));
                        i16 = i3 + 6;
                    } else {
                        qVar2.E(i15, y(i3 + 2));
                        i16 = i3 + 4;
                    }
                    i39 = i16;
                    z = z;
                    break;
            }
            while (iArr12 != null) {
                if (iY9 == i4) {
                    int iF5 = f(hVar3, iArr12[i40]);
                    d(iF5 + 2, cArr2, true, qVar2.j(hVar3.i, hVar3.j, x(iF5, cArr2), true));
                }
                i40++;
                if (i40 < iArr12.length) {
                }
            }
            i17 = i41;
            iY2 = iY10;
            iArr3 = iArr11;
            while (iArr3 != null) {
                if (iY2 == i4) {
                    int iF6 = f(hVar3, iArr3[i17]);
                    d(iF6 + 2, cArr2, true, qVar2.j(hVar3.i, hVar3.j, x(iF6, cArr2), false));
                }
                i17++;
                if (i17 < iArr3.length) {
                }
                i40 = i40;
                iY9 = iY9;
                hVar5 = hVar5;
            }
            i40 = i40;
            iY10 = iY2;
            iArr11 = iArr3;
            iArr12 = iArr12;
            z5 = z9;
            iY9 = iY9;
            i37 = i613;
            hVar2 = hVar5;
            pVarArr = pVarArr2;
            iY4 = i612;
            iY5 = i611;
            iT2 = i610;
            i29 = i5;
            z = z;
            i41 = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    private int[] l(q qVar, h hVar, int i, boolean z) {
        int i2;
        char[] cArr = hVar.c;
        int iY = y(i);
        int[] iArr = new int[iY];
        int iD = i + 2;
        for (int i3 = 0; i3 < iY; i3++) {
            iArr[i3] = iD;
            int iT = t(iD);
            int i4 = iT >>> 24;
            if (i4 == 0 || i4 == 1) {
                i2 = iD + 2;
            } else {
                if (i4 != 64 && i4 != 65) {
                    switch (i4) {
                        case 19:
                        case 20:
                        case 21:
                            i2 = iD + 1;
                            break;
                        case 22:
                            i2 = iD + 2;
                            break;
                        default:
                            switch (i4) {
                                case 71:
                                case 72:
                                case 73:
                                case 74:
                                case 75:
                                    i2 = iD + 4;
                                    break;
                            }
                            break;
                    }
                } else {
                    for (int iY2 = y(iD + 1); iY2 > 0; iY2--) {
                        int iY3 = y(iD + 3);
                        int iY4 = y(iD + 5);
                        u(iY3, hVar.h);
                        u(iY3 + iY4, hVar.h);
                        iD += 6;
                    }
                }
                i2 = iD + 3;
            }
            int iQ = q(i2);
            if (i4 == 66) {
                u uVar = iQ != 0 ? new u(this.a, i2) : null;
                int i5 = i2 + (iQ * 2) + 1;
                iD = d(i5 + 2, cArr, true, qVar.A(iT, uVar, x(i5, cArr), z));
            } else {
                iD = d(i2 + 3 + (iQ * 2), cArr, true, null);
            }
        }
        return iArr;
    }

    private int o(f fVar, h hVar, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        String[] strArr;
        int i5;
        int i6;
        char[] cArr = hVar.c;
        hVar.f5644e = y(i);
        hVar.f = x(i + 2, cArr);
        hVar.g = x(i + 4, cArr);
        int i7 = i + 6;
        int iT = i7;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        String[] strArr2 = null;
        String strX = null;
        c cVar = null;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int iY = y(i7); iY > 0; iY--) {
            String strX2 = x(iT + 2, cArr);
            int i18 = i8;
            if (!"Code".equals(strX2)) {
                if ("Exceptions".equals(strX2)) {
                    int iY2 = y(iT + 8);
                    strArr2 = new String[iY2];
                    i2 = i9;
                    int i19 = iT + 10;
                    for (int i20 = 0; i20 < iY2; i20++) {
                        strArr2[i20] = r(i19, cArr);
                        i19 += 2;
                    }
                    i15 = i19;
                } else {
                    i2 = i9;
                    if ("Signature".equals(strX2)) {
                        strX = x(iT + 8, cArr);
                    } else {
                        if ("Deprecated".equals(strX2)) {
                            i5 = hVar.f5644e;
                            i6 = 131072;
                        } else if ("RuntimeVisibleAnnotations".equals(strX2)) {
                            i13 = iT + 8;
                        } else if ("RuntimeVisibleTypeAnnotations".equals(strX2)) {
                            i10 = iT + 8;
                        } else if ("AnnotationDefault".equals(strX2)) {
                            i11 = iT + 8;
                        } else if ("Synthetic".equals(strX2)) {
                            i5 = hVar.f5644e;
                            i6 = 266240;
                        } else if ("RuntimeInvisibleAnnotations".equals(strX2)) {
                            i12 = iT + 8;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(strX2)) {
                            i9 = iT + 8;
                            i8 = i18;
                        } else if ("RuntimeVisibleParameterAnnotations".equals(strX2)) {
                            i16 = iT + 8;
                        } else if ("RuntimeInvisibleParameterAnnotations".equals(strX2)) {
                            i8 = iT + 8;
                            i9 = i2;
                        } else if ("MethodParameters".equals(strX2)) {
                            i14 = iT + 8;
                        } else {
                            i3 = i18;
                            i4 = i2;
                            i10 = i10;
                            i11 = i11;
                            i12 = i12;
                            i13 = i13;
                            strArr = strArr2;
                            strX = strX;
                            c cVarI = i(hVar.a, strX2, iT + 8, t(iT + 4), cArr, -1, null);
                            if (cVarI != null) {
                                cVarI.c = cVar;
                                cVar = cVarI;
                            }
                            i11 = i11;
                            strArr2 = strArr;
                            strX = strX;
                            i8 = i3;
                            i9 = i4;
                            i10 = i10;
                            i12 = i12;
                            i13 = i13;
                        }
                        hVar.f5644e = i5 | i6;
                        i4 = i2;
                        i3 = i18;
                        strArr = strArr2;
                        i11 = i11;
                        strArr2 = strArr;
                        strX = strX;
                        i8 = i3;
                        i9 = i4;
                        i10 = i10;
                        i12 = i12;
                        i13 = i13;
                    }
                }
                i9 = i2;
                i8 = i18;
            } else if ((hVar.f5643b & 1) == 0) {
                i17 = iT + 8;
                i8 = i18;
            } else {
                i4 = i9;
                i3 = i18;
                strArr = strArr2;
                i11 = i11;
                strArr2 = strArr;
                strX = strX;
                i8 = i3;
                i9 = i4;
                i10 = i10;
                i12 = i12;
                i13 = i13;
            }
            iT += t(iT + 4) + 6;
        }
        int i21 = i8;
        int i22 = i9;
        int i23 = i10;
        int i24 = i11;
        int i25 = i12;
        int i26 = i13;
        String[] strArr3 = strArr2;
        String str = strX;
        int i27 = iT + 2;
        q qVarG = fVar.g(hVar.f5644e, hVar.f, hVar.g, str, strArr3);
        if (qVarG == null) {
            return i27;
        }
        if (qVarG instanceof r) {
            r rVar = (r) qVarG;
            if (rVar.c.a == this && str == rVar.h) {
                if (strArr3 == null) {
                    z = rVar.k == 0;
                } else if (strArr3.length == rVar.k) {
                    int length = strArr3.length - 1;
                    while (true) {
                        if (length >= 0) {
                            int i28 = i15 - 2;
                            if (rVar.l[length] == y(i28)) {
                                length--;
                                i15 = i28;
                            }
                        }
                    }
                }
                if (z) {
                    rVar.i = i7;
                    rVar.j = i27 - i7;
                    return i27;
                }
            }
        }
        if (i14 != 0) {
            int i29 = this.a[i14] & 255;
            int i30 = i14 + 1;
            while (i29 > 0) {
                qVarG.x(x(i30, cArr), y(i30 + 2));
                i29--;
                i30 += 4;
            }
        }
        if (i24 != 0) {
            a aVarB = qVarG.b();
            c(i24, cArr, null, aVarB);
            if (aVarB != null) {
                aVarB.d();
            }
        }
        if (i26 != 0) {
            int iD = i26 + 2;
            for (int iY3 = y(i26); iY3 > 0; iY3--) {
                iD = d(iD + 2, cArr, true, qVarG.a(x(iD, cArr), true));
            }
        }
        if (i25 != 0) {
            int iY4 = y(i25);
            int iD2 = i25 + 2;
            while (iY4 > 0) {
                iY4--;
                iD2 = d(iD2 + 2, cArr, true, qVarG.a(x(iD2, cArr), false));
            }
        }
        if (i23 != 0) {
            int iD3 = i23 + 2;
            for (int iY5 = y(i23); iY5 > 0; iY5--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, qVarG.C(hVar.i, hVar.j, x(iF, cArr), true));
            }
        }
        if (i22 != 0) {
            int iD4 = i22 + 2;
            for (int iY6 = y(i22); iY6 > 0; iY6--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, qVarG.C(hVar.i, hVar.j, x(iF2, cArr), false));
            }
        }
        int i31 = i16;
        if (i31 != 0) {
            p(qVarG, hVar, i31, true);
        }
        if (i21 != 0) {
            p(qVarG, hVar, i21, false);
        }
        while (cVar != null) {
            c cVar2 = cVar.c;
            cVar.c = null;
            qVarG.c(cVar);
            cVar = cVar2;
        }
        int i32 = i17;
        if (i32 != 0) {
            qVarG.d();
            k(qVarG, hVar, i32);
        }
        qVarG.e();
        return i27;
    }

    private void p(q qVar, h hVar, int i, boolean z) {
        int iD = i + 1;
        int i2 = this.a[i] & 255;
        int length = t.e(hVar.g).length - i2;
        int i3 = 0;
        while (i3 < length) {
            a aVarY = qVar.y(i3, "Ljava/lang/Synthetic;", false);
            if (aVarY != null) {
                aVarY.d();
            }
            i3++;
        }
        char[] cArr = hVar.c;
        while (i3 < i2 + length) {
            iD += 2;
            for (int iY = y(iD); iY > 0; iY--) {
                iD = d(iD + 2, cArr, true, qVar.y(i3, x(iD, cArr), z));
            }
            i3++;
        }
    }

    public void m(f fVar, int i) {
        n(fVar, new c[0], i);
    }

    public void n(f fVar, c[] cVarArr, int i) {
        int i2;
        String str;
        String str2;
        String[] strArr;
        String str3;
        c cVar;
        int i3;
        int i4 = this.f5638e;
        char[] cArr = new char[this.d];
        h hVar = new h();
        hVar.a = cVarArr;
        hVar.f5643b = i;
        hVar.c = cArr;
        int iY = y(i4);
        String strR = r(i4 + 2, cArr);
        String strR2 = r(i4 + 4, cArr);
        int iY2 = y(i4 + 6);
        String[] strArr2 = new String[iY2];
        int i5 = i4 + 8;
        for (int i6 = 0; i6 < iY2; i6++) {
            strArr2[i6] = r(i5, cArr);
            i5 += 2;
        }
        int iA = a();
        int iT = iA;
        int i7 = iY;
        int iY3 = y(iA);
        int i8 = 0;
        String strX = null;
        String strH = null;
        String strX2 = null;
        String strX3 = null;
        String str4 = null;
        String strX4 = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        c cVar2 = null;
        while (iY3 > 0) {
            String strX5 = x(iT + 2, cArr);
            if ("SourceFile".equals(strX5)) {
                strX2 = x(iT + 8, cArr);
            } else if ("InnerClasses".equals(strX5)) {
                i12 = iT + 8;
            } else if ("EnclosingMethod".equals(strX5)) {
                String strR3 = r(iT + 8, cArr);
                int iY4 = y(iT + 10);
                if (iY4 != 0) {
                    strX4 = x(this.f5637b[iY4], cArr);
                    strX = x(this.f5637b[iY4] + 2, cArr);
                }
                str4 = strR3;
            } else if ("Signature".equals(strX5)) {
                strX3 = x(iT + 8, cArr);
            } else if ("RuntimeVisibleAnnotations".equals(strX5)) {
                i8 = iT + 8;
            } else if ("RuntimeVisibleTypeAnnotations".equals(strX5)) {
                i10 = iT + 8;
            } else {
                if ("Deprecated".equals(strX5)) {
                    i3 = 131072;
                } else {
                    if ("Synthetic".equals(strX5)) {
                        i3 = 266240;
                    } else if ("SourceDebugExtension".equals(strX5)) {
                        int iT2 = t(iT + 4);
                        strH = h(iT + 8, iT2, new char[iT2]);
                    } else if ("RuntimeInvisibleAnnotations".equals(strX5)) {
                        i9 = iT + 8;
                    } else if ("RuntimeInvisibleTypeAnnotations".equals(strX5)) {
                        i11 = iT + 8;
                    } else {
                        if ("BootstrapMethods".equals(strX5)) {
                            int iY5 = y(iT + 8);
                            int[] iArr = new int[iY5];
                            int iY6 = iT + 10;
                            int i13 = 0;
                            while (i13 < iY5) {
                                iArr[i13] = iY6;
                                iY6 += (y(iY6 + 2) + 2) << 1;
                                i13++;
                                i8 = i8;
                            }
                            hVar.d = iArr;
                            str = strX;
                            str2 = strH;
                            str3 = strX2;
                            strArr = strArr2;
                            cVar = cVar2;
                            i2 = i8;
                        } else {
                            i2 = i8;
                            str = strX;
                            str2 = strH;
                            strArr = strArr2;
                            str3 = strX2;
                            c cVarI = i(cVarArr, strX5, iT + 8, t(iT + 4), cArr, -1, null);
                            cVar = cVar2;
                            if (cVarI != null) {
                                cVarI.c = cVar;
                                cVar2 = cVarI;
                            }
                            strX2 = str3;
                            i8 = i2;
                            strX = str;
                            strH = str2;
                        }
                        cVar2 = cVar;
                        strX2 = str3;
                        i8 = i2;
                        strX = str;
                        strH = str2;
                    }
                    iT += t(iT + 4) + 6;
                    iY3--;
                    strArr2 = strArr;
                }
                i7 |= i3;
            }
            strArr = strArr2;
            iT += t(iT + 4) + 6;
            iY3--;
            strArr2 = strArr;
        }
        int i14 = i8;
        String str5 = strX;
        String str6 = strH;
        String str7 = strX2;
        c cVar3 = cVar2;
        fVar.a(t(this.f5637b[1] - 7), i7, strR, strX3, strR2, strArr2);
        if ((i & 2) == 0 && (str7 != null || str6 != null)) {
            fVar.i(str7, str6);
        }
        String str8 = str4;
        if (str8 != null) {
            fVar.h(str8, strX4, str5);
        }
        if (i14 != 0) {
            int iD = i14 + 2;
            for (int iY7 = y(i14); iY7 > 0; iY7--) {
                iD = d(iD + 2, cArr, true, fVar.b(x(iD, cArr), true));
            }
        }
        int i15 = i9;
        if (i15 != 0) {
            int iD2 = i15 + 2;
            for (int iY8 = y(i15); iY8 > 0; iY8--) {
                iD2 = d(iD2 + 2, cArr, true, fVar.b(x(iD2, cArr), false));
            }
        }
        int i16 = i10;
        if (i16 != 0) {
            int iD3 = i16 + 2;
            for (int iY9 = y(i16); iY9 > 0; iY9--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, fVar.j(hVar.i, hVar.j, x(iF, cArr), true));
            }
        }
        int i17 = i11;
        if (i17 != 0) {
            int iD4 = i17 + 2;
            for (int iY10 = y(i17); iY10 > 0; iY10--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, fVar.j(hVar.i, hVar.j, x(iF2, cArr), false));
            }
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.c;
            cVar3.c = null;
            fVar.c(cVar3);
            cVar3 = cVar4;
        }
        int i18 = i12;
        if (i18 != 0) {
            int i19 = i18 + 2;
            for (int iY11 = y(i18); iY11 > 0; iY11--) {
                fVar.f(r(i19, cArr), r(i19 + 2, cArr), x(i19 + 4, cArr), y(i19 + 6));
                i19 += 8;
            }
        }
        int iE = this.f5638e + 10 + (iY2 * 2);
        for (int iY12 = y(iE - 2); iY12 > 0; iY12--) {
            iE = e(fVar, hVar, iE);
        }
        int iO = iE + 2;
        for (int iY13 = y(iO - 2); iY13 > 0; iY13--) {
            iO = o(fVar, hVar, iO);
        }
        fVar.d();
    }

    public int q(int i) {
        return this.a[i] & 255;
    }

    public String r(int i, char[] cArr) {
        return x(this.f5637b[y(i)], cArr);
    }

    public Object s(int i, char[] cArr) {
        int i2 = this.f5637b[i];
        byte b2 = this.a[i2 - 1];
        if (b2 == 16) {
            return t.l(x(i2, cArr));
        }
        switch (b2) {
            case 3:
                return new Integer(t(i2));
            case 4:
                return new Float(Float.intBitsToFloat(t(i2)));
            case 5:
                return new Long(v(i2));
            case 6:
                return new Double(Double.longBitsToDouble(v(i2)));
            case 7:
                return t.m(x(i2, cArr));
            case 8:
                return x(i2, cArr);
            default:
                int iQ = q(i2);
                int[] iArr = this.f5637b;
                int i3 = iArr[y(i2 + 1)];
                String strR = r(i3, cArr);
                int i4 = iArr[y(i3 + 2)];
                return new m(iQ, strR, x(i4, cArr), x(i4 + 2, cArr));
        }
    }

    public int t(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    protected p u(int i, p[] pVarArr) {
        if (pVarArr[i] == null) {
            pVarArr[i] = new p();
        }
        return pVarArr[i];
    }

    public long v(int i) {
        return (((long) t(i)) << 32) | (((long) t(i + 4)) & 4294967295L);
    }

    public short w(int i) {
        byte[] bArr = this.a;
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    public String x(int i, char[] cArr) {
        int iY = y(i);
        if (i == 0 || iY == 0) {
            return null;
        }
        String[] strArr = this.c;
        String str = strArr[iY];
        if (str != null) {
            return str;
        }
        int i2 = this.f5637b[iY];
        String strH = h(i2 + 2, y(i2), cArr);
        strArr[iY] = strH;
        return strH;
    }

    public int y(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
