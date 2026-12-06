package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeMemoryChunk implements t, Closeable {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2858b;
    private boolean c;

    static {
        com.facebook.soloader.n.a.d("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        p1.b.d.c.k.b(Boolean.valueOf(i > 0));
        this.f2858b = i;
        this.a = nativeAllocate(i);
        this.c = false;
    }

    private void m(int i, t tVar, int i2, int i3) {
        if (!(tVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.i(!tVar.isClosed());
        v.b(i, tVar.b(), i2, i3, this.f2858b);
        nativeMemcpy(tVar.l() + ((long) i2), this.a + ((long) i), i3);
    }

    @p1.b.d.c.d
    private static native long nativeAllocate(int i);

    @p1.b.d.c.d
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    @p1.b.d.c.d
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    @p1.b.d.c.d
    private static native void nativeFree(long j);

    @p1.b.d.c.d
    private static native void nativeMemcpy(long j, long j2, int i);

    @p1.b.d.c.d
    private static native byte nativeReadByte(long j);

    @Override // com.facebook.imagepipeline.memory.t
    public long a() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public int b() {
        return this.f2858b;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public void c(int i, t tVar, int i2, int i3) {
        p1.b.d.c.k.g(tVar);
        if (tVar.a() == a()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(tVar)) + " which share the same address " + Long.toHexString(this.a));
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
        if (!this.c) {
            this.c = true;
            nativeFree(this.a);
        }
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized byte d(int i) {
        boolean z = true;
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0));
        if (i >= this.f2858b) {
            z = false;
        }
        p1.b.d.c.k.b(Boolean.valueOf(z));
        return nativeReadByte(this.a + ((long) i));
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int f(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, this.f2858b);
        v.b(i, bArr.length, i2, iA, this.f2858b);
        nativeCopyFromByteArray(this.a + ((long) i), bArr, i2, iA);
        return iA;
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.facebook.imagepipeline.memory.t
    public ByteBuffer g() {
        return null;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized boolean isClosed() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int k(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, this.f2858b);
        v.b(i, bArr.length, i2, iA, this.f2858b);
        nativeCopyToByteArray(this.a + ((long) i), bArr, i2, iA);
        return iA;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long l() {
        return this.a;
    }

    public NativeMemoryChunk() {
        this.f2858b = 0;
        this.a = 0L;
        this.c = true;
    }
}
