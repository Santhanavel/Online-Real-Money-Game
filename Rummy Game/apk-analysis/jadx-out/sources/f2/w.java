package f2;

import in.juspay.hypersdk.core.Labels;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements h {
    public final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5623b;
    public final c0 c;

    public w(c0 c0Var) {
        kotlin.u.d.l.e(c0Var, "source");
        this.c = c0Var;
        this.a = new f();
    }

    @Override // f2.h
    public byte[] A() throws IOException {
        this.a.g0(this.c);
        return this.a.A();
    }

    @Override // f2.h
    public long C(i iVar) {
        kotlin.u.d.l.e(iVar, "bytes");
        return c(iVar, 0L);
    }

    @Override // f2.h
    public void C0(long j) throws EOFException {
        if (!k0(j)) {
            throw new EOFException();
        }
    }

    @Override // f2.h
    public long G0() throws EOFException {
        C0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!k0(i2)) {
                break;
            }
            byte bP = this.a.p(i);
            if ((bP < ((byte) 48) || bP > ((byte) 57)) && ((bP < ((byte) 97) || bP > ((byte) 102)) && (bP < ((byte) 65) || bP > ((byte) 70)))) {
                if (i != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                kotlin.text.a.a(16);
                kotlin.text.a.a(16);
                String string = Integer.toString(bP, 16);
                kotlin.u.d.l.d(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i = i2;
        }
        return this.a.G0();
    }

    @Override // f2.h
    public InputStream H0() {
        return new a();
    }

    @Override // f2.h
    public boolean I() {
        if (!this.f5623b) {
            return this.a.I() && this.c.u0(this.a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f2.h
    public int I0(t tVar) throws EOFException {
        kotlin.u.d.l.e(tVar, "options");
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iD = f2.e0.a.d(this.a, tVar, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                this.a.e(tVar.e()[iD].v());
                return iD;
            }
        } while (this.c.u0(this.a, 8192) != -1);
        return -1;
    }

    @Override // f2.h
    public void P(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        try {
            C0(j);
            this.a.P(fVar, j);
        } catch (EOFException e2) {
            fVar.g0(this.a);
            throw e2;
        }
    }

    @Override // f2.h
    public long Q(i iVar) {
        kotlin.u.d.l.e(iVar, "targetBytes");
        return f(iVar, 0L);
    }

    @Override // f2.h
    public long S() throws EOFException {
        C0(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!k0(j2)) {
                break;
            }
            byte bP = this.a.p(j);
            if ((bP < ((byte) 48) || bP > ((byte) 57)) && !(j == 0 && bP == ((byte) 45))) {
                if (j != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9] or '-' character but was 0x");
                kotlin.text.a.a(16);
                kotlin.text.a.a(16);
                String string = Integer.toString(bP, 16);
                kotlin.u.d.l.d(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            j = j2;
        }
        return this.a.S();
    }

    @Override // f2.h
    public String U(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b2 = (byte) 10;
        long jB = b(b2, 0L, j2);
        if (jB != -1) {
            return f2.e0.a.c(this.a, jB);
        }
        if (j2 < Long.MAX_VALUE && k0(j2) && this.a.p(j2 - 1) == ((byte) 13) && k0(1 + j2) && this.a.p(j2) == b2) {
            return f2.e0.a.c(this.a, j2);
        }
        f fVar = new f();
        f fVar2 = this.a;
        fVar2.g(fVar, 0L, Math.min(32, fVar2.J0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.a.J0(), j) + " content=" + fVar.W().k() + "…");
    }

    public long a(byte b2) {
        return b(b2, 0L, Long.MAX_VALUE);
    }

    public long b(byte b2, long j, long j2) {
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        while (j < j2) {
            long jS = this.a.s(b2, j, j2);
            if (jS != -1) {
                return jS;
            }
            long jJ0 = this.a.J0();
            if (jJ0 >= j2 || this.c.u0(this.a, 8192) == -1) {
                return -1L;
            }
            j = Math.max(j, jJ0);
        }
        return -1L;
    }

    public long c(i iVar, long j) throws IOException {
        kotlin.u.d.l.e(iVar, "bytes");
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jX = this.a.x(iVar, j);
            if (jX != -1) {
                return jX;
            }
            long jJ0 = this.a.J0();
            if (this.c.u0(this.a, 8192) == -1) {
                return -1L;
            }
            j = Math.max(j, (jJ0 - ((long) iVar.v())) + 1);
        }
    }

    @Override // f2.h
    public String c0(Charset charset) throws IOException {
        kotlin.u.d.l.e(charset, "charset");
        this.a.g0(this.c);
        return this.a.c0(charset);
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f5623b) {
            return;
        }
        this.f5623b = true;
        this.c.close();
        this.a.a();
    }

    @Override // f2.h
    public void e(long j) throws EOFException {
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            if (this.a.J0() == 0 && this.c.u0(this.a, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.J0());
            this.a.e(jMin);
            j -= jMin;
        }
    }

    public long f(i iVar, long j) {
        kotlin.u.d.l.e(iVar, "targetBytes");
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jY = this.a.y(iVar, j);
            if (jY != -1) {
                return jY;
            }
            long jJ0 = this.a.J0();
            if (this.c.u0(this.a, 8192) == -1) {
                return -1L;
            }
            j = Math.max(j, jJ0);
        }
    }

    public int g() throws EOFException {
        C0(4L);
        return this.a.Y();
    }

    @Override // f2.h, f2.g
    public f i() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f5623b;
    }

    @Override // f2.c0
    public d0 j() {
        return this.c.j();
    }

    @Override // f2.h
    public boolean k0(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.a.J0() < j) {
            if (this.c.u0(this.a, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    public short l() throws EOFException {
        C0(2L);
        return this.a.r0();
    }

    @Override // f2.h
    public String n0() {
        return U(Long.MAX_VALUE);
    }

    @Override // f2.h
    public i o(long j) throws EOFException {
        C0(j);
        return this.a.o(j);
    }

    @Override // f2.h
    public byte[] o0(long j) throws EOFException {
        C0(j);
        return this.a.o0(j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        kotlin.u.d.l.e(byteBuffer, "sink");
        if (this.a.J0() == 0 && this.c.u0(this.a, 8192) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // f2.h
    public byte readByte() throws EOFException {
        C0(1L);
        return this.a.readByte();
    }

    @Override // f2.h
    public void readFully(byte[] bArr) throws EOFException {
        kotlin.u.d.l.e(bArr, "sink");
        try {
            C0(bArr.length);
            this.a.readFully(bArr);
        } catch (EOFException e2) {
            int i = 0;
            while (this.a.J0() > 0) {
                f fVar = this.a;
                int iE = fVar.E(bArr, i, (int) fVar.J0());
                if (iE == -1) {
                    throw new AssertionError();
                }
                i += iE;
            }
            throw e2;
        }
    }

    @Override // f2.h
    public int readInt() throws EOFException {
        C0(4L);
        return this.a.readInt();
    }

    @Override // f2.h
    public long readLong() throws EOFException {
        C0(8L);
        return this.a.readLong();
    }

    @Override // f2.h
    public short readShort() throws EOFException {
        C0(2L);
        return this.a.readShort();
    }

    public String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // f2.c0
    public long u0(f fVar, long j) {
        kotlin.u.d.l.e(fVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(true ^ this.f5623b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.a.J0() == 0 && this.c.u0(this.a, 8192) == -1) {
            return -1L;
        }
        return this.a.u0(fVar, Math.min(j, this.a.J0()));
    }

    @Override // f2.h
    public long v0(a0 a0Var) throws IOException {
        kotlin.u.d.l.e(a0Var, "sink");
        long j = 0;
        while (this.c.u0(this.a, 8192) != -1) {
            long jC = this.a.c();
            if (jC > 0) {
                j += jC;
                a0Var.e0(this.a, jC);
            }
        }
        if (this.a.J0() <= 0) {
            return j;
        }
        long jJ0 = j + this.a.J0();
        f fVar = this.a;
        a0Var.e0(fVar, fVar.J0());
        return jJ0;
    }

    /* JADX INFO: compiled from: RealBufferedSource.kt */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            w wVar = w.this;
            if (wVar.f5623b) {
                throw new IOException("closed");
            }
            return (int) Math.min(wVar.a.J0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            w.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            w wVar = w.this;
            if (wVar.f5623b) {
                throw new IOException("closed");
            }
            if (wVar.a.J0() == 0) {
                w wVar2 = w.this;
                if (wVar2.c.u0(wVar2.a, 8192) == -1) {
                    return -1;
                }
            }
            return w.this.a.readByte() & 255;
        }

        public String toString() {
            return w.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            kotlin.u.d.l.e(bArr, Labels.Device.DATA);
            if (!w.this.f5623b) {
                c.b(bArr.length, i, i2);
                if (w.this.a.J0() == 0) {
                    w wVar = w.this;
                    if (wVar.c.u0(wVar.a, 8192) == -1) {
                        return -1;
                    }
                }
                return w.this.a.E(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }
}
