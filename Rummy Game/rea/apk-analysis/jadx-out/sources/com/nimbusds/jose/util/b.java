package com.nimbusds.jose.util;

import java.util.Arrays;

/* JADX INFO: compiled from: Base64Codec.java */
/* JADX INFO: loaded from: classes2.dex */
final class b {
    private static final int[] c;
    private static final char[] a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f5092b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    private static final int[] d = new int[256];

    static {
        int[] iArr = new int[256];
        c = iArr;
        Arrays.fill(iArr, -1);
        int length = a.length;
        for (int i = 0; i < length; i++) {
            c[a[i]] = i;
        }
        c[61] = 0;
        Arrays.fill(d, -1);
        int length2 = f5092b.length;
        for (int i2 = 0; i2 < length2; i2++) {
            d[f5092b[i2]] = i2;
        }
        d[61] = 0;
    }

    public static int a(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (c[cCharAt] == -1 && d[cCharAt] == -1) {
                i++;
            }
        }
        return i;
    }

    public static byte[] b(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        String strC = c(str);
        int length = strC.length();
        int iA = length - a(strC);
        if (iA % 4 != 0) {
            return new byte[0];
        }
        int i = 0;
        while (length > 1) {
            length--;
            if (c[strC.charAt(length)] > 0) {
                break;
            }
            if (strC.charAt(length) == '=') {
                i++;
            }
        }
        int i2 = ((iA * 6) >> 3) - i;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < 4) {
                int i7 = i4 + 1;
                int i8 = c[strC.charAt(i4)];
                if (i8 >= 0) {
                    i6 |= i8 << (18 - (i5 * 6));
                } else {
                    i5--;
                }
                i5++;
                i4 = i7;
            }
            int i9 = i3 + 1;
            bArr[i3] = (byte) (i6 >> 16);
            if (i9 < i2) {
                i3 = i9 + 1;
                bArr[i9] = (byte) (i6 >> 8);
                if (i3 < i2) {
                    i9 = i3 + 1;
                    bArr[i3] = (byte) i6;
                }
            }
            i3 = i9;
        }
        return bArr;
    }

    public static String c(String str) {
        int length = str.length();
        int iA = (length - a(str)) % 4;
        int i = iA == 0 ? 0 : 4 - iA;
        char[] cArr = new char[length + i];
        str.getChars(0, length, cArr, 0);
        for (int i2 = 0; i2 < i; i2++) {
            cArr[length + i2] = '=';
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (cArr[i3] == '_') {
                cArr[i3] = '/';
            } else if (cArr[i3] == '-') {
                cArr[i3] = '+';
            }
        }
        return new String(cArr);
    }
}
