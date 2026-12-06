package com.facebook.common.memory;

import java.io.IOException;
import java.io.InputStream;
import p1.b.d.c.k;

/* JADX INFO: compiled from: PooledByteArrayBufferedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends InputStream {
    private final InputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f2678b;
    private final com.facebook.common.references.h<byte[]> c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2679e;
    private boolean f;

    public f(InputStream inputStream, byte[] bArr, com.facebook.common.references.h<byte[]> hVar) {
        k.g(inputStream);
        this.a = inputStream;
        k.g(bArr);
        this.f2678b = bArr;
        k.g(hVar);
        this.c = hVar;
        this.d = 0;
        this.f2679e = 0;
        this.f = false;
    }

    private boolean a() throws IOException {
        if (this.f2679e < this.d) {
            return true;
        }
        int i = this.a.read(this.f2678b);
        if (i <= 0) {
            return false;
        }
        this.d = i;
        this.f2679e = 0;
        return true;
    }

    private void b() throws IOException {
        if (this.f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        k.i(this.f2679e <= this.d);
        b();
        return (this.d - this.f2679e) + this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.a(this.f2678b);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f) {
            p1.b.d.d.a.i("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        k.i(this.f2679e <= this.d);
        b();
        if (!a()) {
            return -1;
        }
        byte[] bArr = this.f2678b;
        int i = this.f2679e;
        this.f2679e = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        k.i(this.f2679e <= this.d);
        b();
        int i = this.d;
        int i2 = this.f2679e;
        long j2 = i - i2;
        if (j2 >= j) {
            this.f2679e = (int) (((long) i2) + j);
            return j;
        }
        this.f2679e = i;
        return j2 + this.a.skip(j - j2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        k.i(this.f2679e <= this.d);
        b();
        if (!a()) {
            return -1;
        }
        int iMin = Math.min(this.d - this.f2679e, i2);
        System.arraycopy(this.f2678b, this.f2679e, bArr, i, iMin);
        this.f2679e += iMin;
        return iMin;
    }
}
