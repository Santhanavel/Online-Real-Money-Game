package f2;

/* JADX INFO: compiled from: -Util.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        kotlin.u.d.l.e(bArr, "a");
        kotlin.u.d.l.e(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final int c(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static final short d(short s) {
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    public static final String e(byte b2) {
        return new String(new char[]{f2.e0.b.h()[(b2 >> 4) & 15], f2.e0.b.h()[b2 & 15]});
    }

    public static final String f(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {f2.e0.b.h()[(i >> 28) & 15], f2.e0.b.h()[(i >> 24) & 15], f2.e0.b.h()[(i >> 20) & 15], f2.e0.b.h()[(i >> 16) & 15], f2.e0.b.h()[(i >> 12) & 15], f2.e0.b.h()[(i >> 8) & 15], f2.e0.b.h()[(i >> 4) & 15], f2.e0.b.h()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return new String(cArr, i2, 8 - i2);
    }
}
