package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4946b;
    j c;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends i {
        private final byte[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f4947e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private int l;

        private void K() {
            int i = this.f + this.g;
            this.f = i;
            int i2 = i - this.i;
            int i3 = this.l;
            if (i2 <= i3) {
                this.g = 0;
                return;
            }
            int i4 = i2 - i3;
            this.g = i4;
            this.f = i - i4;
        }

        private void N() throws IOException {
            if (this.f - this.h >= 10) {
                O();
            } else {
                P();
            }
        }

        private void O() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.d;
                int i2 = this.h;
                this.h = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void P() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (D() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.protobuf.i
        public int A() throws IOException {
            return H();
        }

        @Override // com.google.protobuf.i
        public long B() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public boolean C(int i) throws IOException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                N();
                return true;
            }
            if (iB == 1) {
                M(8);
                return true;
            }
            if (iB == 2) {
                M(H());
                return true;
            }
            if (iB == 3) {
                L();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            M(4);
            return true;
        }

        public byte D() throws IOException {
            int i = this.h;
            if (i == this.f) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.d;
            this.h = i + 1;
            return bArr[i];
        }

        public byte[] E(int i) throws IOException {
            if (i > 0) {
                int i2 = this.f;
                int i3 = this.h;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.h = i4;
                    return Arrays.copyOfRange(this.d, i3, i4);
                }
            }
            if (i > 0) {
                throw InvalidProtocolBufferException.k();
            }
            if (i == 0) {
                return x.f4968b;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int F() throws IOException {
            int i = this.h;
            if (this.f - i < 4) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.d;
            this.h = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long G() throws IOException {
            int i = this.h;
            if (this.f - i < 8) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.d;
            this.h = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int H() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.h
                int r1 = r5.f
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.d
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.h = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.J()
                int r1 = (int) r0
                return r1
            L70:
                r5.h = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.b.H():int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long I() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.h
                int r1 = r11.f
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.d
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.h = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.J()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.h = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.b.I():long");
        }

        long J() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bD = D();
                j |= ((long) (bD & 127)) << i;
                if ((bD & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void L() throws IOException {
            int iZ;
            do {
                iZ = z();
                if (iZ == 0) {
                    return;
                }
            } while (C(iZ));
        }

        public void M(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.f;
                int i3 = this.h;
                if (i <= i2 - i3) {
                    this.h = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.k();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.j != i) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return this.h - this.i;
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.h == this.f;
        }

        @Override // com.google.protobuf.i
        public void i(int i) {
            this.l = i;
            K();
        }

        @Override // com.google.protobuf.i
        public int j(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iD = i + d();
            if (iD < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i2 = this.l;
            if (iD > i2) {
                throw InvalidProtocolBufferException.k();
            }
            this.l = iD;
            K();
            return i2;
        }

        @Override // com.google.protobuf.i
        public boolean k() throws IOException {
            return I() != 0;
        }

        @Override // com.google.protobuf.i
        public h l() throws IOException {
            int iH = H();
            if (iH > 0) {
                int i = this.f;
                int i2 = this.h;
                if (iH <= i - i2) {
                    h hVarF = (this.f4947e && this.k) ? h.F(this.d, i2, iH) : h.e(this.d, this.h, iH);
                    this.h += iH;
                    return hVarF;
                }
            }
            return iH == 0 ? h.f4941b : h.C(E(iH));
        }

        @Override // com.google.protobuf.i
        public double m() throws IOException {
            return Double.longBitsToDouble(G());
        }

        @Override // com.google.protobuf.i
        public int n() throws IOException {
            return H();
        }

        @Override // com.google.protobuf.i
        public int o() throws IOException {
            return F();
        }

        @Override // com.google.protobuf.i
        public long p() throws IOException {
            return G();
        }

        @Override // com.google.protobuf.i
        public float q() throws IOException {
            return Float.intBitsToFloat(F());
        }

        @Override // com.google.protobuf.i
        public int r() throws IOException {
            return H();
        }

        @Override // com.google.protobuf.i
        public long s() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public int t() throws IOException {
            return F();
        }

        @Override // com.google.protobuf.i
        public long u() throws IOException {
            return G();
        }

        @Override // com.google.protobuf.i
        public int v() throws IOException {
            return i.b(H());
        }

        @Override // com.google.protobuf.i
        public long w() throws IOException {
            return i.c(I());
        }

        @Override // com.google.protobuf.i
        public String x() throws IOException {
            int iH = H();
            if (iH > 0 && iH <= this.f - this.h) {
                String str = new String(this.d, this.h, iH, x.a);
                this.h += iH;
                return str;
            }
            if (iH == 0) {
                return "";
            }
            if (iH < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.k();
        }

        @Override // com.google.protobuf.i
        public String y() throws IOException {
            int iH = H();
            if (iH > 0) {
                int i = this.f;
                int i2 = this.h;
                if (iH <= i - i2) {
                    String strE = n1.e(this.d, i2, iH);
                    this.h += iH;
                    return strE;
                }
            }
            if (iH == 0) {
                return "";
            }
            if (iH <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.k();
        }

        @Override // com.google.protobuf.i
        public int z() throws IOException {
            if (e()) {
                this.j = 0;
                return 0;
            }
            int iH = H();
            this.j = iH;
            if (WireFormat.a(iH) != 0) {
                return this.j;
            }
            throw InvalidProtocolBufferException.c();
        }

        private b(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.l = Integer.MAX_VALUE;
            this.d = bArr;
            this.f = i2 + i;
            this.h = i;
            this.i = i;
            this.f4947e = z;
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static i f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static i g(byte[] bArr, int i, int i2) {
        return h(bArr, i, i2, false);
    }

    static i h(byte[] bArr, int i, int i2, boolean z) {
        b bVar = new b(bArr, i, i2, z);
        try {
            bVar.j(i2);
            return bVar;
        } catch (InvalidProtocolBufferException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract int A() throws IOException;

    public abstract long B() throws IOException;

    public abstract boolean C(int i) throws IOException;

    public abstract void a(int i) throws InvalidProtocolBufferException;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void i(int i);

    public abstract int j(int i) throws InvalidProtocolBufferException;

    public abstract boolean k() throws IOException;

    public abstract h l() throws IOException;

    public abstract double m() throws IOException;

    public abstract int n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract float q() throws IOException;

    public abstract int r() throws IOException;

    public abstract long s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract int v() throws IOException;

    public abstract long w() throws IOException;

    public abstract String x() throws IOException;

    public abstract String y() throws IOException;

    public abstract int z() throws IOException;

    private i() {
        this.f4946b = 100;
    }
}
