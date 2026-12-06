package com.facebook.common.memory;

import java.io.InputStream;
import p1.b.d.c.k;

/* JADX INFO: compiled from: PooledByteBufferInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends InputStream {
    final PooledByteBuffer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2680b;
    int c;

    public h(PooledByteBuffer pooledByteBuffer) {
        k.b(Boolean.valueOf(!pooledByteBuffer.isClosed()));
        k.g(pooledByteBuffer);
        this.a = pooledByteBuffer;
        this.f2680b = 0;
        this.c = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.a.size() - this.f2680b;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.c = this.f2680b;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.a;
        int i = this.f2680b;
        this.f2680b = i + 1;
        return pooledByteBuffer.d(i) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f2680b = this.c;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        k.b(Boolean.valueOf(j >= 0));
        int iMin = Math.min((int) j, available());
        this.f2680b += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i2);
            this.a.k(this.f2680b, bArr, i, iMin);
            this.f2680b += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
    }
}
