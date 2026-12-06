package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
final class h extends k {
    private final int d;

    h(byte[] bArr, int i, int i2) {
        super(bArr);
        l.i(0, i2, bArr.length);
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.auth.k, com.google.android.gms.internal.auth.l
    public final byte a(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.auth.k, com.google.android.gms.internal.auth.l
    final byte b(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.auth.k, com.google.android.gms.internal.auth.l
    public final int d() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.auth.k
    protected final int k() {
        return 0;
    }
}
