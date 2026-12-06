package com.google.android.play.core.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends t0 {
    private final t0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4396b;
    private final long c;

    public u0(t0 t0Var, long j, long j2) {
        this.a = t0Var;
        long jF = f(j);
        this.f4396b = jF;
        this.c = f(jF + j2);
    }

    private final long f(long j) {
        if (j < 0) {
            return 0L;
        }
        return j > this.a.a() ? this.a.a() : j;
    }

    @Override // com.google.android.play.core.internal.t0
    public final long a() {
        return this.c - this.f4396b;
    }

    @Override // com.google.android.play.core.internal.t0
    protected final InputStream b(long j, long j2) throws IOException {
        long jF = f(this.f4396b);
        return this.a.b(jF, f(j2 + jF) - jF);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}
