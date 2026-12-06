package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class w1 {
    private byte[] a = new byte[4096];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4370b;
    private long c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4371e;
    private int f;
    private int g;
    private boolean h;
    private String i;

    public w1() {
        d();
    }

    private final int e(int i, byte[] bArr, int i2, int i3) {
        int i4 = this.f4370b;
        if (i4 >= i) {
            return 0;
        }
        int iMin = Math.min(i3, i - i4);
        System.arraycopy(bArr, i2, this.a, this.f4370b, iMin);
        int i5 = this.f4370b + iMin;
        this.f4370b = i5;
        if (i5 < i) {
            return -1;
        }
        return iMin;
    }

    public final int a(byte[] bArr, int i, int i2) {
        int iE = e(30, bArr, i, i2);
        if (iE == -1) {
            return -1;
        }
        if (this.c == -1) {
            long jB = u1.b(this.a, 0);
            this.c = jB;
            if (jB == 67324752) {
                this.h = false;
                this.d = u1.b(this.a, 18);
                this.g = u1.c(this.a, 8);
                this.f4371e = u1.c(this.a, 26);
                int iC = this.f4371e + 30 + u1.c(this.a, 28);
                this.f = iC;
                int length = this.a.length;
                if (length < iC) {
                    do {
                        length += length;
                    } while (length < iC);
                    this.a = Arrays.copyOf(this.a, length);
                }
            } else {
                this.h = true;
            }
        }
        int iE2 = e(this.f, bArr, i + iE, i2 - iE);
        if (iE2 == -1) {
            return -1;
        }
        int i3 = iE + iE2;
        if (!this.h && this.i == null) {
            this.i = new String(this.a, 30, this.f4371e);
        }
        return i3;
    }

    public final r2 b() {
        int i = this.f4370b;
        int i2 = this.f;
        if (i < i2) {
            return r2.a(this.i, this.d, this.g, true, Arrays.copyOf(this.a, i), this.h);
        }
        r2 r2VarA = r2.a(this.i, this.d, this.g, false, Arrays.copyOf(this.a, i2), this.h);
        d();
        return r2VarA;
    }

    public final int c() {
        return this.f;
    }

    public final void d() {
        this.f4370b = 0;
        this.f4371e = -1;
        this.c = -1L;
        this.h = false;
        this.f = 30;
        this.d = -1L;
        this.g = -1;
        this.i = null;
    }
}
