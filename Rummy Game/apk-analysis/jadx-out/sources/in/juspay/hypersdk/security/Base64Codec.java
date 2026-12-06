package in.juspay.hypersdk.security;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class Base64Codec {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    static int computeEncodedLength(int i, boolean z) {
        if (i == 0) {
            return 0;
        }
        if (!z) {
            return (((i - 1) / 3) + 1) << 2;
        }
        int i2 = (i / 3) << 2;
        int i3 = i % 3;
        return i3 == 0 ? i2 : i2 + i3 + 1;
    }

    public static byte[] decode(String str) throws UnsupportedEncodingException {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        byte[] bArr = new byte[(length * 6) >> 3];
        int i = 0;
        int i2 = 0;
        while (i < bytes.length) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < 4 && i < length) {
                int i5 = i + 1;
                int iDecodeDigit = decodeDigit(bytes[i]);
                if (iDecodeDigit >= 0) {
                    i4 |= iDecodeDigit << (18 - (i3 * 6));
                    i3++;
                }
                i = i5;
            }
            if (i3 >= 2) {
                int i6 = i2 + 1;
                bArr[i2] = (byte) (i4 >> 16);
                if (i3 >= 3) {
                    i2 = i6 + 1;
                    bArr[i6] = (byte) (i4 >> 8);
                    if (i3 >= 4) {
                        bArr[i2] = (byte) i4;
                        i2++;
                    }
                } else {
                    i2 = i6;
                }
            }
        }
        return Arrays.copyOf(bArr, i2);
    }

    static int decodeDigit(byte b2) {
        int iTpGT = tpGT(b2, 64) & tpLT(b2, 91);
        int iTpGT2 = tpGT(b2, 96) & tpLT(b2, 123);
        int iTpGT3 = tpGT(b2, 47) & tpLT(b2, 58);
        int iTpEq = tpEq(b2, 45) | tpEq(b2, 43);
        int iTpEq2 = tpEq(b2, 47) | tpEq(b2, 95);
        return tpSelect(iTpGT3, (b2 - 48) + 52, 0) | tpSelect(iTpGT, (b2 - 65) + 0, 0) | tpSelect(iTpGT2, (b2 - 97) + 26, 0) | tpSelect(iTpEq, 62, 0) | tpSelect(iTpEq2, 63, 0) | tpSelect(iTpGT | iTpGT2 | iTpGT3 | iTpEq | iTpEq2, 0, -1);
    }

    static byte encodeDigitBase64(int i) {
        int iTpLT = tpLT(i, 26);
        int iTpGT = tpGT(i, 25) & tpLT(i, 52);
        return (byte) (tpSelect(tpGT(i, 51) & tpLT(i, 62), (i - 52) + 48, 0) | tpSelect(iTpLT, i + 0 + 65, 0) | tpSelect(iTpGT, (i - 26) + 97, 0) | tpSelect(tpEq(i, 62), 43, 0) | tpSelect(tpEq(i, 63), 47, 0));
    }

    static byte encodeDigitBase64URL(int i) {
        int iTpLT = tpLT(i, 26);
        int iTpGT = tpGT(i, 25) & tpLT(i, 52);
        return (byte) (tpSelect(tpGT(i, 51) & tpLT(i, 62), (i - 52) + 48, 0) | tpSelect(iTpLT, i + 0 + 65, 0) | tpSelect(iTpGT, (i - 26) + 97, 0) | tpSelect(tpEq(i, 62), 45, 0) | tpSelect(tpEq(i, 63), 95, 0));
    }

    public static String encodeToString(byte[] bArr, boolean z) {
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return "";
        }
        int i = (length / 3) * 3;
        int iComputeEncodedLength = computeEncodedLength(length, z);
        byte[] bArr2 = new byte[iComputeEncodedLength];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & 255) << 16) | ((bArr[i4] & 255) << 8);
            int i7 = i5 + 1;
            int i8 = i6 | (bArr[i5] & 255);
            int i9 = i3 + 1;
            int i10 = (i8 >>> 18) & 63;
            if (z) {
                bArr2[i3] = encodeDigitBase64URL(i10);
                int i11 = i9 + 1;
                bArr2[i9] = encodeDigitBase64URL((i8 >>> 12) & 63);
                int i12 = i11 + 1;
                bArr2[i11] = encodeDigitBase64URL((i8 >>> 6) & 63);
                i3 = i12 + 1;
                bArr2[i12] = encodeDigitBase64URL(i8 & 63);
            } else {
                bArr2[i3] = encodeDigitBase64(i10);
                int i13 = i9 + 1;
                bArr2[i9] = encodeDigitBase64((i8 >>> 12) & 63);
                int i14 = i13 + 1;
                bArr2[i13] = encodeDigitBase64((i8 >>> 6) & 63);
                i3 = i14 + 1;
                bArr2[i14] = encodeDigitBase64(i8 & 63);
            }
            i2 = i7;
        }
        int i15 = length - i;
        if (i15 > 0) {
            int i16 = ((bArr[i] & 255) << 10) | (i15 == 2 ? (bArr[length - 1] & 255) << 2 : 0);
            if (!z) {
                bArr2[iComputeEncodedLength - 4] = encodeDigitBase64(i16 >> 12);
                bArr2[iComputeEncodedLength - 3] = encodeDigitBase64((i16 >>> 6) & 63);
                bArr2[iComputeEncodedLength - 2] = i15 == 2 ? encodeDigitBase64(i16 & 63) : (byte) 61;
                bArr2[iComputeEncodedLength - 1] = 61;
            } else if (i15 == 2) {
                bArr2[iComputeEncodedLength - 3] = encodeDigitBase64URL(i16 >> 12);
                bArr2[iComputeEncodedLength - 2] = encodeDigitBase64URL((i16 >>> 6) & 63);
                bArr2[iComputeEncodedLength - 1] = encodeDigitBase64URL(i16 & 63);
            } else {
                bArr2[iComputeEncodedLength - 2] = encodeDigitBase64URL(i16 >> 12);
                bArr2[iComputeEncodedLength - 1] = encodeDigitBase64URL((i16 >>> 6) & 63);
            }
        }
        return new String(bArr2, "UTF-8");
    }

    static int tpEq(int i, int i2) {
        int i3 = i ^ i2;
        return ((~i3) & (i3 - 1)) >>> 63;
    }

    static int tpGT(int i, int i2) {
        return (int) ((((long) i2) - ((long) i)) >>> 63);
    }

    static int tpLT(int i, int i2) {
        return (int) ((((long) i) - ((long) i2)) >>> 63);
    }

    static int tpSelect(int i, int i2, int i3) {
        return ((i - 1) & (i3 ^ i2)) ^ i2;
    }
}
