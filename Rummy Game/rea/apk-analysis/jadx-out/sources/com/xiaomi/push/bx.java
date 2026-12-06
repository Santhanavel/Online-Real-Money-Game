package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class bx {
    public static final byte[] a = {80, 85, 83, 72};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f232a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f233a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f5388b;

    public static class a {
        public static final c a = new c();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public static final d f235a = new d();

        public static byte[] a(byte[] bArr) {
            return a(bArr, f235a);
        }

        public static byte[] a(byte[] bArr, b bVar) {
            if (!bx.m227a(bArr)) {
                return bArr;
            }
            bx bxVarA = bx.a(bArr);
            return (bxVarA.f232a == 0 || bxVarA.f232a != bVar.a()) ? bxVarA.f5388b : bVar.a(bxVarA.f5388b, bxVarA.f233a);
        }
    }

    public interface b {
        byte a();

        byte[] a(byte[] bArr, int i);
    }

    public static final class c {
    }

    public static final class d implements b {
        @Override // com.xiaomi.push.bx.b
        public byte a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.bx.b
        public byte[] a(byte[] bArr, int i) throws Throwable {
            GZIPInputStream gZIPInputStream = null;
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
                try {
                    byte[] bArr2 = new byte[i];
                    gZIPInputStream2.read(bArr2);
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bArr2;
                } catch (IOException unused2) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    protected bx(byte b2, int i, byte[] bArr) {
        this((short) 1, b2, i, bArr);
    }

    protected bx(short s, byte b2, int i, byte[] bArr) {
        this.f234a = (short) 1;
        this.f234a = s;
        this.f232a = b2;
        this.f233a = i;
        this.f5388b = bArr;
    }

    public static bx a(byte b2, int i, byte[] bArr) {
        return new bx(b2, i, bArr);
    }

    public static bx a(short s, byte b2, int i, byte[] bArr) {
        return new bx(s, b2, i, bArr);
    }

    public static bx a(byte[] bArr) {
        if (!m227a(bArr)) {
            return a((byte) 0, bArr.length, bArr);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getInt();
        short s = byteBufferOrder.getShort();
        byte b2 = byteBufferOrder.get();
        int i = byteBufferOrder.getInt();
        byte[] bArr2 = new byte[byteBufferOrder.getInt()];
        byteBufferOrder.get(bArr2);
        return a(s, b2, i, bArr2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m227a(byte[] bArr) {
        byte[] bArr2 = a;
        return a(bArr2, bArr, bArr2.length);
    }

    public static boolean a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr.length < i || bArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
