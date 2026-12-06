package com.google.android.play.core.assetpacks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class j0 extends FilterInputStream {
    private final w1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f4320b;
    private long c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4321e;

    j0(InputStream inputStream) {
        super(inputStream);
        this.a = new w1();
        this.f4320b = new byte[4096];
        this.d = false;
        this.f4321e = false;
    }

    private final boolean g(int i) throws IOException {
        int iL = l(this.f4320b, 0, i);
        if (iL != i) {
            int i2 = i - iL;
            if (l(this.f4320b, iL, i2) != i2) {
                this.a.a(this.f4320b, 0, iL);
                return false;
            }
        }
        this.a.a(this.f4320b, 0, i);
        return true;
    }

    private final int l(byte[] bArr, int i, int i2) throws IOException {
        return Math.max(0, super.read(bArr, i, i2));
    }

    final r2 a() throws IOException {
        byte[] bArr;
        if (this.c > 0) {
            do {
                bArr = this.f4320b;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.d || this.f4321e) {
            return new r2(null, -1L, -1, false, false, null);
        }
        if (!g(30)) {
            this.d = true;
            return this.a.b();
        }
        r2 r2VarB = this.a.b();
        if (r2VarB.h()) {
            this.f4321e = true;
            return r2VarB;
        }
        if (r2VarB.e() == 4294967295L) {
            throw new s0("Files bigger than 4GiB are not supported.");
        }
        int iC = this.a.c() - 30;
        long j = iC;
        int length = this.f4320b.length;
        if (j > length) {
            do {
                length += length;
            } while (length < j);
            this.f4320b = Arrays.copyOf(this.f4320b, length);
        }
        if (!g(iC)) {
            this.d = true;
            return this.a.b();
        }
        r2 r2VarB2 = this.a.b();
        this.c = r2VarB2.e();
        return r2VarB2;
    }

    final boolean b() {
        return this.d;
    }

    final boolean c() {
        return this.f4321e;
    }

    final long f() {
        return this.c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.c;
        if (j <= 0 || this.d) {
            return -1;
        }
        int iL = l(bArr, i, (int) Math.min(j, i2));
        this.c -= (long) iL;
        if (iL != 0) {
            return iL;
        }
        this.d = true;
        return 0;
    }
}
