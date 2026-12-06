package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
final class c0 extends InputStream {
    private final InputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4287b;

    c0(InputStream inputStream, long j) {
        this.a = inputStream;
        this.f4287b = j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.a.close();
        this.f4287b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        long j = this.f4287b;
        if (j <= 0) {
            return -1;
        }
        this.f4287b = j - 1;
        return this.a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.f4287b;
        if (j <= 0) {
            return -1;
        }
        int i3 = this.a.read(bArr, i, (int) Math.min(i2, j));
        if (i3 != -1) {
            this.f4287b -= (long) i3;
        }
        return i3;
    }
}
