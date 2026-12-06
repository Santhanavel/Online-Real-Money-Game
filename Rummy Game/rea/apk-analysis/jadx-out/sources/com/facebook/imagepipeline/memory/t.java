package com.facebook.imagepipeline.memory;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MemoryChunk.java */
/* JADX INFO: loaded from: classes.dex */
public interface t {
    long a();

    int b();

    void c(int i, t tVar, int i2, int i3);

    void close();

    byte d(int i);

    int f(int i, byte[] bArr, int i2, int i3);

    ByteBuffer g();

    boolean isClosed();

    int k(int i, byte[] bArr, int i2, int i3);

    long l() throws UnsupportedOperationException;
}
