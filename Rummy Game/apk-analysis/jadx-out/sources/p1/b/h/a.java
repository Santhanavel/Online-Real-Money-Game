package p1.b.h;

import p1.b.d.c.i;
import p1.b.d.c.k;

/* JADX INFO: compiled from: DefaultImageFormatChecker.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c.a {
    private static final byte[] c;
    private static final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f6937e;
    private static final int f;
    private static final byte[] g = e.a("GIF87a");
    private static final byte[] h = e.a("GIF89a");
    private static final byte[] i;
    private static final int j;
    private static final byte[] k;
    private static final int l;
    private static final byte[] m;
    private static final byte[][] n;
    private static final byte[] o;
    private static final byte[] p;
    private static final int q;
    final int a = i.a(21, 20, d, f, 6, j, l, 12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6938b = false;

    static {
        byte[] bArr = {-1, -40, -1};
        c = bArr;
        d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f6937e = bArr2;
        f = bArr2.length;
        byte[] bArrA = e.a("BM");
        i = bArrA;
        j = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        k = bArr3;
        l = bArr3.length;
        m = e.a("ftyp");
        n = new byte[][]{e.a("heic"), e.a("heix"), e.a("hevc"), e.a("hevx"), e.a("mif1"), e.a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        o = bArr4;
        p = new byte[]{77, 77, 0, 42};
        q = bArr4.length;
    }

    private static c c(byte[] bArr, int i2) {
        k.b(Boolean.valueOf(p1.b.d.g.c.h(bArr, 0, i2)));
        if (p1.b.d.g.c.g(bArr, 0)) {
            return b.f;
        }
        if (p1.b.d.g.c.f(bArr, 0)) {
            return b.g;
        }
        if (!p1.b.d.g.c.c(bArr, 0, i2)) {
            return c.f6941b;
        }
        if (p1.b.d.g.c.b(bArr, 0)) {
            return b.j;
        }
        return p1.b.d.g.c.d(bArr, 0) ? b.i : b.h;
    }

    private static boolean d(byte[] bArr, int i2) {
        byte[] bArr2 = i;
        if (i2 < bArr2.length) {
            return false;
        }
        return e.c(bArr, bArr2);
    }

    private static boolean e(byte[] bArr, int i2) {
        return i2 >= q && (e.c(bArr, o) || e.c(bArr, p));
    }

    private static boolean f(byte[] bArr, int i2) {
        if (i2 < 6) {
            return false;
        }
        return e.c(bArr, g) || e.c(bArr, h);
    }

    private static boolean g(byte[] bArr, int i2) {
        if (i2 < 12 || bArr[3] < 8 || !e.b(bArr, m, 4)) {
            return false;
        }
        for (byte[] bArr2 : n) {
            if (e.b(bArr, bArr2, 8)) {
                return true;
            }
        }
        return false;
    }

    private static boolean h(byte[] bArr, int i2) {
        byte[] bArr2 = k;
        if (i2 < bArr2.length) {
            return false;
        }
        return e.c(bArr, bArr2);
    }

    private static boolean i(byte[] bArr, int i2) {
        byte[] bArr2 = c;
        return i2 >= bArr2.length && e.c(bArr, bArr2);
    }

    private static boolean j(byte[] bArr, int i2) {
        byte[] bArr2 = f6937e;
        return i2 >= bArr2.length && e.c(bArr, bArr2);
    }

    @Override // p1.b.h.c.a
    public int a() {
        return this.a;
    }

    @Override // p1.b.h.c.a
    public final c b(byte[] bArr, int i2) {
        k.g(bArr);
        if (!this.f6938b && p1.b.d.g.c.h(bArr, 0, i2)) {
            return c(bArr, i2);
        }
        if (i(bArr, i2)) {
            return b.a;
        }
        if (j(bArr, i2)) {
            return b.f6939b;
        }
        if (this.f6938b && p1.b.d.g.c.h(bArr, 0, i2)) {
            return c(bArr, i2);
        }
        if (f(bArr, i2)) {
            return b.c;
        }
        if (d(bArr, i2)) {
            return b.d;
        }
        if (h(bArr, i2)) {
            return b.f6940e;
        }
        if (g(bArr, i2)) {
            return b.k;
        }
        return e(bArr, i2) ? b.l : c.f6941b;
    }
}
