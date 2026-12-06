package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5636b;

    public d() {
        this.a = new byte[64];
    }

    public d(int i) {
        this.a = new byte[i];
    }

    private void b(int i) {
        int length = this.a.length * 2;
        int i2 = this.f5636b + i;
        if (length <= i2) {
            length = i2;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(this.a, 0, bArr, 0, this.f5636b);
        this.a = bArr;
    }

    d a(int i, int i2) {
        int i3 = this.f5636b;
        if (i3 + 2 > this.a.length) {
            b(2);
        }
        byte[] bArr = this.a;
        int i4 = i3 + 1;
        bArr[i3] = (byte) i;
        bArr[i4] = (byte) i2;
        this.f5636b = i4 + 1;
        return this;
    }

    d c(int i, int i2) {
        int i3 = this.f5636b;
        if (i3 + 3 > this.a.length) {
            b(3);
        }
        byte[] bArr = this.a;
        int i4 = i3 + 1;
        bArr[i3] = (byte) i;
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i2 >>> 8);
        bArr[i5] = (byte) i2;
        this.f5636b = i5 + 1;
        return this;
    }

    d d(String str, int i, int i2) {
        int i3;
        int length = str.length();
        int i4 = i;
        int i5 = i4;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                i5 = cCharAt > 2047 ? i5 + 3 : i5 + 2;
            } else {
                i5++;
            }
            i4++;
        }
        if (i5 > i2) {
            throw new IllegalArgumentException();
        }
        int i6 = (this.f5636b - i) - 2;
        if (i6 >= 0) {
            byte[] bArr = this.a;
            bArr[i6] = (byte) (i5 >>> 8);
            bArr[i6 + 1] = (byte) i5;
        }
        if ((this.f5636b + i5) - i > this.a.length) {
            b(i5 - i);
        }
        int i7 = this.f5636b;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 1 || cCharAt2 > 127) {
                byte[] bArr2 = this.a;
                int i8 = i7 + 1;
                if (cCharAt2 > 2047) {
                    bArr2[i7] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i9 = i8 + 1;
                    bArr2[i8] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i3 = i9 + 1;
                    bArr2[i9] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    bArr2[i7] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                    i7 = i8 + 1;
                    bArr2[i8] = (byte) ((cCharAt2 & '?') | 128);
                }
                i++;
            } else {
                i3 = i7 + 1;
                this.a[i7] = (byte) cCharAt2;
            }
            i7 = i3;
            i++;
        }
        this.f5636b = i7;
        return this;
    }

    public d e(int i) {
        int i2 = this.f5636b;
        int i3 = i2 + 1;
        if (i3 > this.a.length) {
            b(1);
        }
        this.a[i2] = (byte) i;
        this.f5636b = i3;
        return this;
    }

    public d f(byte[] bArr, int i, int i2) {
        if (this.f5636b + i2 > this.a.length) {
            b(i2);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i, this.a, this.f5636b, i2);
        }
        this.f5636b += i2;
        return this;
    }

    public d g(int i) {
        int i2 = this.f5636b;
        if (i2 + 4 > this.a.length) {
            b(4);
        }
        byte[] bArr = this.a;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 24);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i >>> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i >>> 8);
        bArr[i5] = (byte) i;
        this.f5636b = i5 + 1;
        return this;
    }

    public d h(long j) {
        int i = this.f5636b;
        if (i + 8 > this.a.length) {
            b(8);
        }
        byte[] bArr = this.a;
        int i2 = (int) (j >>> 32);
        int i3 = i + 1;
        bArr[i] = (byte) (i2 >>> 24);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i2 >>> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i2 >>> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) i2;
        int i7 = (int) j;
        int i8 = i6 + 1;
        bArr[i6] = (byte) (i7 >>> 24);
        int i9 = i8 + 1;
        bArr[i8] = (byte) (i7 >>> 16);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i7 >>> 8);
        bArr[i10] = (byte) i7;
        this.f5636b = i10 + 1;
        return this;
    }

    public d i(int i) {
        int i2 = this.f5636b;
        if (i2 + 2 > this.a.length) {
            b(2);
        }
        byte[] bArr = this.a;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i3] = (byte) i;
        this.f5636b = i3 + 1;
        return this;
    }

    public d j(String str) {
        int length = str.length();
        if (length > 65535) {
            throw new IllegalArgumentException();
        }
        int i = this.f5636b;
        if (i + 2 + length > this.a.length) {
            b(length + 2);
        }
        byte[] bArr = this.a;
        int i2 = i + 1;
        bArr[i] = (byte) (length >>> 8);
        int i3 = i2 + 1;
        bArr[i2] = (byte) length;
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                this.f5636b = i3;
                d(str, i4, 65535);
                return this;
            }
            bArr[i3] = (byte) cCharAt;
            i4++;
            i3++;
        }
        this.f5636b = i3;
        return this;
    }
}
