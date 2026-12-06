package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AshmemMemoryChunk.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(27)
public class a implements t, Closeable {
    private SharedMemory a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f2859b;
    private final long c;

    public a(int i) {
        p1.b.d.c.k.b(Boolean.valueOf(i > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i);
            this.a = sharedMemoryCreate;
            this.f2859b = sharedMemoryCreate.mapReadWrite();
            this.c = System.identityHashCode(this);
        } catch (ErrnoException e2) {
            throw new RuntimeException("Fail to create AshmemMemory", e2);
        }
    }

    private void m(int i, t tVar, int i2, int i3) {
        if (!(tVar instanceof a)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.i(!tVar.isClosed());
        v.b(i, tVar.b(), i2, i3, b());
        this.f2859b.position(i);
        tVar.g().position(i2);
        byte[] bArr = new byte[i3];
        this.f2859b.get(bArr, 0, i3);
        tVar.g().put(bArr, 0, i3);
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long a() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public int b() {
        p1.b.d.c.k.i(!isClosed());
        return this.a.getSize();
    }

    @Override // com.facebook.imagepipeline.memory.t
    public void c(int i, t tVar, int i2, int i3) {
        p1.b.d.c.k.g(tVar);
        if (tVar.a() == a()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(a()) + " to AshmemMemoryChunk " + Long.toHexString(tVar.a()) + " which are the same ");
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
        if (!isClosed()) {
            SharedMemory.unmap(this.f2859b);
            this.a.close();
            this.f2859b = null;
            this.a = null;
        }
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized byte d(int i) {
        boolean z = true;
        p1.b.d.c.k.i(!isClosed());
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0));
        if (i >= b()) {
            z = false;
        }
        p1.b.d.c.k.b(Boolean.valueOf(z));
        return this.f2859b.get(i);
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int f(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, b());
        v.b(i, bArr.length, i2, iA, b());
        this.f2859b.position(i);
        this.f2859b.put(bArr, i2, iA);
        return iA;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public ByteBuffer g() {
        return this.f2859b;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized boolean isClosed() {
        return this.f2859b == null || this.a == null;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int k(int i, byte[] bArr, int i2, int i3) {
        int iA;
        p1.b.d.c.k.g(bArr);
        p1.b.d.c.k.i(!isClosed());
        iA = v.a(i, i3, b());
        v.b(i, bArr.length, i2, iA, b());
        this.f2859b.position(i);
        this.f2859b.get(bArr, i2, iA);
        return iA;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long l() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }
}
