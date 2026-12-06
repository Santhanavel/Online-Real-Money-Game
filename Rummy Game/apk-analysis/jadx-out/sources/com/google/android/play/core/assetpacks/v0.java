package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class v0 extends OutputStream {
    private final w1 a = new w1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4365b;
    private final l2 c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4366e;
    private FileOutputStream f;
    private r2 g;

    v0(File file, l2 l2Var) {
        this.f4365b = file;
        this.c = l2Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int iMin;
        while (i2 > 0) {
            if (this.d == 0 && this.f4366e == 0) {
                int iA = this.a.a(bArr, i, i2);
                if (iA == -1) {
                    return;
                }
                i += iA;
                i2 -= iA;
                r2 r2VarB = this.a.b();
                this.g = r2VarB;
                if (r2VarB.h()) {
                    this.d = 0L;
                    this.c.m(this.g.i(), this.g.i().length);
                    this.f4366e = this.g.i().length;
                } else if (!this.g.c() || this.g.b()) {
                    byte[] bArrI = this.g.i();
                    this.c.m(bArrI, bArrI.length);
                    this.d = this.g.e();
                } else {
                    this.c.g(this.g.i());
                    File file = new File(this.f4365b, this.g.d());
                    file.getParentFile().mkdirs();
                    this.d = this.g.e();
                    this.f = new FileOutputStream(file);
                }
            }
            if (!this.g.b()) {
                if (this.g.h()) {
                    this.c.i(this.f4366e, bArr, i, i2);
                    this.f4366e += (long) i2;
                    iMin = i2;
                } else if (this.g.c()) {
                    iMin = (int) Math.min(i2, this.d);
                    this.f.write(bArr, i, iMin);
                    long j = this.d - ((long) iMin);
                    this.d = j;
                    if (j == 0) {
                        this.f.close();
                    }
                } else {
                    iMin = (int) Math.min(i2, this.d);
                    int length = this.g.i().length;
                    this.c.i((((long) length) + this.g.e()) - this.d, bArr, i, iMin);
                    this.d -= (long) iMin;
                }
                i += iMin;
                i2 -= iMin;
            }
        }
    }
}
