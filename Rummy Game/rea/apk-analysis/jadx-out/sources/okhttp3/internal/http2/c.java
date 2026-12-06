package okhttp3.internal.http2;

import kotlin.text.p;

/* JADX INFO: compiled from: Http2.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final String[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6635e = new c();
    public static final f2.i a = f2.i.f5612e.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6634b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static final String[] c = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            kotlin.u.d.l.d(binaryString, "Integer.toBinaryString(it)");
            strArr[i] = p.w(okhttp3.k0.c.q("%8s", binaryString), ' ', '0', false, 4, null);
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = c;
            strArr3[i3 | 8] = kotlin.u.d.l.l(strArr3[i3], "|PADDED");
        }
        String[] strArr4 = c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 < 1; i6++) {
                int i7 = iArr[i6];
                int i8 = i7 | i5;
                c[i8] = c[i7] + "|" + c[i5];
                c[i8 | 8] = c[i7] + "|" + c[i5] + "|PADDED";
            }
        }
        int length = c.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr5 = c;
            if (strArr5[i9] == null) {
                strArr5[i9] = d[i9];
            }
        }
    }

    private c() {
    }

    public final String a(int i, int i2) {
        String str;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i2 == 1 ? "ACK" : d[i2];
            }
            if (i != 7 && i != 8) {
                String[] strArr = c;
                if (i2 < strArr.length) {
                    str = strArr[i2];
                    kotlin.u.d.l.c(str);
                } else {
                    str = d[i2];
                }
                String str2 = str;
                if (i != 5 || (i2 & 4) == 0) {
                    return (i != 0 || (i2 & 32) == 0) ? str2 : p.x(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return p.x(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return d[i2];
    }

    public final String b(int i) {
        String[] strArr = f6634b;
        return i < strArr.length ? strArr[i] : okhttp3.k0.c.q("0x%02x", Integer.valueOf(i));
    }

    public final String c(boolean z, int i, int i2, int i3, int i4) {
        return okhttp3.k0.c.q("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), b(i3), a(i3, i4));
    }
}
