package com.google.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends g {
    private static final Logger c = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean d = m1.E();
    k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4911b;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f4912e;
        private final int f;
        private int g;

        b(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.f4912e = bArr;
            this.g = i;
            this.f = i3;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void B0(int i, int i2) throws IOException {
            T0(i, 0);
            C0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(int i) throws IOException {
            if (i >= 0) {
                V0(i);
            } else {
                X0(i);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void F0(int i, n0 n0Var, c1 c1Var) throws IOException {
            T0(i, 2);
            V0(((com.google.protobuf.a) n0Var).q(c1Var));
            c1Var.b(n0Var, this.a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void G0(n0 n0Var) throws IOException {
            V0(n0Var.j());
            n0Var.d(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void H0(int i, n0 n0Var) throws IOException {
            T0(1, 3);
            U0(2, i);
            Z0(3, n0Var);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void I0(int i, h hVar) throws IOException {
            T0(1, 3);
            U0(2, i);
            l0(3, hVar);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R0(int i, String str) throws IOException {
            T0(i, 2);
            S0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S0(String str) throws IOException {
            int i = this.g;
            try {
                int iW = CodedOutputStream.W(str.length() * 3);
                int iW2 = CodedOutputStream.W(str.length());
                if (iW2 == iW) {
                    int i2 = i + iW2;
                    this.g = i2;
                    int iF = n1.f(str, this.f4912e, i2, f0());
                    this.g = i;
                    V0((iF - i) - iW2);
                    this.g = iF;
                } else {
                    V0(n1.g(str));
                    this.g = n1.f(str, this.f4912e, this.g, f0());
                }
            } catch (n1.d e2) {
                this.g = i;
                b0(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T0(int i, int i2) throws IOException {
            V0(WireFormat.c(i, i2));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i, int i2) throws IOException {
            T0(i, 0);
            V0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(int i) throws IOException {
            if (!CodedOutputStream.d || d.c() || f0() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f4912e;
                        int i2 = this.g;
                        this.g = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e2);
                    }
                }
                byte[] bArr2 = this.f4912e;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
            if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f4912e;
                int i4 = this.g;
                this.g = i4 + 1;
                m1.L(bArr3, i4, (byte) i);
                return;
            }
            byte[] bArr4 = this.f4912e;
            int i5 = this.g;
            this.g = i5 + 1;
            m1.L(bArr4, i5, (byte) (i | 128));
            int i6 = i >>> 7;
            if ((i6 & (-128)) == 0) {
                byte[] bArr5 = this.f4912e;
                int i7 = this.g;
                this.g = i7 + 1;
                m1.L(bArr5, i7, (byte) i6);
                return;
            }
            byte[] bArr6 = this.f4912e;
            int i8 = this.g;
            this.g = i8 + 1;
            m1.L(bArr6, i8, (byte) (i6 | 128));
            int i9 = i6 >>> 7;
            if ((i9 & (-128)) == 0) {
                byte[] bArr7 = this.f4912e;
                int i10 = this.g;
                this.g = i10 + 1;
                m1.L(bArr7, i10, (byte) i9);
                return;
            }
            byte[] bArr8 = this.f4912e;
            int i11 = this.g;
            this.g = i11 + 1;
            m1.L(bArr8, i11, (byte) (i9 | 128));
            int i12 = i9 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr9 = this.f4912e;
                int i13 = this.g;
                this.g = i13 + 1;
                m1.L(bArr9, i13, (byte) i12);
                return;
            }
            byte[] bArr10 = this.f4912e;
            int i14 = this.g;
            this.g = i14 + 1;
            m1.L(bArr10, i14, (byte) (i12 | 128));
            byte[] bArr11 = this.f4912e;
            int i15 = this.g;
            this.g = i15 + 1;
            m1.L(bArr11, i15, (byte) (i12 >>> 7));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i, long j) throws IOException {
            T0(i, 0);
            X0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(long j) throws IOException {
            if (CodedOutputStream.d && f0() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f4912e;
                    int i = this.g;
                    this.g = i + 1;
                    m1.L(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f4912e;
                int i2 = this.g;
                this.g = i2 + 1;
                m1.L(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f4912e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e2);
                }
            }
            byte[] bArr4 = this.f4912e;
            int i4 = this.g;
            this.g = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final void Y0(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f4912e, this.g, i2);
                this.g += i2;
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), Integer.valueOf(i2)), e2);
            }
        }

        public final void Z0(int i, n0 n0Var) throws IOException {
            T0(i, 2);
            G0(n0Var);
        }

        @Override // com.google.protobuf.g
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            Y0(bArr, i, i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int f0() {
            return this.f - this.g;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void g0(byte b2) throws IOException {
            try {
                byte[] bArr = this.f4912e;
                int i = this.g;
                this.g = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e2);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(int i, boolean z) throws IOException {
            T0(i, 0);
            g0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void k0(byte[] bArr, int i, int i2) throws IOException {
            V0(i2);
            Y0(bArr, i, i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void l0(int i, h hVar) throws IOException {
            T0(i, 2);
            m0(hVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void m0(h hVar) throws IOException {
            V0(hVar.size());
            hVar.G(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void r0(int i, int i2) throws IOException {
            T0(i, 5);
            s0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void s0(int i) throws IOException {
            try {
                byte[] bArr = this.f4912e;
                int i2 = this.g;
                int i3 = i2 + 1;
                this.g = i3;
                bArr[i2] = (byte) (i & 255);
                byte[] bArr2 = this.f4912e;
                int i4 = i3 + 1;
                this.g = i4;
                bArr2[i3] = (byte) ((i >> 8) & 255);
                byte[] bArr3 = this.f4912e;
                int i5 = i4 + 1;
                this.g = i5;
                bArr3[i4] = (byte) ((i >> 16) & 255);
                byte[] bArr4 = this.f4912e;
                this.g = i5 + 1;
                bArr4[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e2);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void t0(int i, long j) throws IOException {
            T0(i, 1);
            u0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void u0(long j) throws IOException {
            try {
                byte[] bArr = this.f4912e;
                int i = this.g;
                int i2 = i + 1;
                this.g = i2;
                bArr[i] = (byte) (((int) j) & 255);
                byte[] bArr2 = this.f4912e;
                int i3 = i2 + 1;
                this.g = i3;
                bArr2[i2] = (byte) (((int) (j >> 8)) & 255);
                byte[] bArr3 = this.f4912e;
                int i4 = i3 + 1;
                this.g = i4;
                bArr3[i3] = (byte) (((int) (j >> 16)) & 255);
                byte[] bArr4 = this.f4912e;
                int i5 = i4 + 1;
                this.g = i5;
                bArr4[i4] = (byte) (((int) (j >> 24)) & 255);
                byte[] bArr5 = this.f4912e;
                int i6 = i5 + 1;
                this.g = i6;
                bArr5[i5] = (byte) (((int) (j >> 32)) & 255);
                byte[] bArr6 = this.f4912e;
                int i7 = i6 + 1;
                this.g = i7;
                bArr6[i6] = (byte) (((int) (j >> 40)) & 255);
                byte[] bArr7 = this.f4912e;
                int i8 = i7 + 1;
                this.g = i8;
                bArr7[i7] = (byte) (((int) (j >> 48)) & 255);
                byte[] bArr8 = this.f4912e;
                this.g = i8 + 1;
                bArr8[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e2);
            }
        }
    }

    public static int A(int i, a0 a0Var) {
        return U(i) + B(a0Var);
    }

    public static int B(a0 a0Var) {
        return C(a0Var.b());
    }

    static int C(int i) {
        return W(i) + i;
    }

    public static int D(int i, n0 n0Var) {
        return (U(1) * 2) + V(2, i) + E(3, n0Var);
    }

    public static int E(int i, n0 n0Var) {
        return U(i) + G(n0Var);
    }

    static int F(int i, n0 n0Var, c1 c1Var) {
        return U(i) + H(n0Var, c1Var);
    }

    public static int G(n0 n0Var) {
        return C(n0Var.j());
    }

    static int H(n0 n0Var, c1 c1Var) {
        return C(((com.google.protobuf.a) n0Var).q(c1Var));
    }

    public static int I(int i, h hVar) {
        return (U(1) * 2) + V(2, i) + g(3, hVar);
    }

    @Deprecated
    public static int J(int i) {
        return W(i);
    }

    public static int K(int i, int i2) {
        return U(i) + L(i2);
    }

    public static int L(int i) {
        return 4;
    }

    public static int M(int i, long j) {
        return U(i) + N(j);
    }

    public static int N(long j) {
        return 8;
    }

    public static int O(int i, int i2) {
        return U(i) + P(i2);
    }

    public static int P(int i) {
        return W(Z(i));
    }

    public static int Q(int i, long j) {
        return U(i) + R(j);
    }

    public static int R(long j) {
        return Y(a0(j));
    }

    public static int S(int i, String str) {
        return U(i) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = n1.g(str);
        } catch (n1.d unused) {
            length = str.getBytes(x.a).length;
        }
        return C(length);
    }

    public static int U(int i) {
        return W(WireFormat.c(i, 0));
    }

    public static int V(int i, int i2) {
        return U(i) + W(i2);
    }

    public static int W(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int X(int i, long j) {
        return U(i) + Y(j);
    }

    public static int Y(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int Z(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long a0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int d(int i, boolean z) {
        return U(i) + e(z);
    }

    public static CodedOutputStream d0(byte[] bArr) {
        return e0(bArr, 0, bArr.length);
    }

    public static int e(boolean z) {
        return 1;
    }

    public static CodedOutputStream e0(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static int g(int i, h hVar) {
        return U(i) + h(hVar);
    }

    public static int h(h hVar) {
        return C(hVar.size());
    }

    public static int i(int i, double d3) {
        return U(i) + j(d3);
    }

    public static int j(double d3) {
        return 8;
    }

    public static int k(int i, int i2) {
        return U(i) + l(i2);
    }

    public static int l(int i) {
        return w(i);
    }

    public static int m(int i, int i2) {
        return U(i) + n(i2);
    }

    public static int n(int i) {
        return 4;
    }

    public static int o(int i, long j) {
        return U(i) + p(j);
    }

    public static int p(long j) {
        return 8;
    }

    public static int q(int i, float f) {
        return U(i) + r(f);
    }

    public static int r(float f) {
        return 4;
    }

    @Deprecated
    static int s(int i, n0 n0Var, c1 c1Var) {
        return (U(i) * 2) + u(n0Var, c1Var);
    }

    @Deprecated
    public static int t(n0 n0Var) {
        return n0Var.j();
    }

    @Deprecated
    static int u(n0 n0Var, c1 c1Var) {
        return ((com.google.protobuf.a) n0Var).q(c1Var);
    }

    public static int v(int i, int i2) {
        return U(i) + w(i2);
    }

    public static int w(int i) {
        if (i >= 0) {
            return W(i);
        }
        return 10;
    }

    public static int x(int i, long j) {
        return U(i) + y(j);
    }

    public static int y(long j) {
        return Y(j);
    }

    public static int z(int i, a0 a0Var) {
        return (U(1) * 2) + V(2, i) + A(3, a0Var);
    }

    @Deprecated
    final void A0(n0 n0Var, c1 c1Var) throws IOException {
        c1Var.b(n0Var, this.a);
    }

    public abstract void B0(int i, int i2) throws IOException;

    public abstract void C0(int i) throws IOException;

    public final void D0(int i, long j) throws IOException {
        W0(i, j);
    }

    public final void E0(long j) throws IOException {
        X0(j);
    }

    abstract void F0(int i, n0 n0Var, c1 c1Var) throws IOException;

    public abstract void G0(n0 n0Var) throws IOException;

    public abstract void H0(int i, n0 n0Var) throws IOException;

    public abstract void I0(int i, h hVar) throws IOException;

    public final void J0(int i, int i2) throws IOException {
        r0(i, i2);
    }

    public final void K0(int i) throws IOException {
        s0(i);
    }

    public final void L0(int i, long j) throws IOException {
        t0(i, j);
    }

    public final void M0(long j) throws IOException {
        u0(j);
    }

    public final void N0(int i, int i2) throws IOException {
        U0(i, Z(i2));
    }

    public final void O0(int i) throws IOException {
        V0(Z(i));
    }

    public final void P0(int i, long j) throws IOException {
        W0(i, a0(j));
    }

    public final void Q0(long j) throws IOException {
        X0(a0(j));
    }

    public abstract void R0(int i, String str) throws IOException;

    public abstract void S0(String str) throws IOException;

    public abstract void T0(int i, int i2) throws IOException;

    public abstract void U0(int i, int i2) throws IOException;

    public abstract void V0(int i) throws IOException;

    public abstract void W0(int i, long j) throws IOException;

    public abstract void X0(long j) throws IOException;

    final void b0(String str, n1.d dVar) throws IOException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(x.a);
        try {
            V0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new OutOfSpaceException(e3);
        }
    }

    public final void c() {
        if (f0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    boolean c0() {
        return this.f4911b;
    }

    public abstract int f0();

    public abstract void g0(byte b2) throws IOException;

    public abstract void h0(int i, boolean z) throws IOException;

    public final void i0(boolean z) throws IOException {
        g0(z ? (byte) 1 : (byte) 0);
    }

    public final void j0(byte[] bArr) throws IOException {
        k0(bArr, 0, bArr.length);
    }

    abstract void k0(byte[] bArr, int i, int i2) throws IOException;

    public abstract void l0(int i, h hVar) throws IOException;

    public abstract void m0(h hVar) throws IOException;

    public final void n0(int i, double d3) throws IOException {
        t0(i, Double.doubleToRawLongBits(d3));
    }

    public final void o0(double d3) throws IOException {
        u0(Double.doubleToRawLongBits(d3));
    }

    public final void p0(int i, int i2) throws IOException {
        B0(i, i2);
    }

    public final void q0(int i) throws IOException {
        C0(i);
    }

    public abstract void r0(int i, int i2) throws IOException;

    public abstract void s0(int i) throws IOException;

    public abstract void t0(int i, long j) throws IOException;

    public abstract void u0(long j) throws IOException;

    public final void v0(int i, float f) throws IOException {
        r0(i, Float.floatToRawIntBits(f));
    }

    public final void w0(float f) throws IOException {
        s0(Float.floatToRawIntBits(f));
    }

    @Deprecated
    public final void x0(int i, n0 n0Var) throws IOException {
        T0(i, 3);
        z0(n0Var);
        T0(i, 4);
    }

    @Deprecated
    final void y0(int i, n0 n0Var, c1 c1Var) throws IOException {
        T0(i, 3);
        A0(n0Var, c1Var);
        T0(i, 4);
    }

    @Deprecated
    public final void z0(n0 n0Var) throws IOException {
        n0Var.d(this);
    }

    private CodedOutputStream() {
    }
}
