package com.facebook.imagepipeline.memory;

import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: compiled from: MemoryPooledByteBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements PooledByteBuffer {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.facebook.common.references.a<t> f2880b;

    public w(com.facebook.common.references.a<t> aVar, int i) {
        p1.b.d.c.k.g(aVar);
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0 && i <= aVar.l().b()));
        this.f2880b = aVar.clone();
        this.a = i;
    }

    synchronized void a() {
        if (isClosed()) {
            throw new PooledByteBuffer.ClosedException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        com.facebook.common.references.a.g(this.f2880b);
        this.f2880b = null;
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized byte d(int i) {
        a();
        boolean z = true;
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0));
        if (i >= this.a) {
            z = false;
        }
        p1.b.d.c.k.b(Boolean.valueOf(z));
        return this.f2880b.l().d(i);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized boolean isClosed() {
        return !com.facebook.common.references.a.s(this.f2880b);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int k(int i, byte[] bArr, int i2, int i3) {
        a();
        p1.b.d.c.k.b(Boolean.valueOf(i + i3 <= this.a));
        return this.f2880b.l().k(i, bArr, i2, i3);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int size() {
        a();
        return this.a;
    }
}
