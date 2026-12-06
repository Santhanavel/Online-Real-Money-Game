package com.facebook.soloader;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public final class MinElf {

    public enum ISA {
        NOT_SO("not_so"),
        X86("x86"),
        ARM("armeabi-v7a"),
        X86_64("x86_64"),
        AARCH64("arm64-v8a"),
        OTHERS("others");

        private final String value;

        ISA(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    private static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }

    public static String[] a(File file) throws IOException {
        int i = 0;
        while (true) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String[] strArrB = b(fileInputStream.getChannel());
                fileInputStream.close();
                return strArrB;
            } catch (ClosedByInterruptException e2) {
                i++;
                if (i > 3) {
                    throw e2;
                }
                try {
                    Thread.interrupted();
                    Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e2);
                    fileInputStream.close();
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
        }
    }

    public static String[] b(FileChannel fileChannel) throws IOException {
        long jC;
        long j;
        long jF;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jF2 = f(fileChannel, byteBufferAllocate, 0L);
        if (jF2 != 1179403647) {
            throw new a("file is not ELF: 0x" + Long.toHexString(jF2));
        }
        boolean z = g(fileChannel, byteBufferAllocate, 4L) == 1;
        if (g(fileChannel, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jF3 = z ? f(fileChannel, byteBufferAllocate, 28L) : c(fileChannel, byteBufferAllocate, 32L);
        long jE = z ? e(fileChannel, byteBufferAllocate, 44L) : e(fileChannel, byteBufferAllocate, 56L);
        int iE = e(fileChannel, byteBufferAllocate, z ? 42L : 54L);
        if (jE == 65535) {
            long jF4 = z ? f(fileChannel, byteBufferAllocate, 32L) : c(fileChannel, byteBufferAllocate, 40L);
            jE = z ? f(fileChannel, byteBufferAllocate, jF4 + 28) : f(fileChannel, byteBufferAllocate, jF4 + 44);
        }
        long j2 = jF3;
        long j3 = 0;
        while (true) {
            if (j3 >= jE) {
                jC = 0;
                break;
            }
            if ((z ? f(fileChannel, byteBufferAllocate, j2 + 0) : f(fileChannel, byteBufferAllocate, j2 + 0)) == 2) {
                if (!z) {
                    jC = c(fileChannel, byteBufferAllocate, j2 + 8);
                    break;
                }
                jC = f(fileChannel, byteBufferAllocate, j2 + 4);
                break;
            }
            j2 += (long) iE;
            j3++;
        }
        long j4 = 0;
        if (jC == 0) {
            throw new a("ELF file does not contain dynamic linking information");
        }
        long j5 = jC;
        long jF5 = 0;
        int i = 0;
        while (true) {
            boolean z2 = z;
            long jF6 = z ? f(fileChannel, byteBufferAllocate, j5 + j4) : c(fileChannel, byteBufferAllocate, j5 + j4);
            if (jF6 == 1) {
                j = jC;
                if (i == Integer.MAX_VALUE) {
                    throw new a("malformed DT_NEEDED section");
                }
                i++;
            } else {
                j = jC;
                if (jF6 == 5) {
                    jF5 = z2 ? f(fileChannel, byteBufferAllocate, j5 + 4) : c(fileChannel, byteBufferAllocate, j5 + 8);
                }
            }
            long j6 = 16;
            j5 += z2 ? 8L : 16L;
            j4 = 0;
            if (jF6 != 0) {
                z = z2;
                jC = j;
            } else {
                if (jF5 == 0) {
                    throw new a("Dynamic section string-table not found");
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= jE) {
                        jF = 0;
                        break;
                    }
                    if ((z2 ? f(fileChannel, byteBufferAllocate, jF3 + j4) : f(fileChannel, byteBufferAllocate, jF3 + j4)) == 1) {
                        long jF7 = z2 ? f(fileChannel, byteBufferAllocate, jF3 + 8) : c(fileChannel, byteBufferAllocate, jF3 + j6);
                        long jF8 = z2 ? f(fileChannel, byteBufferAllocate, jF3 + 20) : c(fileChannel, byteBufferAllocate, jF3 + 40);
                        if (jF7 <= jF5 && jF5 < jF8 + jF7) {
                            jF = (z2 ? f(fileChannel, byteBufferAllocate, jF3 + 4) : c(fileChannel, byteBufferAllocate, jF3 + 8)) + (jF5 - jF7);
                            break;
                        }
                    } else {
                        jE = jE;
                    }
                    jF3 += (long) iE;
                    i2++;
                    jE = jE;
                    j6 = 16;
                    j4 = 0;
                }
                long j7 = 0;
                if (jF == 0) {
                    throw new a("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i];
                int i3 = 0;
                while (true) {
                    long j8 = j + j7;
                    long jF9 = z2 ? f(fileChannel, byteBufferAllocate, j8) : c(fileChannel, byteBufferAllocate, j8);
                    if (jF9 == 1) {
                        strArr[i3] = d(fileChannel, byteBufferAllocate, (z2 ? f(fileChannel, byteBufferAllocate, j + 4) : c(fileChannel, byteBufferAllocate, j + 8)) + jF);
                        if (i3 == Integer.MAX_VALUE) {
                            throw new a("malformed DT_NEEDED section");
                        }
                        i3++;
                    }
                    j += z2 ? 8L : 16L;
                    if (jF9 == 0) {
                        if (i3 == i) {
                            return strArr;
                        }
                        throw new a("malformed DT_NEEDED section");
                    }
                    j7 = 0;
                }
            }
        }
    }

    private static long c(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 8, j);
        return byteBuffer.getLong();
    }

    private static String d(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sG = g(fileChannel, byteBuffer, j);
            if (sG == 0) {
                return sb.toString();
            }
            sb.append((char) sG);
            j = j2;
        }
    }

    private static int e(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 2, j);
        return byteBuffer.getShort() & 65535;
    }

    private static long f(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 4, j);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    private static short g(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 1, j);
        return (short) (byteBuffer.get() & 255);
    }

    private static void h(FileChannel fileChannel, ByteBuffer byteBuffer, int i, long j) throws IOException {
        int i2;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (i2 = fileChannel.read(byteBuffer, j)) != -1) {
            j += (long) i2;
        }
        if (byteBuffer.remaining() > 0) {
            throw new a("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
