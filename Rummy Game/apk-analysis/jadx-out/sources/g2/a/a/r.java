package g2.a.a;

import com.google.logging.type.LogSeverity;

/* JADX INFO: loaded from: classes4.dex */
class r extends q {
    private d A;
    private int B;
    private int[] C;
    private int[] D;
    private int E;
    private n F;
    private n G;
    private int H;
    private d I;
    private int J;
    private d K;
    private int L;
    private d M;
    private int N;
    private d O;
    private int P;
    private b Q;
    private b R;
    private c S;
    private boolean T;
    private int U;
    private final int V;
    private p W;
    private p X;
    private p Y;
    private int Z;
    private int a0;
    final g c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5659e;
    private final int f;
    private final String g;
    String h;
    int i;
    int j;
    int k;
    int[] l;
    private d m;
    private b n;
    private b o;
    private b p;
    private b q;
    private b[] r;
    private b[] s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5660t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f5661u;
    private d v;
    private int w;
    private int x;
    private int y;
    private int z;

    r(g gVar, int i, String str, String str2, String str3, String[] strArr, boolean z, boolean z2) {
        super(327680);
        this.v = new d();
        if (gVar.I == null) {
            gVar.I = this;
        } else {
            gVar.J.f5658b = this;
        }
        gVar.J = this;
        this.c = gVar;
        this.d = i;
        if ("<init>".equals(str)) {
            this.d |= 524288;
        }
        this.f5659e = gVar.N(str);
        this.f = gVar.N(str2);
        this.g = str2;
        this.h = str3;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.k = length;
            this.l = new int[length];
            for (int i2 = 0; i2 < this.k; i2++) {
                this.l[i2] = gVar.H(strArr[i2]);
            }
        }
        this.V = z2 ? 0 : z ? 1 : 2;
        if (z || z2) {
            int iF = t.f(this.g) >> 2;
            iF = (i & 8) != 0 ? iF - 1 : iF;
            this.x = iF;
            this.y = iF;
            p pVar = new p();
            this.W = pVar;
            pVar.a |= 8;
            n(pVar);
        }
    }

    private int G(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.D;
        if (iArr == null || iArr.length < i4) {
            this.D = new int[i4];
        }
        int[] iArr2 = this.D;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
        return 3;
    }

    static int H(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    static int I(int[] iArr, int[] iArr2, int i, int i2) {
        int i3 = i2 - i;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (i < iArr[i4] && iArr[i4] <= i2) {
                i3 += iArr2[i4];
            } else if (i2 < iArr[i4] && iArr[i4] <= i) {
                i3 -= iArr2[i4];
            }
        }
        return i3;
    }

    private void J(int i, int i2) {
        char c;
        d dVar;
        int iH;
        while (i < i2) {
            int i3 = this.D[i];
            int i4 = (-268435456) & i3;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 267386880;
                if (i6 != 24117248) {
                    if (i6 != 25165824) {
                        this.A.e(i5);
                    } else {
                        dVar = this.A;
                        dVar.e(8);
                        iH = this.c.k[i5].c;
                    }
                    i++;
                } else {
                    dVar = this.A;
                    dVar.e(7);
                    g gVar = this.c;
                    iH = gVar.H(gVar.k[i5].f5655e);
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int i7 = i4 >> 28;
                while (true) {
                    int i8 = i7 - 1;
                    if (i7 > 0) {
                        stringBuffer.append('[');
                        i7 = i8;
                    } else {
                        if ((i3 & 267386880) == 24117248) {
                            stringBuffer.append('L');
                            stringBuffer.append(this.c.k[i3 & 1048575].f5655e);
                            c = ';';
                        } else {
                            int i9 = i3 & 15;
                            if (i9 == 1) {
                                c = 'I';
                            } else if (i9 == 2) {
                                c = 'F';
                            } else if (i9 != 3) {
                                switch (i9) {
                                    case 9:
                                        c = 'Z';
                                        break;
                                    case 10:
                                        c = 'B';
                                        break;
                                    case 11:
                                        c = 'C';
                                        break;
                                    case 12:
                                        c = 'S';
                                        break;
                                    default:
                                        c = 'J';
                                        break;
                                }
                            } else {
                                c = 'D';
                            }
                        }
                        stringBuffer.append(c);
                        dVar = this.A;
                        dVar.e(7);
                        iH = this.c.H(stringBuffer.toString());
                    }
                }
            }
            dVar.i(iH);
            i++;
        }
    }

    private void K(int i, p pVar) {
        i iVar = new i();
        iVar.a = i;
        iVar.f5646b = pVar;
        p pVar2 = this.Y;
        iVar.c = pVar2.j;
        pVar2.j = iVar;
    }

    private void L(Object obj) {
        d dVar;
        int iH;
        if (obj instanceof String) {
            dVar = this.A;
            dVar.e(7);
            iH = this.c.H((String) obj);
        } else if (obj instanceof Integer) {
            this.A.e(((Integer) obj).intValue());
            return;
        } else {
            dVar = this.A;
            dVar.e(8);
            iH = ((p) obj).c;
        }
        dVar.i(iH);
    }

    private void N(p pVar, p[] pVarArr) {
        p pVar2 = this.Y;
        if (pVar2 != null) {
            if (this.V == 0) {
                pVar2.h.f(171, 0, null, null);
                K(0, pVar);
                pVar.a().a |= 16;
                for (int i = 0; i < pVarArr.length; i++) {
                    K(0, pVarArr[i]);
                    pVarArr[i].a().a |= 16;
                }
            } else {
                int i2 = this.Z - 1;
                this.Z = i2;
                K(i2, pVar);
                for (p pVar3 : pVarArr) {
                    K(this.Z, pVar3);
                }
            }
            W();
        }
    }

    static void O(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 8);
        bArr[i + 1] = (byte) i2;
    }

    static void P(int[] iArr, int[] iArr2, p pVar) {
        if ((pVar.a & 4) == 0) {
            pVar.c = I(iArr, iArr2, 0, pVar.c);
            pVar.a |= 4;
        }
    }

    static short Q(byte[] bArr, int i) {
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    private void R() {
        if (this.C != null) {
            if (this.A == null) {
                this.A = new d();
            }
            U();
            this.z++;
        }
        this.C = this.D;
        this.D = null;
    }

    private void S(l lVar) {
        int[] iArr = lVar.f5649b;
        int[] iArr2 = lVar.c;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < iArr.length) {
            int i5 = iArr[i2];
            i4++;
            if (i5 != 16777216) {
                i3 += i4;
                i4 = 0;
            }
            if (i5 == 16777220 || i5 == 16777219) {
                i2++;
            }
            i2++;
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr2.length) {
            int i8 = iArr2[i6];
            i7++;
            if (i8 == 16777220 || i8 == 16777219) {
                i6++;
            }
            i6++;
        }
        int iG = G(lVar.a.c, i3, i7);
        int i9 = 0;
        while (i3 > 0) {
            int i10 = iArr[i9];
            int i11 = iG + 1;
            this.D[iG] = i10;
            if (i10 == 16777220 || i10 == 16777219) {
                i9++;
            }
            i9++;
            i3--;
            iG = i11;
        }
        while (i < iArr2.length) {
            int i12 = iArr2[i];
            int i13 = iG + 1;
            this.D[iG] = i12;
            if (i12 == 16777220 || i12 == 16777219) {
                i++;
            }
            i++;
            iG = i13;
        }
        R();
    }

    static int T(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private void U() {
        int i;
        char c;
        int[] iArr = this.D;
        int i2 = iArr[1];
        int i3 = iArr[2];
        if ((this.c.f5639b & 65535) < 50) {
            d dVar = this.A;
            dVar.i(iArr[0]);
            dVar.i(i2);
            int i4 = i2 + 3;
            J(3, i4);
            this.A.i(i3);
            J(i4, i3 + i4);
            return;
        }
        int[] iArr2 = this.C;
        int i5 = iArr2[1];
        int i6 = this.z == 0 ? iArr[0] : (iArr[0] - iArr2[0]) - 1;
        if (i3 == 0) {
            i = i2 - i5;
            switch (i) {
                case -3:
                case -2:
                case -1:
                    i5 = i2;
                    c = 248;
                    break;
                case 0:
                    c = i6 < 64 ? (char) 0 : (char) 251;
                    break;
                case 1:
                case 2:
                case 3:
                    c = 252;
                    break;
                default:
                    c = 255;
                    break;
            }
        } else if (i2 == i5 && i3 == 1) {
            c = i6 < 63 ? '@' : (char) 247;
            i = 0;
        } else {
            i = 0;
            c = 255;
        }
        if (c != 255) {
            int i7 = 3;
            for (int i8 = 0; i8 < i5; i8++) {
                if (this.D[i7] != this.C[i7]) {
                    c = 255;
                } else {
                    i7++;
                }
            }
        }
        if (c == 0) {
            this.A.e(i6);
            return;
        }
        if (c == '@') {
            this.A.e(i6 + 64);
        } else {
            if (c != 247) {
                if (c == 248) {
                    d dVar2 = this.A;
                    dVar2.e(i + 251);
                    dVar2.i(i6);
                    return;
                }
                if (c == 251) {
                    d dVar3 = this.A;
                    dVar3.e(251);
                    dVar3.i(i6);
                    return;
                } else {
                    if (c == 252) {
                        d dVar4 = this.A;
                        dVar4.e(i + 251);
                        dVar4.i(i6);
                        J(i5 + 3, i2 + 3);
                        return;
                    }
                    d dVar5 = this.A;
                    dVar5.e(255);
                    dVar5.i(i6);
                    dVar5.i(i2);
                    int i9 = i2 + 3;
                    J(3, i9);
                    this.A.i(i3);
                    J(i9, i3 + i9);
                    return;
                }
            }
            d dVar6 = this.A;
            dVar6.e(247);
            dVar6.i(i6);
        }
        J(i2 + 3, i2 + 4);
    }

    private void V() {
        int i;
        char c;
        int iQ;
        int i2;
        int iQ2;
        int i3;
        int i4;
        d dVar = this.v;
        byte[] bArr = dVar.a;
        int[] iArr = new int[0];
        int[] iArr2 = new int[0];
        boolean[] zArr = new boolean[dVar.f5636b];
        int i5 = 3;
        do {
            if (i5 == 3) {
                i5 = 2;
            }
            int iH = 0;
            while (true) {
                i = 218;
                c = 132;
                if (iH < bArr.length) {
                    int i6 = bArr[iH] & 255;
                    switch (g.N[i6]) {
                        case 0:
                        case 4:
                            iH++;
                            i3 = 0;
                            break;
                        case 1:
                        case 3:
                        case 11:
                            iH += 2;
                            i3 = 0;
                            break;
                        case 2:
                        case 5:
                        case 6:
                        case 12:
                        case 13:
                            iH += 3;
                            i3 = 0;
                            break;
                        case 7:
                        case 8:
                        case 10:
                            iH += 5;
                            i3 = 0;
                            break;
                        case 9:
                            if (i6 > 201) {
                                i6 = i6 < 218 ? i6 - 49 : i6 - 20;
                                iQ2 = T(bArr, iH + 1);
                            } else {
                                iQ2 = Q(bArr, iH + 1);
                            }
                            int I = I(iArr, iArr2, iH, iQ2 + iH);
                            if ((I < -32768 || I > 32767) && !zArr[iH]) {
                                int i7 = (i6 == 167 || i6 == 168) ? 2 : 5;
                                zArr[iH] = true;
                                i3 = i7;
                            } else {
                                i3 = 0;
                            }
                            iH += 3;
                            break;
                        case 14:
                            if (i5 != 1) {
                                if (zArr[iH]) {
                                    i3 = 0;
                                } else {
                                    i4 = iH & 3;
                                    zArr[iH] = true;
                                }
                                int i8 = (iH + 4) - (iH & 3);
                                iH = i8 + (((H(bArr, i8 + 8) - H(bArr, i8 + 4)) + 1) * 4) + 12;
                            } else {
                                i4 = -(I(iArr, iArr2, 0, iH) & 3);
                            }
                            i3 = i4;
                            int i9 = (iH + 4) - (iH & 3);
                            iH = i9 + (((H(bArr, i9 + 8) - H(bArr, i9 + 4)) + 1) * 4) + 12;
                            break;
                        case 15:
                            if (i5 == 1) {
                                i3 = -(I(iArr, iArr2, 0, iH) & 3);
                            } else if (zArr[iH]) {
                                i3 = 0;
                            } else {
                                i3 = iH & 3;
                                zArr[iH] = true;
                            }
                            int i10 = (iH + 4) - (iH & 3);
                            iH = i10 + (H(bArr, i10 + 4) * 8) + 8;
                            break;
                        case 17:
                            if ((bArr[iH + 1] & 255) == 132) {
                                iH += 6;
                            }
                            i3 = 0;
                        case 16:
                        default:
                            iH += 4;
                            i3 = 0;
                            break;
                    }
                    if (i3 != 0) {
                        int[] iArr3 = new int[iArr.length + 1];
                        int[] iArr4 = new int[iArr2.length + 1];
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                        System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
                        iArr3[iArr.length] = iH;
                        iArr4[iArr2.length] = i3;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        if (i3 > 0) {
                            i5 = 3;
                        }
                    }
                } else if (i5 < 3) {
                    i5--;
                }
            }
        } while (i5 != 0);
        d dVar2 = new d(this.v.f5636b);
        int i11 = 0;
        while (i11 < this.v.f5636b) {
            int i12 = bArr[i11] & 255;
            switch (g.N[i12]) {
                case 0:
                case 4:
                    dVar2.e(i12);
                    i11++;
                    break;
                case 1:
                case 3:
                case 11:
                    dVar2.f(bArr, i11, 2);
                    i11 += 2;
                    break;
                case 2:
                case 5:
                case 6:
                case 12:
                case 13:
                    dVar2.f(bArr, i11, 3);
                    i11 += 3;
                    break;
                case 7:
                case 8:
                    dVar2.f(bArr, i11, 5);
                    i11 += 5;
                    break;
                case 9:
                    if (i12 > 201) {
                        i12 = i12 < i ? i12 - 49 : i12 - 20;
                        iQ = T(bArr, i11 + 1);
                    } else {
                        iQ = Q(bArr, i11 + 1);
                    }
                    int I2 = I(iArr, iArr2, i11, iQ + i11);
                    if (zArr[i11]) {
                        if (i12 == 167) {
                            dVar2.e(LogSeverity.INFO_VALUE);
                        } else if (i12 == 168) {
                            dVar2.e(201);
                        } else {
                            dVar2.e(i12 <= 166 ? ((i12 + 1) ^ 1) - 1 : i12 ^ 1);
                            dVar2.i(8);
                            dVar2.e(LogSeverity.INFO_VALUE);
                            I2 -= 3;
                        }
                        dVar2.g(I2);
                    } else {
                        dVar2.e(i12);
                        dVar2.i(I2);
                    }
                    i11 += 3;
                    break;
                case 10:
                    int I3 = I(iArr, iArr2, i11, H(bArr, i11 + 1) + i11);
                    dVar2.e(i12);
                    dVar2.g(I3);
                    i11 += 5;
                    break;
                case 14:
                    int i13 = (i11 + 4) - (i11 & 3);
                    dVar2.e(170);
                    dVar2.f(null, 0, (4 - (dVar2.f5636b % 4)) % 4);
                    int iH2 = H(bArr, i13) + i11;
                    int i14 = i13 + 4;
                    dVar2.g(I(iArr, iArr2, i11, iH2));
                    int iH3 = H(bArr, i14);
                    int i15 = i14 + 4;
                    dVar2.g(iH3);
                    i2 = i15 + 4;
                    dVar2.g(H(bArr, i2 - 4));
                    for (int iH4 = (H(bArr, i15) - iH3) + 1; iH4 > 0; iH4--) {
                        int iH5 = H(bArr, i2) + i11;
                        i2 += 4;
                        dVar2.g(I(iArr, iArr2, i11, iH5));
                    }
                    i11 = i2;
                    break;
                case 15:
                    int i16 = (i11 + 4) - (i11 & 3);
                    dVar2.e(171);
                    dVar2.f(null, 0, (4 - (dVar2.f5636b % 4)) % 4);
                    int iH6 = H(bArr, i16) + i11;
                    int i17 = i16 + 4;
                    dVar2.g(I(iArr, iArr2, i11, iH6));
                    int iH7 = H(bArr, i17);
                    i2 = i17 + 4;
                    dVar2.g(iH7);
                    while (iH7 > 0) {
                        dVar2.g(H(bArr, i2));
                        int i18 = i2 + 4;
                        int iH8 = H(bArr, i18) + i11;
                        i2 = i18 + 4;
                        dVar2.g(I(iArr, iArr2, i11, iH8));
                        iH7--;
                    }
                    i11 = i2;
                    break;
                case 16:
                default:
                    dVar2.f(bArr, i11, 4);
                    i11 += 4;
                    break;
                case 17:
                    if ((bArr[i11 + 1] & 255) == c) {
                        dVar2.f(bArr, i11, 6);
                        i11 += 6;
                    } else {
                        dVar2.f(bArr, i11, 4);
                        i11 += 4;
                    }
                    break;
            }
            i = 218;
            c = 132;
        }
        if (this.V == 0) {
            for (p pVar = this.W; pVar != null; pVar = pVar.i) {
                int i19 = pVar.c - 3;
                if (i19 >= 0 && zArr[i19]) {
                    pVar.a |= 16;
                }
                P(iArr, iArr2, pVar);
            }
            if (this.c.k != null) {
                int i20 = 0;
                while (true) {
                    o[] oVarArr = this.c.k;
                    if (i20 < oVarArr.length) {
                        o oVar = oVarArr[i20];
                        if (oVar != null && oVar.f5654b == 31) {
                            oVar.c = I(iArr, iArr2, 0, oVar.c);
                        }
                        i20++;
                    }
                }
            }
        } else if (this.z > 0) {
            this.c.M = true;
        }
        for (n nVar = this.F; nVar != null; nVar = nVar.f) {
            P(iArr, iArr2, nVar.a);
            P(iArr, iArr2, nVar.f5652b);
            P(iArr, iArr2, nVar.c);
        }
        int i21 = 0;
        while (i21 < 2) {
            d dVar3 = i21 == 0 ? this.K : this.M;
            if (dVar3 != null) {
                byte[] bArr2 = dVar3.a;
                for (int i22 = 0; i22 < dVar3.f5636b; i22 += 10) {
                    int iT = T(bArr2, i22);
                    int I4 = I(iArr, iArr2, 0, iT);
                    O(bArr2, i22, I4);
                    int i23 = i22 + 2;
                    O(bArr2, i23, I(iArr, iArr2, 0, iT + T(bArr2, i23)) - I4);
                }
            }
            i21++;
        }
        d dVar4 = this.O;
        if (dVar4 != null) {
            byte[] bArr3 = dVar4.a;
            for (int i24 = 0; i24 < this.O.f5636b; i24 += 4) {
                O(bArr3, i24, I(iArr, iArr2, 0, T(bArr3, i24)));
            }
        }
        for (c cVar = this.S; cVar != null; cVar = cVar.c) {
            p[] pVarArrD = cVar.d();
            if (pVarArrD != null) {
                for (int length = pVarArrD.length - 1; length >= 0; length--) {
                    P(iArr, iArr2, pVarArrD[length]);
                }
            }
        }
        this.v = dVar2;
    }

    private void W() {
        if (this.V == 0) {
            p pVar = new p();
            l lVar = new l();
            pVar.h = lVar;
            lVar.a = pVar;
            d dVar = this.v;
            pVar.g(this, dVar.f5636b, dVar.a);
            this.X.i = pVar;
            this.X = pVar;
        } else {
            this.Y.g = this.a0;
        }
        this.Y = null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x005a. Please report as an issue. */
    private void X() {
        int i;
        int i2;
        int i3;
        int iG = G(0, this.g.length() + 1, 0);
        int i4 = this.d;
        if ((i4 & 8) == 0) {
            if ((i4 & 524288) == 0) {
                int[] iArr = this.D;
                i3 = iG + 1;
                g gVar = this.c;
                iArr[iG] = gVar.D(gVar.o) | 24117248;
            } else {
                i3 = iG + 1;
                this.D[iG] = 6;
            }
            iG = i3;
        }
        int i5 = 1;
        while (true) {
            int i6 = i5 + 1;
            char cCharAt = this.g.charAt(i5);
            if (cCharAt == 'F') {
                i = iG + 1;
                this.D[iG] = 2;
            } else if (cCharAt != 'L') {
                if (cCharAt != 'S' && cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        i = iG + 1;
                        this.D[iG] = 4;
                    } else if (cCharAt != 'Z') {
                        if (cCharAt != '[') {
                            switch (cCharAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case 'D':
                                    i2 = iG + 1;
                                    this.D[iG] = 3;
                                    break;
                            }
                            this.D[1] = iG - 3;
                            R();
                            return;
                        }
                        while (this.g.charAt(i6) == '[') {
                            i6++;
                        }
                        if (this.g.charAt(i6) == 'L') {
                            do {
                                i6++;
                            } while (this.g.charAt(i6) != ';');
                        }
                        i2 = iG + 1;
                        i6++;
                        this.D[iG] = this.c.D(this.g.substring(i5, i6)) | 24117248;
                        i5 = i6;
                        iG = i2;
                    }
                }
                i = iG + 1;
                this.D[iG] = 1;
            } else {
                int i7 = i6;
                while (this.g.charAt(i7) != ';') {
                    i7++;
                }
                this.D[iG] = this.c.D(this.g.substring(i6, i7)) | 24117248;
                iG++;
                i5 = i7 + 1;
            }
            iG = i;
            i5 = i6;
        }
    }

    @Override // g2.a.a.q
    public a A(int i, u uVar, String str, boolean z) {
        d dVar = new d();
        b.g(i, uVar, dVar);
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.Q;
            this.Q = bVar;
        } else {
            bVar.g = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public void B(p pVar, p pVar2, p pVar3, String str) {
        this.E++;
        n nVar = new n();
        nVar.a = pVar;
        nVar.f5652b = pVar2;
        nVar.c = pVar3;
        nVar.d = str;
        nVar.f5653e = str != null ? this.c.H(str) : 0;
        n nVar2 = this.G;
        if (nVar2 == null) {
            this.F = nVar;
        } else {
            nVar2.f = nVar;
        }
        this.G = nVar;
    }

    @Override // g2.a.a.q
    public a C(int i, u uVar, String str, boolean z) {
        d dVar = new d();
        b.g(i, uVar, dVar);
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.p;
            this.p = bVar;
        } else {
            bVar.g = this.q;
            this.q = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public void D(int i, String str) {
        this.P = this.v.f5636b;
        o oVarT = this.c.t(str);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, this.v.f5636b, this.c, oVarT);
            } else if (i == 187) {
                int i2 = this.Z + 1;
                if (i2 > this.a0) {
                    this.a0 = i2;
                }
                this.Z = i2;
            }
        }
        this.v.c(i, oVarT.a);
    }

    @Override // g2.a.a.q
    public void E(int i, int i2) {
        this.P = this.v.f5636b;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, i2, null, null);
            } else if (i == 169) {
                pVar.a |= 256;
                pVar.f = this.Z;
                W();
            } else {
                int i3 = this.Z + l.i[i];
                if (i3 > this.a0) {
                    this.a0 = i3;
                }
                this.Z = i3;
            }
        }
        if (this.V != 2) {
            int i4 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
            if (i4 > this.x) {
                this.x = i4;
            }
        }
        if (i2 >= 4 || i == 169) {
            d dVar = this.v;
            if (i2 >= 256) {
                dVar.e(196);
                dVar.c(i, i2);
            } else {
                dVar.a(i, i2);
            }
        } else {
            this.v.e((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        }
        if (i < 54 || this.V != 0 || this.E <= 0) {
            return;
        }
        n(new p());
    }

    final int F() {
        int length;
        if (this.i != 0) {
            return this.j + 6;
        }
        int i = this.v.f5636b;
        if (i <= 0) {
            length = 8;
        } else {
            if (i > 65536) {
                throw new RuntimeException("Method code too large!");
            }
            this.c.N("Code");
            length = this.v.f5636b + 18 + (this.E * 8) + 8;
            if (this.K != null) {
                this.c.N("LocalVariableTable");
                length += this.K.f5636b + 8;
            }
            if (this.M != null) {
                this.c.N("LocalVariableTypeTable");
                length += this.M.f5636b + 8;
            }
            if (this.O != null) {
                this.c.N("LineNumberTable");
                length += this.O.f5636b + 8;
            }
            if (this.A != null) {
                this.c.N((this.c.f5639b & 65535) >= 50 ? "StackMapTable" : "StackMap");
                length += this.A.f5636b + 8;
            }
            if (this.Q != null) {
                this.c.N("RuntimeVisibleTypeAnnotations");
                length += this.Q.f() + 8;
            }
            if (this.R != null) {
                this.c.N("RuntimeInvisibleTypeAnnotations");
                length += this.R.f() + 8;
            }
            c cVar = this.S;
            if (cVar != null) {
                g gVar = this.c;
                d dVar = this.v;
                length += cVar.b(gVar, dVar.a, dVar.f5636b, this.w, this.x);
            }
        }
        if (this.k > 0) {
            this.c.N("Exceptions");
            length += (this.k * 2) + 8;
        }
        int i2 = this.d;
        if ((i2 & 4096) != 0 && ((65535 & this.c.f5639b) < 49 || (262144 & i2) != 0)) {
            this.c.N("Synthetic");
            length += 6;
        }
        if ((this.d & 131072) != 0) {
            this.c.N("Deprecated");
            length += 6;
        }
        if (this.h != null) {
            this.c.N("Signature");
            this.c.N(this.h);
            length += 8;
        }
        if (this.I != null) {
            this.c.N("MethodParameters");
            length += this.I.f5636b + 7;
        }
        if (this.m != null) {
            this.c.N("AnnotationDefault");
            length += this.m.f5636b + 6;
        }
        if (this.n != null) {
            this.c.N("RuntimeVisibleAnnotations");
            length += this.n.f() + 8;
        }
        if (this.o != null) {
            this.c.N("RuntimeInvisibleAnnotations");
            length += this.o.f() + 8;
        }
        if (this.p != null) {
            this.c.N("RuntimeVisibleTypeAnnotations");
            length += this.p.f() + 8;
        }
        if (this.q != null) {
            this.c.N("RuntimeInvisibleTypeAnnotations");
            length += this.q.f() + 8;
        }
        if (this.r != null) {
            this.c.N("RuntimeVisibleParameterAnnotations");
            b[] bVarArr = this.r;
            length += ((bVarArr.length - this.f5660t) * 2) + 7;
            for (int length2 = bVarArr.length - 1; length2 >= this.f5660t; length2--) {
                b[] bVarArr2 = this.r;
                length += bVarArr2[length2] == null ? 0 : bVarArr2[length2].f();
            }
        }
        if (this.s != null) {
            this.c.N("RuntimeInvisibleParameterAnnotations");
            b[] bVarArr3 = this.s;
            length += ((bVarArr3.length - this.f5660t) * 2) + 7;
            for (int length3 = bVarArr3.length - 1; length3 >= this.f5660t; length3--) {
                b[] bVarArr4 = this.s;
                length += bVarArr4[length3] == null ? 0 : bVarArr4[length3].f();
            }
        }
        c cVar2 = this.f5661u;
        return cVar2 != null ? length + cVar2.b(this.c, null, 0, -1, -1) : length;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0275  */
    final void M(d dVar) {
        int i;
        int i2 = this.d;
        dVar.i(i2 & (~(((i2 & 262144) / 64) | 917504)));
        dVar.i(this.f5659e);
        dVar.i(this.f);
        int i3 = this.i;
        if (i3 != 0) {
            dVar.f(this.c.a.a, i3, this.j);
            return;
        }
        int iA = this.v.f5636b > 0 ? 1 : 0;
        if (this.k > 0) {
            iA++;
        }
        int i4 = this.d;
        if ((i4 & 4096) != 0 && ((this.c.f5639b & 65535) < 49 || (i4 & 262144) != 0)) {
            iA++;
        }
        if ((this.d & 131072) != 0) {
            iA++;
        }
        if (this.h != null) {
            iA++;
        }
        if (this.I != null) {
            iA++;
        }
        if (this.m != null) {
            iA++;
        }
        if (this.n != null) {
            iA++;
        }
        if (this.o != null) {
            iA++;
        }
        if (this.p != null) {
            iA++;
        }
        if (this.q != null) {
            iA++;
        }
        if (this.r != null) {
            iA++;
        }
        if (this.s != null) {
            iA++;
        }
        c cVar = this.f5661u;
        if (cVar != null) {
            iA += cVar.a();
        }
        dVar.i(iA);
        int i5 = this.v.f5636b;
        if (i5 > 0) {
            int iB = i5 + 12 + (this.E * 8);
            d dVar2 = this.K;
            if (dVar2 != null) {
                iB += dVar2.f5636b + 8;
            }
            d dVar3 = this.M;
            if (dVar3 != null) {
                iB += dVar3.f5636b + 8;
            }
            d dVar4 = this.O;
            if (dVar4 != null) {
                iB += dVar4.f5636b + 8;
            }
            d dVar5 = this.A;
            if (dVar5 != null) {
                iB += dVar5.f5636b + 8;
            }
            b bVar = this.Q;
            if (bVar != null) {
                iB += bVar.f() + 8;
            }
            b bVar2 = this.R;
            if (bVar2 != null) {
                iB += bVar2.f() + 8;
            }
            c cVar2 = this.S;
            if (cVar2 != null) {
                g gVar = this.c;
                d dVar6 = this.v;
                iB += cVar2.b(gVar, dVar6.a, dVar6.f5636b, this.w, this.x);
            }
            dVar.i(this.c.N("Code"));
            dVar.g(iB);
            dVar.i(this.w);
            dVar.i(this.x);
            dVar.g(this.v.f5636b);
            d dVar7 = this.v;
            dVar.f(dVar7.a, 0, dVar7.f5636b);
            dVar.i(this.E);
            if (this.E > 0) {
                for (n nVar = this.F; nVar != null; nVar = nVar.f) {
                    dVar.i(nVar.a.c);
                    dVar.i(nVar.f5652b.c);
                    dVar.i(nVar.c.c);
                    dVar.i(nVar.f5653e);
                }
            }
            int iA2 = this.K != null ? 1 : 0;
            if (this.M != null) {
                iA2++;
            }
            if (this.O != null) {
                iA2++;
            }
            if (this.A != null) {
                iA2++;
            }
            if (this.Q != null) {
                iA2++;
            }
            if (this.R != null) {
                iA2++;
            }
            c cVar3 = this.S;
            if (cVar3 != null) {
                iA2 += cVar3.a();
            }
            dVar.i(iA2);
            if (this.K != null) {
                dVar.i(this.c.N("LocalVariableTable"));
                dVar.g(this.K.f5636b + 2);
                dVar.i(this.J);
                d dVar8 = this.K;
                dVar.f(dVar8.a, 0, dVar8.f5636b);
            }
            if (this.M != null) {
                dVar.i(this.c.N("LocalVariableTypeTable"));
                dVar.g(this.M.f5636b + 2);
                dVar.i(this.L);
                d dVar9 = this.M;
                dVar.f(dVar9.a, 0, dVar9.f5636b);
            }
            if (this.O != null) {
                dVar.i(this.c.N("LineNumberTable"));
                dVar.g(this.O.f5636b + 2);
                dVar.i(this.N);
                d dVar10 = this.O;
                dVar.f(dVar10.a, 0, dVar10.f5636b);
            }
            if (this.A != null) {
                dVar.i(this.c.N((this.c.f5639b & 65535) >= 50 ? "StackMapTable" : "StackMap"));
                dVar.g(this.A.f5636b + 2);
                dVar.i(this.z);
                d dVar11 = this.A;
                dVar.f(dVar11.a, 0, dVar11.f5636b);
            }
            if (this.Q != null) {
                dVar.i(this.c.N("RuntimeVisibleTypeAnnotations"));
                this.Q.h(dVar);
            }
            if (this.R != null) {
                dVar.i(this.c.N("RuntimeInvisibleTypeAnnotations"));
                this.R.h(dVar);
            }
            c cVar4 = this.S;
            if (cVar4 != null) {
                g gVar2 = this.c;
                d dVar12 = this.v;
                i = 2;
                cVar4.c(gVar2, dVar12.a, dVar12.f5636b, this.x, this.w, dVar);
            } else {
                i = 2;
            }
        } else {
            i = 2;
        }
        if (this.k > 0) {
            dVar.i(this.c.N("Exceptions"));
            dVar.g((this.k * 2) + i);
            dVar.i(this.k);
            for (int i6 = 0; i6 < this.k; i6++) {
                dVar.i(this.l[i6]);
            }
        }
        int i7 = this.d;
        if ((i7 & 4096) != 0 && ((this.c.f5639b & 65535) < 49 || (i7 & 262144) != 0)) {
            dVar.i(this.c.N("Synthetic"));
            dVar.g(0);
        }
        if ((this.d & 131072) != 0) {
            dVar.i(this.c.N("Deprecated"));
            dVar.g(0);
        }
        if (this.h != null) {
            dVar.i(this.c.N("Signature"));
            dVar.g(i);
            dVar.i(this.c.N(this.h));
        }
        if (this.I != null) {
            dVar.i(this.c.N("MethodParameters"));
            dVar.g(this.I.f5636b + 1);
            dVar.e(this.H);
            d dVar13 = this.I;
            dVar.f(dVar13.a, 0, dVar13.f5636b);
        }
        if (this.m != null) {
            dVar.i(this.c.N("AnnotationDefault"));
            dVar.g(this.m.f5636b);
            d dVar14 = this.m;
            dVar.f(dVar14.a, 0, dVar14.f5636b);
        }
        if (this.n != null) {
            dVar.i(this.c.N("RuntimeVisibleAnnotations"));
            this.n.h(dVar);
        }
        if (this.o != null) {
            dVar.i(this.c.N("RuntimeInvisibleAnnotations"));
            this.o.h(dVar);
        }
        if (this.p != null) {
            dVar.i(this.c.N("RuntimeVisibleTypeAnnotations"));
            this.p.h(dVar);
        }
        if (this.q != null) {
            dVar.i(this.c.N("RuntimeInvisibleTypeAnnotations"));
            this.q.h(dVar);
        }
        if (this.r != null) {
            dVar.i(this.c.N("RuntimeVisibleParameterAnnotations"));
            b.i(this.r, this.f5660t, dVar);
        }
        if (this.s != null) {
            dVar.i(this.c.N("RuntimeInvisibleParameterAnnotations"));
            b.i(this.s, this.f5660t, dVar);
        }
        c cVar5 = this.f5661u;
        if (cVar5 != null) {
            cVar5.c(this.c, null, 0, -1, -1, dVar);
        }
    }

    @Override // g2.a.a.q
    public a a(String str, boolean z) {
        d dVar = new d();
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, 2);
        if (z) {
            bVar.g = this.n;
            this.n = bVar;
        } else {
            bVar.g = this.o;
            this.o = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public a b() {
        d dVar = new d();
        this.m = dVar;
        return new b(this.c, false, dVar, null, 0);
    }

    @Override // g2.a.a.q
    public void c(c cVar) {
        if (cVar.e()) {
            cVar.c = this.S;
            this.S = cVar;
        } else {
            cVar.c = this.f5661u;
            this.f5661u = cVar;
        }
    }

    @Override // g2.a.a.q
    public void d() {
    }

    @Override // g2.a.a.q
    public void e() {
    }

    @Override // g2.a.a.q
    public void f(int i, String str, String str2, String str3) {
        int i2;
        int i3;
        this.P = this.v.f5636b;
        o oVarV = this.c.v(str, str2, str3);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, 0, this.c, oVarV);
            } else {
                char cCharAt = str3.charAt(0);
                int i4 = -2;
                switch (i) {
                    case 178:
                        i2 = this.Z + ((cCharAt == 'D' || cCharAt == 'J') ? 2 : 1);
                        break;
                    case 179:
                        i3 = this.Z;
                        if (cCharAt != 'D' && cCharAt != 'J') {
                            i4 = -1;
                        }
                        i2 = i4 + i3;
                        break;
                    case 180:
                        i2 = this.Z + ((cCharAt == 'D' || cCharAt == 'J') ? 1 : 0);
                        break;
                    default:
                        i3 = this.Z;
                        if (cCharAt == 'D' || cCharAt == 'J') {
                            i4 = -3;
                        }
                        i2 = i4 + i3;
                        break;
                }
                if (i2 > this.a0) {
                    this.a0 = i2;
                }
                this.Z = i2;
            }
        }
        this.v.c(i, oVarV.a);
    }

    @Override // g2.a.a.q
    public void g(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        int i4;
        d dVar;
        int i5;
        int i6;
        if (this.V == 0) {
            return;
        }
        int i7 = 0;
        if (i == -1) {
            if (this.C == null) {
                X();
            }
            this.y = i2;
            int iG = G(this.v.f5636b, i2, i3);
            for (int i8 = 0; i8 < i2; i8++) {
                if (objArr[i8] instanceof String) {
                    i6 = iG + 1;
                    this.D[iG] = 24117248 | this.c.D((String) objArr[i8]);
                } else {
                    if (objArr[i8] instanceof Integer) {
                        i6 = iG + 1;
                        this.D[iG] = ((Integer) objArr[i8]).intValue();
                    } else {
                        this.D[iG] = this.c.m("", ((p) objArr[i8]).c) | 25165824;
                        iG++;
                    }
                }
                iG = i6;
            }
            while (i7 < i3) {
                if (objArr2[i7] instanceof String) {
                    i5 = iG + 1;
                    this.D[iG] = this.c.D((String) objArr2[i7]) | 24117248;
                } else if (objArr2[i7] instanceof Integer) {
                    i5 = iG + 1;
                    this.D[iG] = ((Integer) objArr2[i7]).intValue();
                } else {
                    i5 = iG + 1;
                    this.D[iG] = this.c.m("", ((p) objArr2[i7]).c) | 25165824;
                }
                iG = i5;
                i7++;
            }
            R();
        } else {
            if (this.A == null) {
                this.A = new d();
                i4 = this.v.f5636b;
            } else {
                i4 = (this.v.f5636b - this.B) - 1;
                if (i4 < 0) {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    return;
                }
            }
            if (i == 0) {
                this.y = i2;
                d dVar2 = this.A;
                dVar2.e(255);
                dVar2.i(i4);
                dVar2.i(i2);
                for (int i9 = 0; i9 < i2; i9++) {
                    L(objArr[i9]);
                }
                this.A.i(i3);
                while (i7 < i3) {
                    L(objArr2[i7]);
                    i7++;
                }
            } else if (i != 1) {
                int i10 = 251;
                if (i == 2) {
                    this.y -= i2;
                    dVar = this.A;
                    i10 = 251 - i2;
                } else if (i == 3) {
                    dVar = this.A;
                    if (i4 < 64) {
                        dVar.e(i4);
                    }
                } else if (i == 4) {
                    d dVar3 = this.A;
                    if (i4 < 64) {
                        dVar3.e(i4 + 64);
                    } else {
                        dVar3.e(247);
                        dVar3.i(i4);
                    }
                    L(objArr2[0]);
                }
                dVar.e(i10);
                dVar.i(i4);
            } else {
                this.y += i2;
                d dVar4 = this.A;
                dVar4.e(i2 + 251);
                dVar4.i(i4);
                while (i7 < i2) {
                    L(objArr[i7]);
                    i7++;
                }
            }
            this.B = this.v.f5636b;
            this.z++;
        }
        this.w = Math.max(this.w, i3);
        this.x = Math.max(this.x, this.y);
    }

    @Override // g2.a.a.q
    public void h(int i, int i2) {
        int i3;
        this.P = this.v.f5636b;
        p pVar = this.Y;
        if (pVar != null && this.V == 0) {
            pVar.h.f(132, i, null, null);
        }
        if (this.V != 2 && (i3 = i + 1) > this.x) {
            this.x = i3;
        }
        if (i <= 255 && i2 <= 127 && i2 >= -128) {
            d dVar = this.v;
            dVar.e(132);
            dVar.a(i, i2);
        } else {
            d dVar2 = this.v;
            dVar2.e(196);
            dVar2.c(132, i);
            dVar2.i(i2);
        }
    }

    @Override // g2.a.a.q
    public void i(int i) {
        d dVar = this.v;
        this.P = dVar.f5636b;
        dVar.e(i);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, 0, null, null);
            } else {
                int i2 = this.Z + l.i[i];
                if (i2 > this.a0) {
                    this.a0 = i2;
                }
                this.Z = i2;
            }
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            W();
        }
    }

    @Override // g2.a.a.q
    public a j(int i, u uVar, String str, boolean z) {
        d dVar = new d();
        b.g((i & (-16776961)) | (this.P << 8), uVar, dVar);
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.Q;
            this.Q = bVar;
        } else {
            bVar.g = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public void k(int i, int i2) {
        this.P = this.v.f5636b;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, i2, null, null);
            } else if (i != 188) {
                int i3 = this.Z + 1;
                if (i3 > this.a0) {
                    this.a0 = i3;
                }
                this.Z = i3;
            }
        }
        if (i == 17) {
            this.v.c(i, i2);
        } else {
            this.v.a(i, i2);
        }
    }

    @Override // g2.a.a.q
    public void l(String str, String str2, m mVar, Object... objArr) {
        this.P = this.v.f5636b;
        o oVarX = this.c.x(str, str2, mVar, objArr);
        int iF = oVarX.c;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(186, 0, this.c, oVarX);
            } else {
                if (iF == 0) {
                    iF = t.f(str2);
                    oVarX.c = iF;
                }
                int i = (this.Z - (iF >> 2)) + (iF & 3) + 1;
                if (i > this.a0) {
                    this.a0 = i;
                }
                this.Z = i;
            }
        }
        this.v.c(186, oVarX.a);
        this.v.i(0);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    @Override // g2.a.a.q
    public void m(int i, p pVar) {
        this.P = this.v.f5636b;
        p pVar2 = this.Y;
        p pVar3 = null;
        if (pVar2 != null) {
            if (this.V == 0) {
                pVar2.h.f(i, 0, null, null);
                pVar.a().a |= 16;
                K(0, pVar);
                if (i != 167) {
                    pVar3 = new p();
                }
            } else if (i == 168) {
                int i2 = pVar.a;
                if ((i2 & 512) == 0) {
                    pVar.a = i2 | 512;
                    this.U++;
                }
                this.Y.a |= 128;
                K(this.Z + 1, pVar);
                pVar3 = new p();
            } else {
                int i3 = this.Z + l.i[i];
                this.Z = i3;
                K(i3, pVar);
            }
        }
        if ((pVar.a & 2) != 0) {
            int i4 = pVar.c;
            d dVar = this.v;
            if (i4 - dVar.f5636b < -32768) {
                int i5 = LogSeverity.INFO_VALUE;
                if (i == 167) {
                    dVar.e(i5);
                } else if (i == 168) {
                    i5 = 201;
                    dVar.e(i5);
                } else {
                    if (pVar3 != null) {
                        pVar3.a |= 16;
                    }
                    this.v.e(i <= 166 ? ((i + 1) ^ 1) - 1 : i ^ 1);
                    this.v.i(8);
                    this.v.e(LogSeverity.INFO_VALUE);
                }
                d dVar2 = this.v;
                pVar.d(this, dVar2, dVar2.f5636b - 1, true);
            } else {
                this.v.e(i);
                d dVar3 = this.v;
                pVar.d(this, dVar3, dVar3.f5636b - 1, false);
            }
        } else {
            this.v.e(i);
            d dVar4 = this.v;
            pVar.d(this, dVar4, dVar4.f5636b - 1, false);
        }
        if (this.Y != null) {
            if (pVar3 != null) {
                n(pVar3);
            }
            if (i == 167) {
                W();
            }
        }
    }

    @Override // g2.a.a.q
    public void n(p pVar) {
        p pVar2;
        boolean z = this.T;
        d dVar = this.v;
        this.T = z | pVar.g(this, dVar.f5636b, dVar.a);
        int i = pVar.a;
        if ((i & 1) != 0) {
            return;
        }
        int i2 = this.V;
        if (i2 == 0) {
            p pVar3 = this.Y;
            if (pVar3 != null) {
                if (pVar.c == pVar3.c) {
                    pVar3.a = (i & 16) | pVar3.a;
                    pVar.h = pVar3.h;
                    return;
                }
                K(0, pVar);
            }
            this.Y = pVar;
            if (pVar.h == null) {
                l lVar = new l();
                pVar.h = lVar;
                lVar.a = pVar;
            }
            pVar2 = this.X;
            if (pVar2 != null) {
                if (pVar.c == pVar2.c) {
                    pVar2.a |= pVar.a & 16;
                    pVar.h = pVar2.h;
                    this.Y = pVar2;
                    return;
                }
                pVar2.i = pVar;
            }
        } else {
            if (i2 != 1) {
                return;
            }
            p pVar4 = this.Y;
            if (pVar4 != null) {
                pVar4.g = this.a0;
                K(this.Z, pVar);
            }
            this.Y = pVar;
            this.Z = 0;
            this.a0 = 0;
            pVar2 = this.X;
            if (pVar2 != null) {
                pVar2.i = pVar;
            }
        }
        this.X = pVar;
    }

    @Override // g2.a.a.q
    public void o(Object obj) {
        d dVar;
        int i;
        this.P = this.v.f5636b;
        o oVarS = this.c.s(obj);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(18, 0, this.c, oVarS);
            } else {
                int i2 = oVarS.f5654b;
                int i3 = (i2 == 5 || i2 == 6) ? this.Z + 2 : this.Z + 1;
                if (i3 > this.a0) {
                    this.a0 = i3;
                }
                this.Z = i3;
            }
        }
        int i4 = oVarS.a;
        int i5 = oVarS.f5654b;
        if (i5 == 5 || i5 == 6) {
            dVar = this.v;
            i = 20;
        } else if (i4 < 256) {
            this.v.a(18, i4);
            return;
        } else {
            dVar = this.v;
            i = 19;
        }
        dVar.c(i, i4);
    }

    @Override // g2.a.a.q
    public void p(int i, p pVar) {
        if (this.O == null) {
            this.O = new d();
        }
        this.N++;
        this.O.i(pVar.c);
        this.O.i(i);
    }

    @Override // g2.a.a.q
    public void q(String str, String str2, String str3, p pVar, p pVar2, int i) {
        if (str3 != null) {
            if (this.M == null) {
                this.M = new d();
            }
            this.L++;
            d dVar = this.M;
            dVar.i(pVar.c);
            dVar.i(pVar2.c - pVar.c);
            dVar.i(this.c.N(str));
            dVar.i(this.c.N(str3));
            dVar.i(i);
        }
        if (this.K == null) {
            this.K = new d();
        }
        this.J++;
        d dVar2 = this.K;
        dVar2.i(pVar.c);
        dVar2.i(pVar2.c - pVar.c);
        dVar2.i(this.c.N(str));
        dVar2.i(this.c.N(str2));
        dVar2.i(i);
        if (this.V != 2) {
            char cCharAt = str2.charAt(0);
            int i2 = i + ((cCharAt == 'J' || cCharAt == 'D') ? 2 : 1);
            if (i2 > this.x) {
                this.x = i2;
            }
        }
    }

    @Override // g2.a.a.q
    public a r(int i, u uVar, p[] pVarArr, p[] pVarArr2, int[] iArr, String str, boolean z) {
        d dVar = new d();
        dVar.e(i >>> 24);
        dVar.i(pVarArr.length);
        for (int i2 = 0; i2 < pVarArr.length; i2++) {
            dVar.i(pVarArr[i2].c);
            dVar.i(pVarArr2[i2].c - pVarArr[i2].c);
            dVar.i(iArr[i2]);
        }
        if (uVar == null) {
            dVar.e(0);
        } else {
            byte[] bArr = uVar.a;
            int i3 = uVar.f5666b;
            dVar.f(bArr, i3, (bArr[i3] * 2) + 1);
        }
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.Q;
            this.Q = bVar;
        } else {
            bVar.g = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public void s(p pVar, int[] iArr, p[] pVarArr) {
        d dVar = this.v;
        int i = dVar.f5636b;
        this.P = i;
        dVar.e(171);
        d dVar2 = this.v;
        dVar2.f(null, 0, (4 - (dVar2.f5636b % 4)) % 4);
        pVar.d(this, this.v, i, true);
        this.v.g(pVarArr.length);
        for (int i2 = 0; i2 < pVarArr.length; i2++) {
            this.v.g(iArr[i2]);
            pVarArr[i2].d(this, this.v, i, true);
        }
        N(pVar, pVarArr);
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // g2.a.a.q
    public void t(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.a.a.r.t(int, int):void");
    }

    @Override // g2.a.a.q
    public void v(int i, String str, String str2, String str3, boolean z) {
        this.P = this.v.f5636b;
        o oVarW = this.c.w(str, str2, str3, z);
        int iF = oVarW.c;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(i, 0, this.c, oVarW);
            } else {
                if (iF == 0) {
                    iF = t.f(str3);
                    oVarW.c = iF;
                }
                int i2 = i == 184 ? (this.Z - (iF >> 2)) + (iF & 3) + 1 : (this.Z - (iF >> 2)) + (iF & 3);
                if (i2 > this.a0) {
                    this.a0 = i2;
                }
                this.Z = i2;
            }
        }
        if (i != 185) {
            this.v.c(i, oVarW.a);
            return;
        }
        if (iF == 0) {
            iF = t.f(str3);
            oVarW.c = iF;
        }
        d dVar = this.v;
        dVar.c(185, oVarW.a);
        dVar.a(iF >> 2, 0);
    }

    @Override // g2.a.a.q
    public void w(String str, int i) {
        this.P = this.v.f5636b;
        o oVarT = this.c.t(str);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.h.f(197, i, this.c, oVarT);
            } else {
                this.Z += 1 - i;
            }
        }
        d dVar = this.v;
        dVar.c(197, oVarT.a);
        dVar.e(i);
    }

    @Override // g2.a.a.q
    public void x(String str, int i) {
        if (this.I == null) {
            this.I = new d();
        }
        this.H++;
        d dVar = this.I;
        dVar.i(str == null ? 0 : this.c.N(str));
        dVar.i(i);
    }

    @Override // g2.a.a.q
    public a y(int i, String str, boolean z) {
        d dVar = new d();
        if ("Ljava/lang/Synthetic;".equals(str)) {
            this.f5660t = Math.max(this.f5660t, i + 1);
            return new b(this.c, false, dVar, null, 0);
        }
        dVar.i(this.c.N(str));
        dVar.i(0);
        b bVar = new b(this.c, true, dVar, dVar, 2);
        if (z) {
            if (this.r == null) {
                this.r = new b[t.e(this.g).length];
            }
            b[] bVarArr = this.r;
            bVar.g = bVarArr[i];
            bVarArr[i] = bVar;
        } else {
            if (this.s == null) {
                this.s = new b[t.e(this.g).length];
            }
            b[] bVarArr2 = this.s;
            bVar.g = bVarArr2[i];
            bVarArr2[i] = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.q
    public void z(int i, int i2, p pVar, p... pVarArr) {
        d dVar = this.v;
        int i3 = dVar.f5636b;
        this.P = i3;
        dVar.e(170);
        d dVar2 = this.v;
        dVar2.f(null, 0, (4 - (dVar2.f5636b % 4)) % 4);
        pVar.d(this, this.v, i3, true);
        d dVar3 = this.v;
        dVar3.g(i);
        dVar3.g(i2);
        for (p pVar2 : pVarArr) {
            pVar2.d(this, this.v, i3, true);
        }
        N(pVar, pVarArr);
    }
}
