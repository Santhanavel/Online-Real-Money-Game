package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public final class fi extends fj {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5489b;

    @Override // com.xiaomi.push.fj
    public int a() {
        return this.a;
    }

    @Override // com.xiaomi.push.fj
    public int a(byte[] bArr, int i, int i2) {
        int iB = b();
        if (i2 > iB) {
            i2 = iB;
        }
        if (i2 > 0) {
            System.arraycopy(this.f623a, this.a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.fj
    public void a(int i) {
        this.a += i;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.fj
    /* JADX INFO: renamed from: a */
    public void mo423a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.fj
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo424a() {
        return this.f623a;
    }

    @Override // com.xiaomi.push.fj
    public int b() {
        return this.f5489b - this.a;
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f623a = bArr;
        this.a = i;
        this.f5489b = i + i2;
    }
}
