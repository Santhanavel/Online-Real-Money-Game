package com.facebook.react.common;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private long[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3013b = 0;

    private b(int i) {
        this.a = new long[i];
    }

    public static b b(int i) {
        return new b(i);
    }

    private void e() {
        int i = this.f3013b;
        if (i == this.a.length) {
            long[] jArr = new long[Math.max(i + 1, (int) (((double) i) * 1.8d))];
            System.arraycopy(this.a, 0, jArr, 0, this.f3013b);
            this.a = jArr;
        }
    }

    public void a(long j) {
        e();
        long[] jArr = this.a;
        int i = this.f3013b;
        this.f3013b = i + 1;
        jArr[i] = j;
    }

    public void c(int i) {
        int i2 = this.f3013b;
        if (i <= i2) {
            this.f3013b = i2 - i;
            return;
        }
        throw new IndexOutOfBoundsException("Trying to drop " + i + " items from array of length " + this.f3013b);
    }

    public long d(int i) {
        if (i < this.f3013b) {
            return this.a[i];
        }
        throw new IndexOutOfBoundsException("" + i + " >= " + this.f3013b);
    }

    public void f(int i, long j) {
        if (i < this.f3013b) {
            this.a[i] = j;
            return;
        }
        throw new IndexOutOfBoundsException("" + i + " >= " + this.f3013b);
    }

    public int g() {
        return this.f3013b;
    }
}
