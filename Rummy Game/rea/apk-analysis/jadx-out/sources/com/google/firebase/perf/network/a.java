package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InstrHttpInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends InputStream {
    private final InputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.d f4851b;
    private final com.google.firebase.perf.util.f c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4852e;
    private long d = -1;
    private long f = -1;

    public a(InputStream inputStream, com.google.firebase.perf.metrics.d dVar, com.google.firebase.perf.util.f fVar) {
        this.c = fVar;
        this.a = inputStream;
        this.f4851b = dVar;
        this.f4852e = dVar.e();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.a.available();
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jB = this.c.b();
        if (this.f == -1) {
            this.f = jB;
        }
        try {
            this.a.close();
            if (this.d != -1) {
                this.f4851b.p(this.d);
            }
            if (this.f4852e != -1) {
                this.f4851b.s(this.f4852e);
            }
            this.f4851b.r(this.f);
            this.f4851b.b();
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = this.a.read();
            long jB = this.c.b();
            if (this.f4852e == -1) {
                this.f4852e = jB;
            }
            if (i == -1 && this.f == -1) {
                this.f = jB;
                this.f4851b.r(jB);
                this.f4851b.b();
            } else {
                long j = this.d + 1;
                this.d = j;
                this.f4851b.p(j);
            }
            return i;
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.a.reset();
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            long jSkip = this.a.skip(j);
            long jB = this.c.b();
            if (this.f4852e == -1) {
                this.f4852e = jB;
            }
            if (jSkip == -1 && this.f == -1) {
                this.f = jB;
                this.f4851b.r(jB);
            } else {
                long j2 = this.d + jSkip;
                this.d = j2;
                this.f4851b.p(j2);
            }
            return jSkip;
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int i3 = this.a.read(bArr, i, i2);
            long jB = this.c.b();
            if (this.f4852e == -1) {
                this.f4852e = jB;
            }
            if (i3 == -1 && this.f == -1) {
                this.f = jB;
                this.f4851b.r(jB);
                this.f4851b.b();
            } else {
                long j = this.d + ((long) i3);
                this.d = j;
                this.f4851b.p(j);
            }
            return i3;
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i = this.a.read(bArr);
            long jB = this.c.b();
            if (this.f4852e == -1) {
                this.f4852e = jB;
            }
            if (i == -1 && this.f == -1) {
                this.f = jB;
                this.f4851b.r(jB);
                this.f4851b.b();
            } else {
                long j = this.d + ((long) i);
                this.d = j;
                this.f4851b.p(j);
            }
            return i;
        } catch (IOException e2) {
            this.f4851b.r(this.c.b());
            h.d(this.f4851b);
            throw e2;
        }
    }
}
