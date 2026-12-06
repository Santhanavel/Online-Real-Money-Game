package com.facebook.react.modules.network;

import f2.a0;
import f2.q;
import java.io.IOException;
import java.io.OutputStream;
import okhttp3.e0;

/* JADX INFO: compiled from: ProgressRequestBody.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f3086b;
    private final h c;
    private long d = 0;

    public i(e0 e0Var, h hVar) {
        this.f3086b = e0Var;
        this.c = hVar;
    }

    private a0 j(f2.g gVar) {
        return q.g(new a(gVar.E0()));
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        if (this.d == 0) {
            this.d = this.f3086b.a();
        }
        return this.d;
    }

    @Override // okhttp3.e0
    public okhttp3.a0 b() {
        return this.f3086b.b();
    }

    @Override // okhttp3.e0
    public void h(f2.g gVar) throws IOException {
        f2.g gVarC = q.c(j(gVar));
        a();
        this.f3086b.h(gVarC);
        gVarC.flush();
    }

    /* JADX INFO: compiled from: ProgressRequestBody.java */
    class a extends b {
        a(OutputStream outputStream) {
            super(outputStream);
        }

        private void b() throws IOException {
            long jA = a();
            long jA2 = i.this.a();
            i.this.c.a(jA, jA2, jA == jA2);
        }

        @Override // com.facebook.react.modules.network.b, java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            super.write(bArr, i, i2);
            b();
        }

        @Override // com.facebook.react.modules.network.b, java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            super.write(i);
            b();
        }
    }
}
