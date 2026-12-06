package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: InstrHttpOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends OutputStream {
    private final OutputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.util.f f4853b;
    com.google.firebase.perf.metrics.d c;
    long d = -1;

    public b(OutputStream outputStream, com.google.firebase.perf.metrics.d dVar, com.google.firebase.perf.util.f fVar) {
        this.a = outputStream;
        this.c = dVar;
        this.f4853b = fVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j = this.d;
        if (j != -1) {
            this.c.m(j);
        }
        this.c.q(this.f4853b.b());
        try {
            this.a.close();
        } catch (IOException e2) {
            this.c.r(this.f4853b.b());
            h.d(this.c);
            throw e2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.a.flush();
        } catch (IOException e2) {
            this.c.r(this.f4853b.b());
            h.d(this.c);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        try {
            this.a.write(i);
            long j = this.d + 1;
            this.d = j;
            this.c.m(j);
        } catch (IOException e2) {
            this.c.r(this.f4853b.b());
            h.d(this.c);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.a.write(bArr);
            long length = this.d + ((long) bArr.length);
            this.d = length;
            this.c.m(length);
        } catch (IOException e2) {
            this.c.r(this.f4853b.b());
            h.d(this.c);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            this.a.write(bArr, i, i2);
            long j = this.d + ((long) i2);
            this.d = j;
            this.c.m(j);
        } catch (IOException e2) {
            this.c.r(this.f4853b.b());
            h.d(this.c);
            throw e2;
        }
    }
}
