package com.facebook.react.modules.network;

import f2.c0;
import f2.q;
import java.io.IOException;
import okhttp3.a0;
import okhttp3.g0;

/* JADX INFO: compiled from: ProgressResponseBody.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0 f3088b;
    private final h c;
    private f2.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3089e = 0;

    /* JADX INFO: compiled from: ProgressResponseBody.java */
    class a extends f2.l {
        a(c0 c0Var) {
            super(c0Var);
        }

        @Override // f2.l, f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            long jU0 = super.u0(fVar, j);
            j.this.f3089e += jU0 != -1 ? jU0 : 0L;
            j.this.c.a(j.this.f3089e, j.this.f3088b.f(), jU0 == -1);
            return jU0;
        }
    }

    public j(g0 g0Var, h hVar) {
        this.f3088b = g0Var;
        this.c = hVar;
    }

    private c0 z(c0 c0Var) {
        return new a(c0Var);
    }

    public long D() {
        return this.f3089e;
    }

    @Override // okhttp3.g0
    public long f() {
        return this.f3088b.f();
    }

    @Override // okhttp3.g0
    public a0 g() {
        return this.f3088b.g();
    }

    @Override // okhttp3.g0
    public f2.h m() {
        if (this.d == null) {
            this.d = q.d(z(this.f3088b.m()));
        }
        return this.d;
    }
}
