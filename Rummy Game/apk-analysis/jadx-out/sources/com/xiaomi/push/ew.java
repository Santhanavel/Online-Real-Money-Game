package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ew extends fa {
    private static final ff a = new ff();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f611a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f612a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f5482b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f614b;
    protected boolean c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f615c;
    private byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f5483e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements fc {
        protected int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected boolean f616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f5484b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f616a = false;
            this.f5484b = true;
            this.f616a = z;
            this.f5484b = z2;
            this.a = i;
        }

        @Override // com.xiaomi.push.fc
        public fa a(fj fjVar) {
            ew ewVar = new ew(fjVar, this.f616a, this.f5484b);
            int i = this.a;
            if (i != 0) {
                ewVar.b(i);
            }
            return ewVar;
        }
    }

    public ew(fj fjVar, boolean z, boolean z2) {
        super(fjVar);
        this.f612a = false;
        this.f5482b = true;
        this.c = false;
        this.f613a = new byte[1];
        this.f614b = new byte[2];
        this.f615c = new byte[4];
        this.d = new byte[8];
        this.f5483e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f612a = z;
        this.f5482b = z2;
    }

    private int a(byte[] bArr, int i, int i2) throws eu {
        c(i2);
        return ((fa) this).a.b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.fa
    public byte a() throws eu {
        if (((fa) this).a.b() < 1) {
            a(this.f5483e, 0, 1);
            return this.f5483e[0];
        }
        byte b2 = ((fa) this).a.mo424a()[((fa) this).a.a()];
        ((fa) this).a.a(1);
        return b2;
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public double mo409a() {
        return Double.longBitsToDouble(mo411a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo410a() throws eu {
        byte[] bArrMo424a = this.g;
        int iA = 0;
        if (((fa) this).a.b() >= 4) {
            bArrMo424a = ((fa) this).a.mo424a();
            iA = ((fa) this).a.a();
            ((fa) this).a.a(4);
        } else {
            a(this.g, 0, 4);
        }
        return (bArrMo424a[iA + 3] & 255) | ((bArrMo424a[iA] & 255) << 24) | ((bArrMo424a[iA + 1] & 255) << 16) | ((bArrMo424a[iA + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long mo411a() throws eu {
        byte[] bArrMo424a = this.h;
        int iA = 0;
        if (((fa) this).a.b() >= 8) {
            bArrMo424a = ((fa) this).a.mo424a();
            iA = ((fa) this).a.a();
            ((fa) this).a.a(8);
        } else {
            a(this.h, 0, 8);
        }
        return ((long) (bArrMo424a[iA + 7] & 255)) | (((long) (bArrMo424a[iA] & 255)) << 56) | (((long) (bArrMo424a[iA + 1] & 255)) << 48) | (((long) (bArrMo424a[iA + 2] & 255)) << 40) | (((long) (bArrMo424a[iA + 3] & 255)) << 32) | (((long) (bArrMo424a[iA + 4] & 255)) << 24) | (((long) (bArrMo424a[iA + 5] & 255)) << 16) | (((long) (bArrMo424a[iA + 6] & 255)) << 8);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ex mo412a() throws eu {
        byte bA = a();
        return new ex("", bA, bA == 0 ? (short) 0 : mo419a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ey mo413a() {
        return new ey(a(), mo410a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ez mo414a() {
        return new ez(a(), a(), mo410a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fe mo415a() {
        return new fe(a(), mo410a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ff mo416a() {
        return a;
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo417a() throws eu {
        int iMo410a = mo410a();
        if (((fa) this).a.b() < iMo410a) {
            return a(iMo410a);
        }
        try {
            String str = new String(((fa) this).a.mo424a(), ((fa) this).a.a(), iMo410a, "UTF-8");
            ((fa) this).a.a(iMo410a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new eu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public String a(int i) throws eu {
        try {
            c(i);
            byte[] bArr = new byte[i];
            ((fa) this).a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new eu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo418a() throws eu {
        int iMo410a = mo410a();
        c(iMo410a);
        if (((fa) this).a.b() >= iMo410a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((fa) this).a.mo424a(), ((fa) this).a.a(), iMo410a);
            ((fa) this).a.a(iMo410a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo410a];
        ((fa) this).a.b(bArr, 0, iMo410a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short mo419a() throws eu {
        byte[] bArrMo424a = this.f;
        int iA = 0;
        if (((fa) this).a.b() >= 2) {
            bArrMo424a = ((fa) this).a.mo424a();
            iA = ((fa) this).a.a();
            ((fa) this).a.a(2);
        } else {
            a(this.f, 0, 2);
        }
        return (short) ((bArrMo424a[iA + 1] & 255) | ((bArrMo424a[iA] & 255) << 8));
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo420a() {
    }

    public void a(byte b2) {
        byte[] bArr = this.f613a;
        bArr[0] = b2;
        ((fa) this).a.mo423a(bArr, 0, 1);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo421a(int i) {
        byte[] bArr = this.f615c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        ((fa) this).a.mo423a(bArr, 0, 4);
    }

    @Override // com.xiaomi.push.fa
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        ((fa) this).a.mo423a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.fa
    public void a(ex exVar) {
        a(exVar.a);
        a(exVar.f618a);
    }

    @Override // com.xiaomi.push.fa
    public void a(ey eyVar) {
        a(eyVar.a);
        mo421a(eyVar.f619a);
    }

    @Override // com.xiaomi.push.fa
    public void a(ez ezVar) {
        a(ezVar.a);
        a(ezVar.f5485b);
        mo421a(ezVar.f620a);
    }

    @Override // com.xiaomi.push.fa
    public void a(ff ffVar) {
    }

    @Override // com.xiaomi.push.fa
    public void a(String str) throws eu {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo421a(bytes.length);
            ((fa) this).a.mo423a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new eu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.fa
    public void a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo421a(iLimit);
        ((fa) this).a.mo423a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.fa
    public void a(short s) {
        byte[] bArr = this.f614b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        ((fa) this).a.mo423a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.fa
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo422a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.fa
    public void b() {
    }

    public void b(int i) {
        this.f611a = i;
        this.c = true;
    }

    @Override // com.xiaomi.push.fa
    public void c() {
        a((byte) 0);
    }

    protected void c(int i) throws eu {
        if (i < 0) {
            throw new eu("Negative length: " + i);
        }
        if (this.c) {
            int i2 = this.f611a - i;
            this.f611a = i2;
            if (i2 >= 0) {
                return;
            }
            throw new eu("Message length exceeded: " + i);
        }
    }

    @Override // com.xiaomi.push.fa
    public void d() {
    }

    @Override // com.xiaomi.push.fa
    public void e() {
    }

    @Override // com.xiaomi.push.fa
    public void f() {
    }

    @Override // com.xiaomi.push.fa
    public void g() {
    }

    @Override // com.xiaomi.push.fa
    public void h() {
    }

    @Override // com.xiaomi.push.fa
    public void i() {
    }

    @Override // com.xiaomi.push.fa
    public void j() {
    }
}
