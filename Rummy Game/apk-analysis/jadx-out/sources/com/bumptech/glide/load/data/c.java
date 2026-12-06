package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {
    private final OutputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f2218b;
    private com.bumptech.glide.load.engine.y.b c;
    private int d;

    public c(OutputStream outputStream, com.bumptech.glide.load.engine.y.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i = this.d;
        if (i > 0) {
            this.a.write(this.f2218b, 0, i);
            this.d = 0;
        }
    }

    private void b() throws IOException {
        if (this.d == this.f2218b.length) {
            a();
        }
    }

    private void c() {
        byte[] bArr = this.f2218b;
        if (bArr != null) {
            this.c.put(bArr);
            this.f2218b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.a.close();
            c();
        } catch (Throwable th) {
            this.a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f2218b;
        int i2 = this.d;
        this.d = i2 + 1;
        bArr[i2] = (byte) i;
        b();
    }

    c(OutputStream outputStream, com.bumptech.glide.load.engine.y.b bVar, int i) {
        this.a = outputStream;
        this.c = bVar;
        this.f2218b = (byte[]) bVar.d(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            if (this.d == 0 && i4 >= this.f2218b.length) {
                this.a.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f2218b.length - this.d);
            System.arraycopy(bArr, i5, this.f2218b, this.d, iMin);
            this.d += iMin;
            i3 += iMin;
            b();
        } while (i3 < i2);
    }
}
