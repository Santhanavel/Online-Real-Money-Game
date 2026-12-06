package com.facebook.common.memory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p1.b.d.c.k;

/* JADX INFO: compiled from: PooledByteStreams.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2681b;

    public j(a aVar) {
        this(aVar, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = this.f2681b.get(this.a);
        long j = 0;
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, this.a);
                if (i == -1) {
                    this.f2681b.a(bArr);
                    return j;
                }
                outputStream.write(bArr, 0, i);
                j += (long) i;
            } catch (Throwable th) {
                this.f2681b.a(bArr);
                throw th;
            }
        }
    }

    public j(a aVar, int i) {
        k.b(Boolean.valueOf(i > 0));
        this.a = i;
        this.f2681b = aVar;
    }
}
