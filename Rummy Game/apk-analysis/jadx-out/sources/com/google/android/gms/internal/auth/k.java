package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
class k extends j {
    protected final byte[] c;

    k(byte[] bArr) {
        if (bArr == null) {
            throw null;
        }
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.auth.l
    public byte a(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.auth.l
    byte b(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.auth.l
    public int d() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.auth.l
    protected final int e(int i, int i2, int i3) {
        return p.a(i, this.c, 0, i3);
    }

    @Override // com.google.android.gms.internal.auth.l
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l) || d() != ((l) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof k)) {
            return obj.equals(this);
        }
        k kVar = (k) obj;
        int iJ = j();
        int iJ2 = kVar.j();
        if (iJ != 0 && iJ2 != 0 && iJ != iJ2) {
            return false;
        }
        int iD = d();
        if (iD > kVar.d()) {
            int iD2 = d();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iD);
            sb.append(iD2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iD > kVar.d()) {
            int iD3 = kVar.d();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iD);
            sb2.append(", ");
            sb2.append(iD3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(kVar instanceof k)) {
            return kVar.h(0, iD).equals(h(0, iD));
        }
        byte[] bArr = this.c;
        byte[] bArr2 = kVar.c;
        kVar.k();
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

    @Override // com.google.android.gms.internal.auth.l
    public final l h(int i, int i2) {
        int i3 = l.i(0, i2, d());
        return i3 == 0 ? l.f3643b : new h(this.c, 0, i3);
    }

    protected int k() {
        return 0;
    }
}
