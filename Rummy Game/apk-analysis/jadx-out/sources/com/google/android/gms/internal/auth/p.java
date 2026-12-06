package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static final byte[] a;

    static {
        Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        a = bArr;
        ByteBuffer.wrap(bArr);
        byte[] bArr2 = a;
        int i = o.a;
        int length = bArr2.length;
        try {
            new n(bArr2, 0, 0, false, null).a(0);
        } catch (zzew e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    static int a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }
}
