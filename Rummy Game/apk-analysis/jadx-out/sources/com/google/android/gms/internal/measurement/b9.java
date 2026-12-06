package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b9 {
    static final Charset a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3669b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f3669b = bArr;
        ByteBuffer.wrap(bArr);
        byte[] bArr2 = f3669b;
        int i = a8.a;
        int length = bArr2.length;
        try {
            new y7(bArr2, 0, 0, false, null).c(0);
        } catch (zzkm e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int a(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iD = d(length, bArr, 0, length);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public static int c(long j) {
        return (int) (j ^ (j >>> 32));
    }

    static int d(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static Object e(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw null;
    }

    static Object f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    static Object g(Object obj, Object obj2) {
        w9 w9VarE = ((x9) obj).e();
        w9VarE.w((x9) obj2);
        return w9VarE.y0();
    }

    public static String h(byte[] bArr) {
        return new String(bArr, a);
    }

    public static boolean i(byte[] bArr) {
        return pb.e(bArr);
    }
}
