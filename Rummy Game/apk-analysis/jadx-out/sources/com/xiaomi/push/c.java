package com.xiaomi.push;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final OutputStream f236a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5389b;

    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(OutputStream outputStream, byte[] bArr) {
        this.f236a = outputStream;
        this.f237a = bArr;
        this.f5389b = 0;
        this.a = bArr.length;
    }

    private c(byte[] bArr, int i, int i2) {
        this.f236a = null;
        this.f237a = bArr;
        this.f5389b = i;
        this.a = i + i2;
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    public static int a(long j) {
        return b(j);
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int a(e eVar) {
        int iB = eVar.b();
        return d(iB) + iB;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(boolean z) {
        return 1;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public static int b(int i) {
        return d(i);
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    public static int b(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    private void c() throws IOException {
        OutputStream outputStream = this.f236a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f237a, 0, this.f5389b);
        this.f5389b = 0;
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public int a() {
        if (this.f236a == null) {
            return this.a - this.f5389b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m229a() throws IOException {
        if (this.f236a != null) {
            c();
        }
    }

    public void a(byte b2) throws IOException {
        if (this.f5389b == this.a) {
            c();
        }
        byte[] bArr = this.f237a;
        int i = this.f5389b;
        this.f5389b = i + 1;
        bArr[i] = b2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m230a(int i) throws IOException {
        if (i >= 0) {
            m247d(i);
        } else {
            m245b(i);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m231a(int i, int i2) throws IOException {
        c(i, 0);
        m230a(i2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m232a(int i, long j) throws IOException {
        c(i, 0);
        m237a(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m233a(int i, com.xiaomi.push.a aVar) throws IOException {
        c(i, 2);
        m238a(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m234a(int i, e eVar) throws IOException {
        c(i, 2);
        m239a(eVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m235a(int i, String str) throws IOException {
        c(i, 2);
        m240a(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m236a(int i, boolean z) throws IOException {
        c(i, 0);
        m241a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m237a(long j) throws IOException {
        m245b(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m238a(com.xiaomi.push.a aVar) throws IOException {
        byte[] bArrM84a = aVar.m84a();
        m247d(bArrM84a.length);
        a(bArrM84a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m239a(e eVar) throws IOException {
        m247d(eVar.a());
        eVar.a(this);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m240a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m247d(bytes.length);
        a(bytes);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m241a(boolean z) throws IOException {
        m246c(z ? 1 : 0);
    }

    public void a(byte[] bArr) throws IOException {
        m242a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m242a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a;
        int i4 = this.f5389b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f237a, i4, i2);
            this.f5389b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f237a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f5389b = this.a;
        c();
        if (i7 > this.a) {
            this.f236a.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.f237a, 0, i7);
            this.f5389b = i7;
        }
    }

    public void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m243b(int i) throws IOException {
        m247d(i);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m244b(int i, int i2) throws IOException {
        c(i, 0);
        m243b(i2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m245b(long j) throws IOException {
        while (((-128) & j) != 0) {
            m246c((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m246c((int) j);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m246c(int i) throws IOException {
        a((byte) i);
    }

    public void c(int i, int i2) throws IOException {
        m247d(f.a(i, i2));
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m247d(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m246c((i & 127) | 128);
            i >>>= 7;
        }
        m246c(i);
    }
}
