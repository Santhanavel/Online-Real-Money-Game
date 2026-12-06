package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MarkableInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
final class m extends InputStream {
    private final InputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5208b;
    private long c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5209e;

    public m(InputStream inputStream) {
        this(inputStream, 4096);
    }

    private void c(long j) {
        try {
            if (this.c >= this.f5208b || this.f5208b > this.d) {
                this.c = this.f5208b;
                this.a.mark((int) (j - this.f5208b));
            } else {
                this.a.reset();
                this.a.mark((int) (j - this.c));
                f(this.c, this.f5208b);
            }
            this.d = j;
        } catch (IOException e2) {
            throw new IllegalStateException("Unable to mark: " + e2);
        }
    }

    private void f(long j, long j2) throws IOException {
        while (j < j2) {
            long jSkip = this.a.skip(j2 - j);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j += jSkip;
        }
    }

    public void a(long j) throws IOException {
        if (this.f5208b > this.d || j < this.c) {
            throw new IOException("Cannot reset");
        }
        this.a.reset();
        f(this.c, j);
        this.f5208b = j;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    public long b(int i) {
        long j = this.f5208b + ((long) i);
        if (this.d < j) {
            c(j);
        }
        return this.f5208b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f5209e = b(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.a.read();
        if (i != -1) {
            this.f5208b++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        a(this.f5209e);
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = this.a.skip(j);
        this.f5208b += jSkip;
        return jSkip;
    }

    public m(InputStream inputStream, int i) {
        this.f5209e = -1L;
        this.a = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i = this.a.read(bArr);
        if (i != -1) {
            this.f5208b += (long) i;
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.f5208b += (long) i3;
        }
        return i3;
    }
}
