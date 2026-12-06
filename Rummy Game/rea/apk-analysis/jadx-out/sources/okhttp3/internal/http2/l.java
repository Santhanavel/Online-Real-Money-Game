package okhttp3.internal.http2;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f6671b = new int[10];

    public final int a(int i) {
        return this.f6671b[i];
    }

    public final int b() {
        if ((this.a & 2) != 0) {
            return this.f6671b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.a & 128) != 0) {
            return this.f6671b[7];
        }
        return 65535;
    }

    public final int d() {
        if ((this.a & 16) != 0) {
            return this.f6671b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int e(int i) {
        return (this.a & 32) != 0 ? this.f6671b[5] : i;
    }

    public final boolean f(int i) {
        return ((1 << i) & this.a) != 0;
    }

    public final void g(l lVar) {
        kotlin.u.d.l.e(lVar, "other");
        for (int i = 0; i < 10; i++) {
            if (lVar.f(i)) {
                h(i, lVar.a(i));
            }
        }
    }

    public final l h(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f6671b;
            if (i < iArr.length) {
                this.a = (1 << i) | this.a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.a);
    }
}
