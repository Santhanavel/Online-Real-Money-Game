package okhttp3.k0.m;

import kotlin.u.d.l;

/* JADX INFO: compiled from: WebSocketProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    public final String a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): " + i;
        }
        if ((1004 > i || 1006 < i) && (1015 > i || 2999 < i)) {
            return null;
        }
        return "Code " + i + " is reserved and may not be used.";
    }

    public final void b(f2.f.a aVar, byte[] bArr) {
        l.e(aVar, "cursor");
        l.e(bArr, "key");
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = aVar.f5611e;
            int i2 = aVar.f;
            int i3 = aVar.g;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
        } while (aVar.a() != -1);
    }

    public final void c(int i) {
        String strA = a(i);
        if (strA == null) {
            return;
        }
        l.c(strA);
        throw new IllegalArgumentException(strA.toString());
    }
}
