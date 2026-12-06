package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: FileLocker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Closeable {
    private final FileOutputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileLock f3227b;

    private g(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.a = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                this.a.close();
            }
            this.f3227b = fileLockLock;
        } catch (Throwable th) {
            this.a.close();
            throw th;
        }
    }

    public static g a(File file) throws IOException {
        return new g(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.f3227b != null) {
                this.f3227b.release();
            }
        } finally {
            this.a.close();
        }
    }
}
