package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r7 extends u7 {
    private final int d;

    r7(byte[] bArr, int i, int i2) {
        super(bArr);
        w7.n(0, i2, bArr.length);
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.measurement.u7, com.google.android.gms.internal.measurement.w7
    public final byte a(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.measurement.u7, com.google.android.gms.internal.measurement.w7
    final byte b(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.measurement.u7, com.google.android.gms.internal.measurement.w7
    public final int d() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.measurement.u7
    protected final int u() {
        return 0;
    }
}
