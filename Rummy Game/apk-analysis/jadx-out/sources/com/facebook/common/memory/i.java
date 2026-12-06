package com.facebook.common.memory;

import java.io.IOException;
import java.io.OutputStream;
import p1.b.d.c.p;

/* JADX INFO: compiled from: PooledByteBufferOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends OutputStream {
    public abstract PooledByteBuffer a();

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            super.close();
        } catch (IOException e2) {
            p.a(e2);
            throw null;
        }
    }

    public abstract int size();
}
