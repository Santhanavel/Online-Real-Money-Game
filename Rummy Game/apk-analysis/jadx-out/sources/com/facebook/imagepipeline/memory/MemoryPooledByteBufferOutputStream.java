package com.facebook.imagepipeline.memory;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MemoryPooledByteBufferOutputStream extends com.facebook.common.memory.i {
    private final u a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.facebook.common.references.a<t> f2857b;
    private int c;

    public static class InvalidStreamException extends RuntimeException {
        public InvalidStreamException() {
            super("OutputStream no longer valid");
        }
    }

    public MemoryPooledByteBufferOutputStream(u uVar) {
        this(uVar, uVar.C());
    }

    private void b() {
        if (!com.facebook.common.references.a.s(this.f2857b)) {
            throw new InvalidStreamException();
        }
    }

    void c(int i) throws Throwable {
        b();
        p1.b.d.c.k.g(this.f2857b);
        if (i <= this.f2857b.l().b()) {
            return;
        }
        t tVar = this.a.get(i);
        p1.b.d.c.k.g(this.f2857b);
        this.f2857b.l().c(0, tVar, 0, this.c);
        this.f2857b.close();
        this.f2857b = com.facebook.common.references.a.z(tVar, this.a);
    }

    @Override // com.facebook.common.memory.i, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        com.facebook.common.references.a.g(this.f2857b);
        this.f2857b = null;
        this.c = -1;
        super.close();
    }

    @Override // com.facebook.common.memory.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public w a() {
        b();
        com.facebook.common.references.a<t> aVar = this.f2857b;
        p1.b.d.c.k.g(aVar);
        return new w(aVar, this.c);
    }

    @Override // com.facebook.common.memory.i
    public int size() {
        return this.c;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public MemoryPooledByteBufferOutputStream(u uVar, int i) {
        p1.b.d.c.k.b(Boolean.valueOf(i > 0));
        p1.b.d.c.k.g(uVar);
        u uVar2 = uVar;
        this.a = uVar2;
        this.c = 0;
        this.f2857b = com.facebook.common.references.a.z(uVar2.get(i), this.a);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws Throwable {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            b();
            c(this.c + i2);
            com.facebook.common.references.a<t> aVar = this.f2857b;
            p1.b.d.c.k.g(aVar);
            aVar.l().f(this.c, bArr, i, i2);
            this.c += i2;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
    }
}
