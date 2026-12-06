package kotlin.x;

import kotlin.u.d.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: classes3.dex */
public class i extends h {
    public static int b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long c(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int d(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long e(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int f(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static d g(int i, int i2) {
        return d.d.a(i, i2, -1);
    }

    public static d h(d dVar, int i) {
        l.e(dVar, "<this>");
        h.a(i > 0, Integer.valueOf(i));
        d.a aVar = d.d;
        int iA = dVar.a();
        int iB = dVar.b();
        if (dVar.d() <= 0) {
            i = -i;
        }
        return aVar.a(iA, iB, i);
    }

    public static f i(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? f.f5861e.a() : new f(i, i2 - 1);
    }
}
