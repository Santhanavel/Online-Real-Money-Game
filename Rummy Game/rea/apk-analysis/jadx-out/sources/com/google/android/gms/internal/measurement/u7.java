package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
class u7 extends t7 {
    protected final byte[] c;

    u7(byte[] bArr) {
        if (bArr == null) {
            throw null;
        }
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.w7
    public byte a(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.measurement.w7
    byte b(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.measurement.w7
    public int d() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.measurement.w7
    protected final int e(int i, int i2, int i3) {
        return b9.d(i, this.c, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.w7
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w7) || d() != ((w7) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof u7)) {
            return obj.equals(this);
        }
        u7 u7Var = (u7) obj;
        int iO = o();
        int iO2 = u7Var.o();
        if (iO != 0 && iO2 != 0 && iO != iO2) {
            return false;
        }
        int iD = d();
        if (iD > u7Var.d()) {
            throw new IllegalArgumentException("Length too large: " + iD + d());
        }
        if (iD > u7Var.d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iD + ", " + u7Var.d());
        }
        if (!(u7Var instanceof u7)) {
            return u7Var.h(0, iD).equals(h(0, iD));
        }
        byte[] bArr = this.c;
        byte[] bArr2 = u7Var.c;
        u7Var.u();
        int i = 0;
        int i2 = 0;
        while (i < iD) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.w7
    public final w7 h(int i, int i2) {
        int iN = w7.n(0, i2, d());
        return iN == 0 ? w7.f3795b : new r7(this.c, 0, iN);
    }

    @Override // com.google.android.gms.internal.measurement.w7
    protected final String i(Charset charset) {
        return new String(this.c, 0, d(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.w7
    final void j(o7 o7Var) throws IOException {
        ((b8) o7Var).E(this.c, 0, d());
    }

    @Override // com.google.android.gms.internal.measurement.w7
    public final boolean k() {
        return pb.f(this.c, 0, d());
    }

    protected int u() {
        return 0;
    }
}
