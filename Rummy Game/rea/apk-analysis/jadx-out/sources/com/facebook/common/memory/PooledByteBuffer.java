package com.facebook.common.memory;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface PooledByteBuffer extends Closeable {

    public static class ClosedException extends RuntimeException {
        public ClosedException() {
            super("Invalid bytebuf. Already closed");
        }
    }

    byte d(int i);

    boolean isClosed();

    int k(int i, byte[] bArr, int i2, int i3);

    int size();
}
