package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BufferMemoryChunk.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements t, Closeable {
    private ByteBuffer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2875b;
    private final long c = System.identityHashCode(this);

    public i(int i) {
        this.a = ByteBuffer.allocateDirect(i);
        this.f2875b = i;
    }

    private void m(int i, t tVar, int i2, int i3) {
        if (!(tVar instanceof i)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.i(!tVar.isClosed());
        v.b(i, tVar.b(), i2, i3, this.f2875b);
        this.a.position(i);
        tVar.g().position(i2);
        byte[] bArr = new byte[i3];
        this.a.get(bArr, 0, i3);
        tVar.g().put(bArr, 0, i3);
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long a() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public int b() {
        return this.f2875b;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public void c(int i, t tVar, int i2, int i3) {
        p1.b.d.c.k.g(tVar);
        if (tVar.a() == a()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(a()) + " to BufferMemoryChunk " + Long.toHexString(tVar.a()) + " which are the same ");
            p1.b.d.c.k.b(Boolean.FALSE);
        }
        if (tVar.a() < a()) {
            synchronized (tVar) {
                synchronized (this) {
                    m(i, tVar, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (tVar) {
                    m(i, tVar, i2, i3);
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.memory.t, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a = null;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized byte d(int i) {
        boolean z = true;
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0));
        if (i >= this.f2875b) {
            z = false;
        }
        p1.b.d.c.k.b(Boolean.valueOf(z));
        return this.a.get(i);
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int f(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, this.f2875b);
        v.b(i, bArr.length, i2, iA, this.f2875b);
        this.a.position(i);
        this.a.put(bArr, i2, iA);
        return iA;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized ByteBuffer g() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized boolean isClosed() {
        return this.a == null;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int k(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, this.f2875b);
        v.b(i, bArr.length, i2, iA, this.f2875b);
        this.a.position(i);
        this.a.get(bArr, i2, iA);
        return iA;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long l() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
