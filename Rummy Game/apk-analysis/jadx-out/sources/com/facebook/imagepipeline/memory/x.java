package com.facebook.imagepipeline.memory;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MemoryPooledByteBufferFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements com.facebook.common.memory.g {
    private final com.facebook.common.memory.j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f2881b;

    public x(u uVar, com.facebook.common.memory.j jVar) {
        this.f2881b = uVar;
        this.a = jVar;
    }

    w f(InputStream inputStream, MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream) throws IOException {
        this.a.a(inputStream, memoryPooledByteBufferOutputStream);
        return memoryPooledByteBufferOutputStream.a();
    }

    @Override // com.facebook.common.memory.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public w c(InputStream inputStream) throws Throwable {
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f2881b);
        try {
            return f(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // com.facebook.common.memory.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public w d(InputStream inputStream, int i) throws Throwable {
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f2881b, i);
        try {
            return f(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // com.facebook.common.memory.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public w b(byte[] bArr) throws Throwable {
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f2881b, bArr.length);
        try {
            try {
                memoryPooledByteBufferOutputStream.write(bArr, 0, bArr.length);
                w wVarA = memoryPooledByteBufferOutputStream.a();
                memoryPooledByteBufferOutputStream.close();
                return wVarA;
            } catch (IOException e2) {
                p1.b.d.c.p.a(e2);
                throw null;
            }
        } catch (Throwable th) {
            memoryPooledByteBufferOutputStream.close();
            throw th;
        }
    }

    @Override // com.facebook.common.memory.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MemoryPooledByteBufferOutputStream a() {
        return new MemoryPooledByteBufferOutputStream(this.f2881b);
    }

    @Override // com.facebook.common.memory.g
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public MemoryPooledByteBufferOutputStream e(int i) {
        return new MemoryPooledByteBufferOutputStream(this.f2881b, i);
    }
}
