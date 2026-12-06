package f2;

import in.juspay.hypersdk.core.Labels;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RealBufferedSink.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements g {
    public final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5622b;
    public final a0 c;

    public v(a0 a0Var) {
        kotlin.u.d.l.e(a0Var, "sink");
        this.c = a0Var;
        this.a = new f();
    }

    @Override // f2.g
    public g D0(long j) throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.R0(j);
        R();
        return this;
    }

    @Override // f2.g
    public OutputStream E0() {
        return new a();
    }

    @Override // f2.g
    public g K(int i) throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.Q0(i);
        R();
        return this;
    }

    @Override // f2.g
    public g R() throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        long jC = this.a.c();
        if (jC > 0) {
            this.c.e0(this.a, jC);
        }
        return this;
    }

    @Override // f2.g
    public g X(String str) {
        kotlin.u.d.l.e(str, "string");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.X0(str);
        return R();
    }

    @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f5622b) {
            return;
        }
        Throwable th = null;
        try {
            if (this.a.J0() > 0) {
                this.c.e0(this.a, this.a.J0());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f5622b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // f2.g
    public g d0(byte[] bArr, int i, int i2) throws IOException {
        kotlin.u.d.l.e(bArr, "source");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.P0(bArr, i, i2);
        R();
        return this;
    }

    @Override // f2.a0
    public void e0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "source");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.e0(fVar, j);
        R();
    }

    @Override // f2.g
    public g f0(String str, int i, int i2) throws IOException {
        kotlin.u.d.l.e(str, "string");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.Y0(str, i, i2);
        R();
        return this;
    }

    @Override // f2.g, f2.a0, java.io.Flushable
    public void flush() throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.a.J0() > 0) {
            a0 a0Var = this.c;
            f fVar = this.a;
            a0Var.e0(fVar, fVar.J0());
        }
        this.c.flush();
    }

    @Override // f2.g
    public long g0(c0 c0Var) throws IOException {
        kotlin.u.d.l.e(c0Var, "source");
        long j = 0;
        while (true) {
            long jU0 = c0Var.u0(this.a, 8192);
            if (jU0 == -1) {
                return j;
            }
            j += jU0;
            R();
        }
    }

    @Override // f2.g
    public g h0(long j) {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.S0(j);
        return R();
    }

    @Override // f2.g
    public f i() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f5622b;
    }

    @Override // f2.a0
    public d0 j() {
        return this.c.j();
    }

    @Override // f2.g
    public g q() throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        long jJ0 = this.a.J0();
        if (jJ0 > 0) {
            this.c.e0(this.a, jJ0);
        }
        return this;
    }

    @Override // f2.g
    public g q0(byte[] bArr) throws IOException {
        kotlin.u.d.l.e(bArr, "source");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.O0(bArr);
        R();
        return this;
    }

    @Override // f2.g
    public g r(int i) throws IOException {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.V0(i);
        R();
        return this;
    }

    @Override // f2.g
    public g s0(i iVar) throws IOException {
        kotlin.u.d.l.e(iVar, "byteString");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.N0(iVar);
        R();
        return this;
    }

    public String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // f2.g
    public g u(int i) {
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.T0(i);
        return R();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        kotlin.u.d.l.e(byteBuffer, "source");
        if (!(!this.f5622b)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.a.write(byteBuffer);
        R();
        return iWrite;
    }

    /* JADX INFO: compiled from: RealBufferedSink.kt */
    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            v.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            v vVar = v.this;
            if (vVar.f5622b) {
                return;
            }
            vVar.flush();
        }

        public String toString() {
            return v.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            v vVar = v.this;
            if (vVar.f5622b) {
                throw new IOException("closed");
            }
            vVar.a.Q0((byte) i);
            v.this.R();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            kotlin.u.d.l.e(bArr, Labels.Device.DATA);
            v vVar = v.this;
            if (!vVar.f5622b) {
                vVar.a.P0(bArr, i, i2);
                v.this.R();
                return;
            }
            throw new IOException("closed");
        }
    }
}
