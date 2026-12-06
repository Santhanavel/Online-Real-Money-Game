package com.fingerprintjs.android.fingerprint.j.b;

import in.juspay.hypersdk.core.Labels;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.text.d;
import kotlin.u.d.l;

/* JADX INFO: compiled from: MurMur3x64x128Hasher.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements a {
    private final long a = -8663945395140668459L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3254b = 5545529020109919103L;

    private final long b(long j) {
        long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
        long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
        return j3 ^ (j3 >>> 33);
    }

    private final long[] c(byte[] bArr, int i, long j) {
        long j2;
        long j3;
        byte b2;
        long j4;
        long j5;
        byte b3;
        long j6;
        long j7;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        long jE = j;
        long jF = jE;
        while (byteBufferWrap.remaining() >= 16) {
            long j8 = byteBufferWrap.getLong();
            long j9 = byteBufferWrap.getLong();
            long j10 = 5;
            jE = ((Long.rotateLeft(jE ^ e(j8), 27) + jF) * j10) + ((long) 1390208809);
            jF = ((Long.rotateLeft(jF ^ f(j9), 31) + jE) * j10) + ((long) 944331445);
        }
        byteBufferWrap.compact();
        byteBufferWrap.flip();
        if (byteBufferWrap.remaining() > 0) {
            long j11 = 0;
            switch (byteBufferWrap.remaining()) {
                case 1:
                    j2 = ((long) byteBufferWrap.get(0)) & 255;
                    j4 = j2 ^ 0;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 2:
                    j3 = ((((long) byteBufferWrap.get(1)) & 255) << 8) ^ 0;
                    b2 = byteBufferWrap.get(0);
                    j4 = j3 ^ (((long) b2) & 255);
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 3:
                    j3 = (((((long) byteBufferWrap.get(2)) & 255) << 16) ^ 0) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j4 = j3 ^ (((long) b2) & 255);
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 4:
                    j5 = ((((((long) byteBufferWrap.get(3)) & 255) << 24) ^ 0) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j4 = (((long) b3) & 255) ^ j5;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 5:
                    j5 = (((((((long) byteBufferWrap.get(4)) & 255) << 32) ^ 0) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j4 = (((long) b3) & 255) ^ j5;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 6:
                    j5 = ((((((((long) byteBufferWrap.get(5)) & 255) << 40) ^ 0) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j4 = (((long) b3) & 255) ^ j5;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 7:
                    j5 = (((((((((long) byteBufferWrap.get(6)) & 255) << 48) ^ 0) ^ ((((long) byteBufferWrap.get(5)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j4 = (((long) b3) & 255) ^ j5;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 8:
                    j2 = byteBufferWrap.getLong();
                    j4 = j2 ^ 0;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 9:
                    j6 = (((long) byteBufferWrap.get(8)) & 255) ^ 0;
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 10:
                    j6 = (((((long) byteBufferWrap.get(9)) & 255) << 8) ^ 0) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 11:
                    j6 = ((((((long) byteBufferWrap.get(10)) & 255) << 16) ^ 0) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 12:
                    j6 = (((((((long) byteBufferWrap.get(11)) & 255) << 24) ^ 0) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 13:
                    j6 = ((((((((long) byteBufferWrap.get(12)) & 255) << 32) ^ 0) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 14:
                    j6 = (((((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ 0) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                case 15:
                    j6 = ((((((((((long) byteBufferWrap.get(14)) & 255) << 48) ^ 0) ^ ((((long) byteBufferWrap.get(13)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j7 = byteBufferWrap.getLong();
                    j4 = j7 ^ 0;
                    j11 = j6;
                    jE ^= e(j4);
                    jF ^= f(j11);
                    break;
                default:
                    throw new AssertionError("Code should not reach here!");
            }
        }
        long j12 = i;
        long j13 = jF ^ j12;
        long j14 = (jE ^ j12) + j13;
        long j15 = j13 + j14;
        long jB = b(j14);
        long jB2 = b(j15);
        long j16 = jB + jB2;
        return new long[]{j16, jB2 + j16};
    }

    static /* synthetic */ long[] d(b bVar, byte[] bArr, int i, long j, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = 0;
        }
        return bVar.c(bArr, i, j);
    }

    private final long e(long j) {
        return Long.rotateLeft(j * this.a, 31) * this.f3254b;
    }

    private final long f(long j) {
        return Long.rotateLeft(j * this.f3254b, 33) * this.a;
    }

    @Override // com.fingerprintjs.android.fingerprint.j.b.a
    public String a(String str) {
        l.e(str, Labels.Device.DATA);
        byte[] bytes = str.getBytes(d.c);
        l.d(bytes, "(this as java.lang.String).getBytes(charset)");
        long[] jArrD = d(this, bytes, str.length(), 0L, 4, null);
        StringBuilder sb = new StringBuilder();
        for (long j : jArrD) {
            sb.append(Long.toHexString(j));
        }
        String string = sb.toString();
        l.d(string, "hashSb.toString()");
        return string;
    }
}
