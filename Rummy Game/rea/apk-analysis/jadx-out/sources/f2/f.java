package f2;

import in.juspay.hypersdk.core.Labels;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements h, g, Cloneable, ByteChannel {
    public x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5609b;

    /* JADX INFO: compiled from: Buffer.kt */
    public static final class a implements Closeable {
        public f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5610b;
        private x c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f5611e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        public final int a() {
            long j = this.d;
            f fVar = this.a;
            kotlin.u.d.l.c(fVar);
            if (!(j != fVar.J0())) {
                throw new IllegalStateException("no more bytes".toString());
            }
            long j2 = this.d;
            return c(j2 == -1 ? 0L : j2 + ((long) (this.g - this.f)));
        }

        public final long b(long j) {
            f fVar = this.a;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.f5610b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            long jJ0 = fVar.J0();
            int i = 1;
            if (j <= jJ0) {
                if (!(j >= 0)) {
                    throw new IllegalArgumentException(("newSize < 0: " + j).toString());
                }
                long j2 = jJ0 - j;
                while (j2 > 0) {
                    x xVar = fVar.a;
                    kotlin.u.d.l.c(xVar);
                    x xVar2 = xVar.g;
                    kotlin.u.d.l.c(xVar2);
                    int i2 = xVar2.c;
                    long j3 = i2 - xVar2.f5624b;
                    if (j3 > j2) {
                        xVar2.c = i2 - ((int) j2);
                        break;
                    }
                    fVar.a = xVar2.b();
                    y.b(xVar2);
                    j2 -= j3;
                }
                this.c = null;
                this.d = j;
                this.f5611e = null;
                this.f = -1;
                this.g = -1;
            } else if (j > jJ0) {
                long j4 = j - jJ0;
                boolean z = true;
                while (j4 > 0) {
                    x xVarM0 = fVar.M0(i);
                    int iMin = (int) Math.min(j4, 8192 - xVarM0.c);
                    int i3 = xVarM0.c + iMin;
                    xVarM0.c = i3;
                    j4 -= (long) iMin;
                    if (z) {
                        this.c = xVarM0;
                        this.d = jJ0;
                        this.f5611e = xVarM0.a;
                        this.f = i3 - iMin;
                        this.g = i3;
                        z = false;
                    }
                    i = 1;
                }
            }
            fVar.F0(j);
            return jJ0;
        }

        public final int c(long j) {
            x xVar;
            f fVar = this.a;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j < -1 || j > fVar.J0()) {
                kotlin.u.d.a0 a0Var = kotlin.u.d.a0.a;
                String str = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(fVar.J0())}, 2));
                kotlin.u.d.l.d(str, "java.lang.String.format(format, *args)");
                throw new ArrayIndexOutOfBoundsException(str);
            }
            if (j == -1 || j == fVar.J0()) {
                this.c = null;
                this.d = j;
                this.f5611e = null;
                this.f = -1;
                this.g = -1;
                return -1;
            }
            long j2 = 0;
            long jJ0 = fVar.J0();
            x xVar2 = fVar.a;
            x xVar3 = this.c;
            if (xVar3 != null) {
                long j3 = this.d;
                int i = this.f;
                kotlin.u.d.l.c(xVar3);
                long j4 = j3 - ((long) (i - xVar3.f5624b));
                if (j4 > j) {
                    xVar = xVar2;
                    xVar2 = this.c;
                    jJ0 = j4;
                } else {
                    xVar = this.c;
                    j2 = j4;
                }
            } else {
                xVar = xVar2;
            }
            if (jJ0 - j > j - j2) {
                while (true) {
                    kotlin.u.d.l.c(xVar);
                    int i2 = xVar.c;
                    int i3 = xVar.f5624b;
                    if (j < ((long) (i2 - i3)) + j2) {
                        break;
                    }
                    j2 += (long) (i2 - i3);
                    xVar = xVar.f;
                }
            } else {
                while (jJ0 > j) {
                    kotlin.u.d.l.c(xVar2);
                    xVar2 = xVar2.g;
                    kotlin.u.d.l.c(xVar2);
                    jJ0 -= (long) (xVar2.c - xVar2.f5624b);
                }
                j2 = jJ0;
                xVar = xVar2;
            }
            if (this.f5610b) {
                kotlin.u.d.l.c(xVar);
                if (xVar.d) {
                    x xVarF = xVar.f();
                    if (fVar.a == xVar) {
                        fVar.a = xVarF;
                    }
                    xVar.c(xVarF);
                    x xVar4 = xVarF.g;
                    kotlin.u.d.l.c(xVar4);
                    xVar4.b();
                    xVar = xVarF;
                }
            }
            this.c = xVar;
            this.d = j;
            kotlin.u.d.l.c(xVar);
            this.f5611e = xVar.a;
            int i4 = xVar.f5624b + ((int) (j - j2));
            this.f = i4;
            int i5 = xVar.c;
            this.g = i5;
            return i5 - i4;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.a != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.a = null;
            this.c = null;
            this.d = -1L;
            this.f5611e = null;
            this.f = -1;
            this.g = -1;
        }
    }

    /* JADX INFO: compiled from: Buffer.kt */
    public static final class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            f.this.Q0(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            kotlin.u.d.l.e(bArr, Labels.Device.DATA);
            f.this.P0(bArr, i, i2);
        }
    }

    public static /* synthetic */ a N(f fVar, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = new a();
        }
        fVar.J(aVar);
        return aVar;
    }

    @Override // f2.h
    public byte[] A() {
        return o0(J0());
    }

    public String A0(long j) throws EOFException {
        return x0(j, kotlin.text.d.f5844b);
    }

    @Override // f2.h
    public long C(i iVar) throws IOException {
        kotlin.u.d.l.e(iVar, "bytes");
        return x(iVar, 0L);
    }

    @Override // f2.h
    public void C0(long j) throws EOFException {
        if (this.f5609b < j) {
            throw new EOFException();
        }
    }

    public boolean D(long j, i iVar, int i, int i2) {
        kotlin.u.d.l.e(iVar, "bytes");
        if (j < 0 || i < 0 || i2 < 0 || J0() - j < i2 || iVar.v() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (p(((long) i3) + j) != iVar.f(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g D0(long j) {
        R0(j);
        return this;
    }

    public int E(byte[] bArr, int i, int i2) {
        kotlin.u.d.l.e(bArr, "sink");
        f2.c.b(bArr.length, i, i2);
        x xVar = this.a;
        if (xVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, xVar.c - xVar.f5624b);
        byte[] bArr2 = xVar.a;
        int i3 = xVar.f5624b;
        kotlin.collections.f.c(bArr2, bArr, i, i3, i3 + iMin);
        xVar.f5624b += iMin;
        F0(J0() - ((long) iMin));
        if (xVar.f5624b != xVar.c) {
            return iMin;
        }
        this.a = xVar.b();
        y.b(xVar);
        return iMin;
    }

    @Override // f2.g
    public OutputStream E0() {
        return new c();
    }

    public final void F0(long j) {
        this.f5609b = j;
    }

    @Override // f2.h
    public long G0() throws EOFException {
        int i;
        if (J0() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        long j = 0;
        boolean z = false;
        do {
            x xVar = this.a;
            kotlin.u.d.l.c(xVar);
            byte[] bArr = xVar.a;
            int i3 = xVar.f5624b;
            int i4 = xVar.c;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                byte b3 = (byte) 48;
                if (b2 < b3 || b2 > ((byte) 57)) {
                    byte b4 = (byte) 97;
                    if ((b2 < b4 || b2 > ((byte) 102)) && (b2 < (b4 = (byte) 65) || b2 > ((byte) 70))) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + f2.c.e(b2));
                    }
                    i = (b2 - b4) + 10;
                } else {
                    i = b2 - b3;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    f fVar = new f();
                    fVar.S0(j);
                    fVar.Q0(b2);
                    throw new NumberFormatException("Number too large: " + fVar.z0());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f5624b = i3;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        F0(J0() - ((long) i2));
        return j;
    }

    @Override // f2.h
    public InputStream H0() {
        return new b();
    }

    @Override // f2.h
    public boolean I() {
        return this.f5609b == 0;
    }

    @Override // f2.h
    public int I0(t tVar) throws EOFException {
        kotlin.u.d.l.e(tVar, "options");
        int iE = f2.e0.a.e(this, tVar, false, 2, null);
        if (iE == -1) {
            return -1;
        }
        e(tVar.e()[iE].v());
        return iE;
    }

    public final a J(a aVar) {
        kotlin.u.d.l.e(aVar, "unsafeCursor");
        if (!(aVar.a == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        aVar.a = this;
        aVar.f5610b = true;
        return aVar;
    }

    public final long J0() {
        return this.f5609b;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g K(int i) {
        Q0(i);
        return this;
    }

    public final i K0() {
        if (J0() <= ((long) Integer.MAX_VALUE)) {
            return L0((int) J0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + J0()).toString());
    }

    public final i L0(int i) {
        if (i == 0) {
            return i.d;
        }
        f2.c.b(J0(), 0L, i);
        x xVar = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            kotlin.u.d.l.c(xVar);
            int i5 = xVar.c;
            int i6 = xVar.f5624b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            xVar = xVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        x xVar2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            kotlin.u.d.l.c(xVar2);
            bArr[i7] = xVar2.a;
            i2 += xVar2.c - xVar2.f5624b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = xVar2.f5624b;
            xVar2.d = true;
            i7++;
            xVar2 = xVar2.f;
        }
        return new z(bArr, iArr);
    }

    public final x M0(int i) {
        if (!(i >= 1 && i <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        x xVar = this.a;
        if (xVar == null) {
            x xVarC = y.c();
            this.a = xVarC;
            xVarC.g = xVarC;
            xVarC.f = xVarC;
            return xVarC;
        }
        kotlin.u.d.l.c(xVar);
        x xVar2 = xVar.g;
        kotlin.u.d.l.c(xVar2);
        if (xVar2.c + i <= 8192 && xVar2.f5625e) {
            return xVar2;
        }
        x xVarC2 = y.c();
        xVar2.c(xVarC2);
        return xVarC2;
    }

    public f N0(i iVar) {
        kotlin.u.d.l.e(iVar, "byteString");
        iVar.A(this, 0, iVar.v());
        return this;
    }

    public f O0(byte[] bArr) {
        kotlin.u.d.l.e(bArr, "source");
        P0(bArr, 0, bArr.length);
        return this;
    }

    @Override // f2.h
    public void P(f fVar, long j) throws EOFException {
        kotlin.u.d.l.e(fVar, "sink");
        if (J0() >= j) {
            fVar.e0(this, j);
        } else {
            fVar.e0(this, J0());
            throw new EOFException();
        }
    }

    public f P0(byte[] bArr, int i, int i2) {
        kotlin.u.d.l.e(bArr, "source");
        long j = i2;
        f2.c.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            x xVarM0 = M0(1);
            int iMin = Math.min(i3 - i, 8192 - xVarM0.c);
            int i4 = i + iMin;
            kotlin.collections.f.c(bArr, xVarM0.a, xVarM0.c, i, i4);
            xVarM0.c += iMin;
            i = i4;
        }
        F0(J0() + j);
        return this;
    }

    @Override // f2.h
    public long Q(i iVar) {
        kotlin.u.d.l.e(iVar, "targetBytes");
        return y(iVar, 0L);
    }

    public f Q0(int i) {
        x xVarM0 = M0(1);
        byte[] bArr = xVarM0.a;
        int i2 = xVarM0.c;
        xVarM0.c = i2 + 1;
        bArr[i2] = (byte) i;
        F0(J0() + 1);
        return this;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g R() {
        m();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5 A[LOOP:0: B:69:0x00f1->B:71:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    public f R0(long j) {
        byte[] bArr;
        int i;
        if (j == 0) {
            Q0(48);
        } else {
            boolean z = false;
            int i2 = 1;
            if (j < 0) {
                j = -j;
                if (j < 0) {
                    X0("-9223372036854775808");
                } else {
                    z = true;
                    if (j < 100000000) {
                        if (j < 10000) {
                            if (j < 100) {
                                if (j >= 10) {
                                    i2 = 2;
                                }
                            } else if (j < 1000) {
                                i2 = 3;
                            } else {
                                i2 = 4;
                            }
                        } else if (j < 1000000) {
                            if (j < 100000) {
                                i2 = 5;
                            } else {
                                i2 = 6;
                            }
                        } else if (j < 10000000) {
                            i2 = 7;
                        } else {
                            i2 = 8;
                        }
                    } else if (j < 1000000000000L) {
                        if (j < 10000000000L) {
                            if (j < 1000000000) {
                                i2 = 9;
                            } else {
                                i2 = 10;
                            }
                        } else if (j < 100000000000L) {
                            i2 = 11;
                        } else {
                            i2 = 12;
                        }
                    } else if (j < 1000000000000000L) {
                        if (j < 10000000000000L) {
                            i2 = 13;
                        } else if (j < 100000000000000L) {
                            i2 = 14;
                        } else {
                            i2 = 15;
                        }
                    } else if (j < 100000000000000000L) {
                        if (j < 10000000000000000L) {
                            i2 = 16;
                        } else {
                            i2 = 17;
                        }
                    } else if (j < 1000000000000000000L) {
                        i2 = 18;
                    } else {
                        i2 = 19;
                    }
                    if (z) {
                        i2++;
                    }
                    x xVarM0 = M0(i2);
                    bArr = xVarM0.a;
                    i = xVarM0.c + i2;
                    while (j != 0) {
                        long j2 = 10;
                        i--;
                        bArr[i] = f2.e0.a.a()[(int) (j % j2)];
                        j /= j2;
                    }
                    if (z) {
                        bArr[i - 1] = (byte) 45;
                    }
                    xVarM0.c += i2;
                    F0(J0() + ((long) i2));
                }
            } else {
                if (j < 100000000) {
                    if (j < 10000) {
                        if (j < 100) {
                            if (j >= 10) {
                                i2 = 2;
                            }
                        } else if (j < 1000) {
                            i2 = 3;
                        } else {
                            i2 = 4;
                        }
                    } else if (j < 1000000) {
                        if (j < 100000) {
                            i2 = 5;
                        } else {
                            i2 = 6;
                        }
                    } else if (j < 10000000) {
                        i2 = 7;
                    } else {
                        i2 = 8;
                    }
                } else if (j < 1000000000000L) {
                    if (j < 10000000000L) {
                        if (j < 1000000000) {
                            i2 = 9;
                        } else {
                            i2 = 10;
                        }
                    } else if (j < 100000000000L) {
                        i2 = 11;
                    } else {
                        i2 = 12;
                    }
                } else if (j < 1000000000000000L) {
                    if (j < 10000000000000L) {
                        i2 = 13;
                    } else if (j < 100000000000000L) {
                        i2 = 14;
                    } else {
                        i2 = 15;
                    }
                } else if (j < 100000000000000000L) {
                    if (j < 10000000000000000L) {
                        i2 = 16;
                    } else {
                        i2 = 17;
                    }
                } else if (j < 1000000000000000000L) {
                    i2 = 18;
                } else {
                    i2 = 19;
                }
                if (z) {
                    i2++;
                }
                x xVarM1 = M0(i2);
                bArr = xVarM1.a;
                i = xVarM1.c + i2;
                while (j != 0) {
                    long j3 = 10;
                    i--;
                    bArr[i] = f2.e0.a.a()[(int) (j % j3)];
                    j /= j3;
                }
                if (z) {
                    bArr[i - 1] = (byte) 45;
                }
                xVarM1.c += i2;
                F0(J0() + ((long) i2));
            }
        }
        return this;
    }

    @Override // f2.h
    public long S() throws EOFException {
        x xVar;
        byte b2;
        long j = 0;
        if (J0() == 0) {
            throw new EOFException();
        }
        long j2 = -7;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        loop0: while (true) {
            x xVar2 = this.a;
            kotlin.u.d.l.c(xVar2);
            byte[] bArr = xVar2.a;
            int i2 = xVar2.f5624b;
            int i3 = xVar2.c;
            while (true) {
                if (i2 >= i3) {
                    xVar = xVar2;
                    break;
                }
                b2 = bArr[i2];
                byte b3 = (byte) 48;
                if (b2 >= b3 && b2 <= ((byte) 57)) {
                    int i4 = b3 - b2;
                    if (j < -922337203685477580L) {
                        break loop0;
                    }
                    xVar = xVar2;
                    if (j == -922337203685477580L && i4 < j2) {
                        break loop0;
                    }
                    j = (j * 10) + ((long) i4);
                } else {
                    xVar = xVar2;
                    if (b2 != ((byte) 45) || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + f2.c.e(b2));
                    }
                    j2--;
                    z = true;
                }
                i2++;
                i++;
                z2 = z2;
                xVar2 = xVar;
            }
            if (i2 == i3) {
                this.a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f5624b = i2;
            }
            if (z2 || this.a == null) {
                F0(J0() - ((long) i));
                return z ? j : -j;
            }
        }
        f fVar = new f();
        fVar.R0(j);
        fVar.Q0(b2);
        if (!z) {
            fVar.readByte();
        }
        throw new NumberFormatException("Number too large: " + fVar.z0());
    }

    public f S0(long j) {
        if (j == 0) {
            Q0(48);
        } else {
            long j2 = (j >>> 1) | j;
            long j3 = j2 | (j2 >>> 2);
            long j4 = j3 | (j3 >>> 4);
            long j5 = j4 | (j4 >>> 8);
            long j6 = j5 | (j5 >>> 16);
            long j7 = j6 | (j6 >>> 32);
            long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
            long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
            long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
            long j11 = j10 + (j10 >>> 8);
            long j12 = j11 + (j11 >>> 16);
            int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
            x xVarM0 = M0(i);
            byte[] bArr = xVarM0.a;
            int i2 = xVarM0.c;
            for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
                bArr[i3] = f2.e0.a.a()[(int) (15 & j)];
                j >>>= 4;
            }
            xVarM0.c += i;
            F0(J0() + ((long) i));
        }
        return this;
    }

    public f T0(int i) {
        x xVarM0 = M0(4);
        byte[] bArr = xVarM0.a;
        int i2 = xVarM0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        xVarM0.c = i5 + 1;
        F0(J0() + 4);
        return this;
    }

    @Override // f2.h
    public String U(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        byte b2 = (byte) 10;
        long jS = s(b2, 0L, j2);
        if (jS != -1) {
            return f2.e0.a.c(this, jS);
        }
        if (j2 < J0() && p(j2 - 1) == ((byte) 13) && p(j2) == b2) {
            return f2.e0.a.c(this, j2);
        }
        f fVar = new f();
        g(fVar, 0L, Math.min(32, J0()));
        throw new EOFException("\\n not found: limit=" + Math.min(J0(), j) + " content=" + fVar.W().k() + (char) 8230);
    }

    public f U0(long j) {
        x xVarM0 = M0(8);
        byte[] bArr = xVarM0.a;
        int i = xVarM0.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        xVarM0.c = i8 + 1;
        F0(J0() + 8);
        return this;
    }

    public f V0(int i) {
        x xVarM0 = M0(2);
        byte[] bArr = xVarM0.a;
        int i2 = xVarM0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        xVarM0.c = i3 + 1;
        F0(J0() + 2);
        return this;
    }

    public i W() {
        return o(J0());
    }

    public f W0(String str, int i, int i2, Charset charset) {
        kotlin.u.d.l.e(str, "string");
        kotlin.u.d.l.e(charset, "charset");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        if (kotlin.u.d.l.a(charset, kotlin.text.d.f5844b)) {
            Y0(str, i, i2);
            return this;
        }
        String strSubstring = str.substring(i, i2);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.u.d.l.d(bytes, "(this as java.lang.String).getBytes(charset)");
        P0(bytes, 0, bytes.length);
        return this;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g X(String str) {
        X0(str);
        return this;
    }

    public f X0(String str) {
        kotlin.u.d.l.e(str, "string");
        Y0(str, 0, str.length());
        return this;
    }

    public int Y() throws EOFException {
        return f2.c.c(readInt());
    }

    public f Y0(String str, int i, int i2) {
        kotlin.u.d.l.e(str, "string");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                x xVarM0 = M0(1);
                byte[] bArr = xVarM0.a;
                int i3 = xVarM0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = xVarM0.c;
                int i6 = (i3 + i4) - i5;
                xVarM0.c = i5 + i6;
                F0(J0() + ((long) i6));
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    x xVarM1 = M0(2);
                    byte[] bArr2 = xVarM1.a;
                    int i7 = xVarM1.c;
                    bArr2[i7] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt & '?') | 128);
                    xVarM1.c = i7 + 2;
                    F0(J0() + 2);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    x xVarM2 = M0(3);
                    byte[] bArr3 = xVarM2.a;
                    int i8 = xVarM2.c;
                    bArr3[i8] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt & '?') | 128);
                    xVarM2.c = i8 + 3;
                    F0(J0() + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        Q0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        x xVarM3 = M0(4);
                        byte[] bArr4 = xVarM3.a;
                        int i11 = xVarM3.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        xVarM3.c = i11 + 4;
                        F0(J0() + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public f Z0(int i) {
        if (i < 128) {
            Q0(i);
        } else if (i < 2048) {
            x xVarM0 = M0(2);
            byte[] bArr = xVarM0.a;
            int i2 = xVarM0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            xVarM0.c = i2 + 2;
            F0(J0() + 2);
        } else if (55296 <= i && 57343 >= i) {
            Q0(63);
        } else if (i < 65536) {
            x xVarM1 = M0(3);
            byte[] bArr2 = xVarM1.a;
            int i3 = xVarM1.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            xVarM1.c = i3 + 3;
            F0(J0() + 3);
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + f2.c.f(i));
            }
            x xVarM2 = M0(4);
            byte[] bArr3 = xVarM2.a;
            int i4 = xVarM2.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            xVarM2.c = i4 + 4;
            F0(J0() + 4);
        }
        return this;
    }

    public final void a() throws EOFException {
        e(J0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f clone() {
        return f();
    }

    public final long c() {
        long jJ0 = J0();
        if (jJ0 == 0) {
            return 0L;
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        x xVar2 = xVar.g;
        kotlin.u.d.l.c(xVar2);
        int i = xVar2.c;
        if (i < 8192 && xVar2.f5625e) {
            jJ0 -= (long) (i - xVar2.f5624b);
        }
        return jJ0;
    }

    @Override // f2.h
    public String c0(Charset charset) {
        kotlin.u.d.l.e(charset, "charset");
        return x0(this.f5609b, charset);
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g d0(byte[] bArr, int i, int i2) {
        P0(bArr, i, i2);
        return this;
    }

    @Override // f2.h
    public void e(long j) throws EOFException {
        while (j > 0) {
            x xVar = this.a;
            if (xVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, xVar.c - xVar.f5624b);
            long j2 = iMin;
            F0(J0() - j2);
            j -= j2;
            int i = xVar.f5624b + iMin;
            xVar.f5624b = i;
            if (i == xVar.c) {
                this.a = xVar.b();
                y.b(xVar);
            }
        }
    }

    @Override // f2.a0
    public void e0(f fVar, long j) {
        x xVar;
        kotlin.u.d.l.e(fVar, "source");
        if (!(fVar != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        f2.c.b(fVar.J0(), 0L, j);
        while (j > 0) {
            x xVar2 = fVar.a;
            kotlin.u.d.l.c(xVar2);
            int i = xVar2.c;
            x xVar3 = fVar.a;
            kotlin.u.d.l.c(xVar3);
            if (j < i - xVar3.f5624b) {
                x xVar4 = this.a;
                if (xVar4 != null) {
                    kotlin.u.d.l.c(xVar4);
                    xVar = xVar4.g;
                } else {
                    xVar = null;
                }
                if (xVar != null && xVar.f5625e) {
                    if ((((long) xVar.c) + j) - ((long) (xVar.d ? 0 : xVar.f5624b)) <= 8192) {
                        x xVar5 = fVar.a;
                        kotlin.u.d.l.c(xVar5);
                        xVar5.g(xVar, (int) j);
                        fVar.F0(fVar.J0() - j);
                        F0(J0() + j);
                        return;
                    }
                }
                x xVar6 = fVar.a;
                kotlin.u.d.l.c(xVar6);
                fVar.a = xVar6.e((int) j);
            }
            x xVar7 = fVar.a;
            kotlin.u.d.l.c(xVar7);
            long j2 = xVar7.c - xVar7.f5624b;
            fVar.a = xVar7.b();
            x xVar8 = this.a;
            if (xVar8 == null) {
                this.a = xVar7;
                xVar7.g = xVar7;
                xVar7.f = xVar7;
            } else {
                kotlin.u.d.l.c(xVar8);
                x xVar9 = xVar8.g;
                kotlin.u.d.l.c(xVar9);
                xVar9.c(xVar7);
                xVar7.a();
            }
            fVar.F0(fVar.J0() - j2);
            F0(J0() + j2);
            j -= j2;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (J0() != fVar.J0()) {
                return false;
            }
            if (J0() != 0) {
                x xVar = this.a;
                kotlin.u.d.l.c(xVar);
                x xVar2 = fVar.a;
                kotlin.u.d.l.c(xVar2);
                int i = xVar.f5624b;
                int i2 = xVar2.f5624b;
                long j = 0;
                while (j < J0()) {
                    long jMin = Math.min(xVar.c - i, xVar2.c - i2);
                    long j2 = 0;
                    while (j2 < jMin) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (xVar.a[i] != xVar2.a[i2]) {
                            return false;
                        }
                        j2++;
                        i = i3;
                        i2 = i4;
                    }
                    if (i == xVar.c) {
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                        i = xVar.f5624b;
                    }
                    if (i2 == xVar2.c) {
                        xVar2 = xVar2.f;
                        kotlin.u.d.l.c(xVar2);
                        i2 = xVar2.f5624b;
                    }
                    j += jMin;
                }
            }
        }
        return true;
    }

    public final f f() {
        f fVar = new f();
        if (J0() != 0) {
            x xVar = this.a;
            kotlin.u.d.l.c(xVar);
            x xVarD = xVar.d();
            fVar.a = xVarD;
            xVarD.g = xVarD;
            xVarD.f = xVarD;
            for (x xVar2 = xVar.f; xVar2 != xVar; xVar2 = xVar2.f) {
                x xVar3 = xVarD.g;
                kotlin.u.d.l.c(xVar3);
                kotlin.u.d.l.c(xVar2);
                xVar3.c(xVar2.d());
            }
            fVar.F0(J0());
        }
        return fVar;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g f0(String str, int i, int i2) {
        Y0(str, i, i2);
        return this;
    }

    @Override // f2.g, f2.a0, java.io.Flushable
    public void flush() {
    }

    public final f g(f fVar, long j, long j2) {
        kotlin.u.d.l.e(fVar, "out");
        f2.c.b(J0(), j, j2);
        if (j2 != 0) {
            fVar.F0(fVar.J0() + j2);
            x xVar = this.a;
            while (true) {
                kotlin.u.d.l.c(xVar);
                int i = xVar.c;
                int i2 = xVar.f5624b;
                if (j < i - i2) {
                    break;
                }
                j -= (long) (i - i2);
                xVar = xVar.f;
            }
            while (j2 > 0) {
                kotlin.u.d.l.c(xVar);
                x xVarD = xVar.d();
                int i3 = xVarD.f5624b + ((int) j);
                xVarD.f5624b = i3;
                xVarD.c = Math.min(i3 + ((int) j2), xVarD.c);
                x xVar2 = fVar.a;
                if (xVar2 == null) {
                    xVarD.g = xVarD;
                    xVarD.f = xVarD;
                    fVar.a = xVarD;
                } else {
                    kotlin.u.d.l.c(xVar2);
                    x xVar3 = xVar2.g;
                    kotlin.u.d.l.c(xVar3);
                    xVar3.c(xVarD);
                }
                j2 -= (long) (xVarD.c - xVarD.f5624b);
                xVar = xVar.f;
                j = 0;
            }
        }
        return this;
    }

    @Override // f2.g
    public long g0(c0 c0Var) throws IOException {
        kotlin.u.d.l.e(c0Var, "source");
        long j = 0;
        while (true) {
            long jU0 = c0Var.u0(this, 8192);
            if (jU0 == -1) {
                return j;
            }
            j += jU0;
        }
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g h0(long j) {
        S0(j);
        return this;
    }

    public int hashCode() {
        x xVar = this.a;
        if (xVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = xVar.c;
            for (int i3 = xVar.f5624b; i3 < i2; i3++) {
                i = (i * 31) + xVar.a[i3];
            }
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
        } while (xVar != this.a);
        return i;
    }

    @Override // f2.h, f2.g
    public f i() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // f2.c0
    public d0 j() {
        return d0.d;
    }

    @Override // f2.h
    public boolean k0(long j) {
        return this.f5609b >= j;
    }

    public f l() {
        return this;
    }

    public f m() {
        return this;
    }

    @Override // f2.h
    public String n0() throws EOFException {
        return U(Long.MAX_VALUE);
    }

    @Override // f2.h
    public i o(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (J0() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new i(o0(j));
        }
        i iVarL0 = L0((int) j);
        e(j);
        return iVarL0;
    }

    @Override // f2.h
    public byte[] o0(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (J0() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    public final byte p(long j) {
        f2.c.b(J0(), j, 1L);
        x xVar = this.a;
        if (xVar == null) {
            x xVar2 = null;
            kotlin.u.d.l.c(null);
            return xVar2.a[(int) ((((long) xVar2.f5624b) + j) - (-1))];
        }
        if (J0() - j < j) {
            long jJ0 = J0();
            while (jJ0 > j) {
                xVar = xVar.g;
                kotlin.u.d.l.c(xVar);
                jJ0 -= (long) (xVar.c - xVar.f5624b);
            }
            kotlin.u.d.l.c(xVar);
            return xVar.a[(int) ((((long) xVar.f5624b) + j) - jJ0)];
        }
        long j2 = 0;
        while (true) {
            long j3 = ((long) (xVar.c - xVar.f5624b)) + j2;
            if (j3 > j) {
                kotlin.u.d.l.c(xVar);
                return xVar.a[(int) ((((long) xVar.f5624b) + j) - j2)];
            }
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
            j2 = j3;
        }
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g q() {
        l();
        return this;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g q0(byte[] bArr) {
        O0(bArr);
        return this;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g r(int i) {
        V0(i);
        return this;
    }

    public short r0() throws EOFException {
        return f2.c.d(readShort());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        kotlin.u.d.l.e(byteBuffer, "sink");
        x xVar = this.a;
        if (xVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), xVar.c - xVar.f5624b);
        byteBuffer.put(xVar.a, xVar.f5624b, iMin);
        int i = xVar.f5624b + iMin;
        xVar.f5624b = i;
        this.f5609b -= (long) iMin;
        if (i == xVar.c) {
            this.a = xVar.b();
            y.b(xVar);
        }
        return iMin;
    }

    @Override // f2.h
    public byte readByte() throws EOFException {
        if (J0() == 0) {
            throw new EOFException();
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.f5624b;
        int i2 = xVar.c;
        int i3 = i + 1;
        byte b2 = xVar.a[i];
        F0(J0() - 1);
        if (i3 == i2) {
            this.a = xVar.b();
            y.b(xVar);
        } else {
            xVar.f5624b = i3;
        }
        return b2;
    }

    @Override // f2.h
    public void readFully(byte[] bArr) throws EOFException {
        kotlin.u.d.l.e(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int iE = E(bArr, i, bArr.length - i);
            if (iE == -1) {
                throw new EOFException();
            }
            i += iE;
        }
    }

    @Override // f2.h
    public int readInt() throws EOFException {
        if (J0() < 4) {
            throw new EOFException();
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.f5624b;
        int i2 = xVar.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = xVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        F0(J0() - 4);
        if (i8 == i2) {
            this.a = xVar.b();
            y.b(xVar);
        } else {
            xVar.f5624b = i8;
        }
        return i9;
    }

    @Override // f2.h
    public long readLong() throws EOFException {
        if (J0() < 8) {
            throw new EOFException();
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.f5624b;
        int i2 = xVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = xVar.a;
        int i3 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j4 = ((((long) bArr[i5]) & 255) << 32) | j3;
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        F0(J0() - 8);
        if (i10 == i2) {
            this.a = xVar.b();
            y.b(xVar);
        } else {
            xVar.f5624b = i10;
        }
        return j8;
    }

    @Override // f2.h
    public short readShort() throws EOFException {
        if (J0() < 2) {
            throw new EOFException();
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.f5624b;
        int i2 = xVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = xVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        F0(J0() - 2);
        if (i4 == i2) {
            this.a = xVar.b();
            y.b(xVar);
        } else {
            xVar.f5624b = i4;
        }
        return (short) i5;
    }

    public long s(byte b2, long j, long j2) {
        x xVar;
        int i;
        long jJ0 = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + J0() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > J0()) {
            j2 = J0();
        }
        if (j == j2 || (xVar = this.a) == null) {
            return -1L;
        }
        if (J0() - j < j) {
            jJ0 = J0();
            while (jJ0 > j) {
                xVar = xVar.g;
                kotlin.u.d.l.c(xVar);
                jJ0 -= (long) (xVar.c - xVar.f5624b);
            }
            if (xVar == null) {
                return -1L;
            }
            while (jJ0 < j2) {
                byte[] bArr = xVar.a;
                int iMin = (int) Math.min(xVar.c, (((long) xVar.f5624b) + j2) - jJ0);
                i = (int) ((((long) xVar.f5624b) + j) - jJ0);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                jJ0 += (long) (xVar.c - xVar.f5624b);
                xVar = xVar.f;
                kotlin.u.d.l.c(xVar);
                j = jJ0;
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (xVar.c - xVar.f5624b)) + jJ0;
            if (j3 > j) {
                break;
            }
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
            jJ0 = j3;
        }
        if (xVar == null) {
            return -1L;
        }
        while (jJ0 < j2) {
            byte[] bArr2 = xVar.a;
            int iMin2 = (int) Math.min(xVar.c, (((long) xVar.f5624b) + j2) - jJ0);
            i = (int) ((((long) xVar.f5624b) + j) - jJ0);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            jJ0 += (long) (xVar.c - xVar.f5624b);
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
            j = jJ0;
        }
        return -1L;
        return ((long) (i - xVar.f5624b)) + jJ0;
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g s0(i iVar) {
        N0(iVar);
        return this;
    }

    public String toString() {
        return K0().toString();
    }

    @Override // f2.g
    public /* bridge */ /* synthetic */ g u(int i) {
        T0(i);
        return this;
    }

    @Override // f2.c0
    public long u0(f fVar, long j) {
        kotlin.u.d.l.e(fVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (J0() == 0) {
            return -1L;
        }
        if (j > J0()) {
            j = J0();
        }
        fVar.e0(this, j);
        return j;
    }

    @Override // f2.h
    public long v0(a0 a0Var) throws IOException {
        kotlin.u.d.l.e(a0Var, "sink");
        long jJ0 = J0();
        if (jJ0 > 0) {
            a0Var.e0(this, jJ0);
        }
        return jJ0;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        kotlin.u.d.l.e(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            x xVarM0 = M0(1);
            int iMin = Math.min(i, 8192 - xVarM0.c);
            byteBuffer.get(xVarM0.a, xVarM0.c, iMin);
            i -= iMin;
            xVarM0.c += iMin;
        }
        this.f5609b += (long) iRemaining;
        return iRemaining;
    }

    public long x(i iVar, long j) throws IOException {
        long j2 = j;
        kotlin.u.d.l.e(iVar, "bytes");
        if (!(iVar.v() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j3 = 0;
        if (!(j2 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j2).toString());
        }
        x xVar = this.a;
        if (xVar != null) {
            if (J0() - j2 < j2) {
                long jJ0 = J0();
                while (jJ0 > j2) {
                    xVar = xVar.g;
                    kotlin.u.d.l.c(xVar);
                    jJ0 -= (long) (xVar.c - xVar.f5624b);
                }
                if (xVar != null) {
                    byte[] bArrL = iVar.l();
                    byte b2 = bArrL[0];
                    int iV = iVar.v();
                    long jJ1 = (J0() - ((long) iV)) + 1;
                    while (jJ0 < jJ1) {
                        byte[] bArr = xVar.a;
                        long j4 = jJ0;
                        int iMin = (int) Math.min(xVar.c, (((long) xVar.f5624b) + jJ1) - jJ0);
                        for (int i = (int) ((((long) xVar.f5624b) + j2) - j4); i < iMin; i++) {
                            if (bArr[i] == b2 && f2.e0.a.b(xVar, i + 1, bArrL, 1, iV)) {
                                return ((long) (i - xVar.f5624b)) + j4;
                            }
                        }
                        jJ0 = j4 + ((long) (xVar.c - xVar.f5624b));
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                        j2 = jJ0;
                    }
                }
            } else {
                while (true) {
                    long j5 = ((long) (xVar.c - xVar.f5624b)) + j3;
                    if (j5 > j2) {
                        break;
                    }
                    xVar = xVar.f;
                    kotlin.u.d.l.c(xVar);
                    j3 = j5;
                }
                if (xVar != null) {
                    byte[] bArrL2 = iVar.l();
                    byte b3 = bArrL2[0];
                    int iV2 = iVar.v();
                    long jJ2 = (J0() - ((long) iV2)) + 1;
                    while (j3 < jJ2) {
                        byte[] bArr2 = xVar.a;
                        long j6 = jJ2;
                        int iMin2 = (int) Math.min(xVar.c, (((long) xVar.f5624b) + jJ2) - j3);
                        for (int i2 = (int) ((((long) xVar.f5624b) + j2) - j3); i2 < iMin2; i2++) {
                            if (bArr2[i2] == b3 && f2.e0.a.b(xVar, i2 + 1, bArrL2, 1, iV2)) {
                                return ((long) (i2 - xVar.f5624b)) + j3;
                            }
                        }
                        j3 += (long) (xVar.c - xVar.f5624b);
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                        j2 = j3;
                        jJ2 = j6;
                    }
                }
            }
        }
        return -1L;
    }

    public String x0(long j, Charset charset) throws EOFException {
        kotlin.u.d.l.e(charset, "charset");
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f5609b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        x xVar = this.a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.f5624b;
        if (((long) i) + j > xVar.c) {
            return new String(o0(j), charset);
        }
        int i2 = (int) j;
        String str = new String(xVar.a, i, i2, charset);
        int i3 = xVar.f5624b + i2;
        xVar.f5624b = i3;
        this.f5609b -= j;
        if (i3 == xVar.c) {
            this.a = xVar.b();
            y.b(xVar);
        }
        return str;
    }

    public long y(i iVar, long j) {
        int i;
        int i2;
        kotlin.u.d.l.e(iVar, "targetBytes");
        long jJ0 = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        x xVar = this.a;
        if (xVar == null) {
            return -1L;
        }
        if (J0() - j < j) {
            jJ0 = J0();
            while (jJ0 > j) {
                xVar = xVar.g;
                kotlin.u.d.l.c(xVar);
                jJ0 -= (long) (xVar.c - xVar.f5624b);
            }
            if (xVar == null) {
                return -1L;
            }
            if (iVar.v() == 2) {
                byte bF = iVar.f(0);
                byte bF2 = iVar.f(1);
                while (jJ0 < J0()) {
                    byte[] bArr = xVar.a;
                    i = (int) ((((long) xVar.f5624b) + j) - jJ0);
                    int i3 = xVar.c;
                    while (true) {
                        if (i >= i3) {
                            jJ0 += (long) (xVar.c - xVar.f5624b);
                            xVar = xVar.f;
                            kotlin.u.d.l.c(xVar);
                            j = jJ0;
                        } else {
                            byte b2 = bArr[i];
                            if (b2 == bF || b2 == bF2) {
                                i2 = xVar.f5624b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrL = iVar.l();
            while (jJ0 < J0()) {
                byte[] bArr2 = xVar.a;
                i = (int) ((((long) xVar.f5624b) + j) - jJ0);
                int i4 = xVar.c;
                while (true) {
                    if (i < i4) {
                        byte b3 = bArr2[i];
                        int length = bArrL.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b3 == bArrL[i5]) {
                                i2 = xVar.f5624b;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        jJ0 += (long) (xVar.c - xVar.f5624b);
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                        j = jJ0;
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j2 = ((long) (xVar.c - xVar.f5624b)) + jJ0;
            if (j2 > j) {
                break;
            }
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
            jJ0 = j2;
        }
        if (xVar == null) {
            return -1L;
        }
        if (iVar.v() == 2) {
            byte bF3 = iVar.f(0);
            byte bF4 = iVar.f(1);
            while (jJ0 < J0()) {
                byte[] bArr3 = xVar.a;
                i = (int) ((((long) xVar.f5624b) + j) - jJ0);
                int i6 = xVar.c;
                while (true) {
                    if (i >= i6) {
                        jJ0 += (long) (xVar.c - xVar.f5624b);
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                        j = jJ0;
                    } else {
                        byte b4 = bArr3[i];
                        if (b4 == bF3 || b4 == bF4) {
                            i2 = xVar.f5624b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrL2 = iVar.l();
        while (jJ0 < J0()) {
            byte[] bArr4 = xVar.a;
            i = (int) ((((long) xVar.f5624b) + j) - jJ0);
            int i7 = xVar.c;
            while (true) {
                if (i < i7) {
                    byte b5 = bArr4[i];
                    int length2 = bArrL2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b5 == bArrL2[i8]) {
                            i2 = xVar.f5624b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    jJ0 += (long) (xVar.c - xVar.f5624b);
                    xVar = xVar.f;
                    kotlin.u.d.l.c(xVar);
                    j = jJ0;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + jJ0;
    }

    public boolean z(long j, i iVar) {
        kotlin.u.d.l.e(iVar, "bytes");
        return D(j, iVar, 0, iVar.v());
    }

    public String z0() {
        return x0(this.f5609b, kotlin.text.d.f5844b);
    }

    /* JADX INFO: compiled from: Buffer.kt */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(f.this.J0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (f.this.J0() > 0) {
                return f.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return f.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            kotlin.u.d.l.e(bArr, "sink");
            return f.this.E(bArr, i, i2);
        }
    }
}
