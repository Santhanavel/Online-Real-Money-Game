package com.clevertap.android.sdk.gif;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import com.clevertap.android.sdk.d0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private static final String y = "a";
    private int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0147a f2497b;
    private byte[] c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2498e;
    private int f;
    private c g;
    private boolean h;
    private int i;
    private byte[] j;
    private int[] k;
    private d l;
    private final int[] m;
    private byte[] n;
    private short[] o;
    private Bitmap p;
    private ByteBuffer q;
    private int r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2499t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f2500u;
    private byte[] v;
    private int w;
    private int x;

    /* JADX INFO: renamed from: com.clevertap.android.sdk.gif.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifDecoder.java */
    interface InterfaceC0147a {
        Bitmap a(int i, int i2, Bitmap.Config config);

        int[] b(int i);

        byte[] c(int i);
    }

    a(InterfaceC0147a interfaceC0147a) {
        this.m = new int[256];
        this.w = 0;
        this.x = 0;
        this.f2497b = interfaceC0147a;
        this.g = new c();
    }

    private int b(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.r + i; i9++) {
            byte[] bArr = this.j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.r + i11; i12++) {
            byte[] bArr2 = this.j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v31, types: [short] */
    /* JADX WARN: Type inference failed for: r1v33 */
    private void c(b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        short s;
        this.x = 0;
        this.w = 0;
        if (bVar != null) {
            this.q.position(bVar.a);
        }
        if (bVar == null) {
            c cVar = this.g;
            i = cVar.m;
            i2 = cVar.i;
        } else {
            i = bVar.g;
            i2 = bVar.h;
        }
        int i5 = i * i2;
        byte[] bArr = this.j;
        if (bArr == null || bArr.length < i5) {
            this.j = this.f2497b.c(i5);
        }
        if (this.o == null) {
            this.o = new short[4096];
        }
        if (this.f2500u == null) {
            this.f2500u = new byte[4096];
        }
        if (this.n == null) {
            this.n = new byte[4097];
        }
        int iP = p();
        int i6 = 1;
        int i7 = 1 << iP;
        int i8 = i7 + 1;
        int i9 = i7 + 2;
        int i10 = iP + 1;
        int i11 = (1 << i10) - 1;
        for (int i12 = 0; i12 < i7; i12++) {
            this.o[i12] = 0;
            this.f2500u[i12] = (byte) i12;
        }
        int i13 = -1;
        int i14 = i10;
        int i15 = i9;
        int i16 = i11;
        int i17 = 0;
        int iO = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        while (i17 < i5) {
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    this.f2499t = 3;
                    break;
                }
                i20 = 0;
            }
            i19 += (this.c[i20] & 255) << i18;
            i18 += 8;
            i20 += i6;
            iO += i13;
            i15 = i15;
            i22 = i22;
            i14 = i14;
            int i25 = i24;
            while (true) {
                if (i18 < i14) {
                    i24 = i25;
                    break;
                }
                int i26 = i19 & i16;
                i19 >>= i14;
                i18 -= i14;
                if (i26 != i7) {
                    if (i26 > i15) {
                        i3 = i10;
                        this.f2499t = 3;
                    } else {
                        i3 = i10;
                        if (i26 != i8) {
                            if (i22 == -1) {
                                this.n[i23] = this.f2500u[i26];
                                i22 = i26;
                                i25 = i22;
                                i23++;
                                i10 = i3;
                            } else {
                                if (i26 >= i15) {
                                    i4 = i26;
                                    this.n[i23] = (byte) i25;
                                    s = i22;
                                    i23++;
                                } else {
                                    i4 = i26;
                                    s = i4;
                                }
                                while (s >= i7) {
                                    this.n[i23] = this.f2500u[s];
                                    s = this.o[s];
                                    i23++;
                                    i7 = i7;
                                }
                                int i27 = i7;
                                byte[] bArr2 = this.f2500u;
                                int i28 = bArr2[s] & 255;
                                int i29 = i23 + 1;
                                int i30 = i8;
                                byte b2 = (byte) i28;
                                this.n[i23] = b2;
                                if (i15 < 4096) {
                                    this.o[i15] = (short) i22;
                                    bArr2[i15] = b2;
                                    i15++;
                                    if ((i15 & i16) == 0 && i15 < 4096) {
                                        i14++;
                                        i16 += i15;
                                    }
                                }
                                i23 = i29;
                                while (i23 > 0) {
                                    i23--;
                                    this.j[i21] = this.n[i23];
                                    i17++;
                                    i21++;
                                }
                                i7 = i27;
                                i22 = i4;
                                i8 = i30;
                                i25 = i28;
                                i10 = i3;
                            }
                        }
                    }
                    i10 = i3;
                    i24 = i25;
                    break;
                }
                i14 = i10;
                i15 = i9;
                i16 = i11;
                i22 = -1;
            }
            i6 = 1;
            i13 = -1;
        }
        for (int i31 = i21; i31 < i5; i31++) {
            this.j[i31] = 0;
        }
    }

    private void d(int[] iArr, b bVar, int i) {
        int i2 = bVar.h;
        int i3 = this.r;
        int i4 = i2 / i3;
        int i5 = bVar.f / i3;
        int i6 = bVar.g / i3;
        int i7 = bVar.f2502e / i3;
        int i8 = this.f2498e;
        int i9 = (i5 * i8) + i7;
        int i10 = (i4 * i8) + i9;
        while (i9 < i10) {
            int i11 = i9 + i6;
            for (int i12 = i9; i12 < i11; i12++) {
                iArr[i12] = i;
            }
            i9 += this.f2498e;
        }
    }

    private d h() {
        if (this.l == null) {
            this.l = new d();
        }
        return this.l;
    }

    private Bitmap j() {
        Bitmap bitmapA = this.f2497b.a(this.f2498e, this.d, this.h ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        s(bitmapA);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP > 0) {
            try {
                if (this.c == null) {
                    this.c = this.f2497b.c(255);
                }
                int i = this.x - this.w;
                if (i >= iP) {
                    System.arraycopy(this.v, this.w, this.c, 0, iP);
                    this.w += iP;
                } else if (this.q.remaining() + i >= iP) {
                    System.arraycopy(this.v, this.w, this.c, 0, i);
                    this.w = this.x;
                    q();
                    int i2 = iP - i;
                    System.arraycopy(this.v, 0, this.c, i, i2);
                    this.w += i2;
                } else {
                    this.f2499t = 1;
                }
            } catch (Exception e2) {
                d0.c(y, "Error Reading Block", e2);
                this.f2499t = 1;
            }
        }
        return iP;
    }

    private int p() {
        try {
            q();
            byte[] bArr = this.v;
            int i = this.w;
            this.w = i + 1;
            return bArr[i] & 255;
        } catch (Exception unused) {
            this.f2499t = 1;
            return 0;
        }
    }

    private void q() {
        if (this.x > this.w) {
            return;
        }
        if (this.v == null) {
            this.v = this.f2497b.c(16384);
        }
        this.w = 0;
        int iMin = Math.min(this.q.remaining(), 16384);
        this.x = iMin;
        this.q.get(this.v, 0, iMin);
    }

    @TargetApi(12)
    private static void s(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap.setHasAlpha(true);
        }
    }

    private Bitmap x(b bVar, b bVar2) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.k;
        int i5 = 0;
        if (bVar2 == null) {
            Arrays.fill(iArr, 0);
        }
        int i6 = 3;
        int i7 = 2;
        if (bVar2 != null && (i3 = bVar2.c) > 0) {
            if (i3 == 2) {
                if (!bVar.k) {
                    c cVar = this.g;
                    i4 = cVar.a;
                    if (bVar.i != null && cVar.f2503b == bVar.j) {
                    }
                    d(iArr, bVar2, i4);
                } else if (this.f == 0) {
                    this.h = true;
                }
                i4 = 0;
                d(iArr, bVar2, i4);
            } else if (i3 == 3) {
                Bitmap bitmap = this.p;
                if (bitmap == null) {
                    d(iArr, bVar2, 0);
                } else {
                    int i8 = bVar2.h;
                    int i9 = this.r;
                    int i10 = i8 / i9;
                    int i11 = bVar2.f / i9;
                    int i12 = bVar2.g / i9;
                    int i13 = bVar2.f2502e / i9;
                    int i14 = this.f2498e;
                    bitmap.getPixels(iArr, (i11 * i14) + i13, i14, i13, i11, i12, i10);
                }
            }
        }
        c(bVar);
        int i15 = bVar.h;
        int i16 = this.r;
        int i17 = i15 / i16;
        int i18 = bVar.f / i16;
        int i19 = bVar.g / i16;
        int i20 = bVar.f2502e / i16;
        int i21 = 8;
        boolean z = this.f == 0;
        int i22 = 0;
        int i23 = 1;
        while (i5 < i17) {
            if (bVar.d) {
                if (i22 >= i17) {
                    i23++;
                    if (i23 == i7) {
                        i22 = 4;
                    } else if (i23 == i6) {
                        i21 = 4;
                        i22 = 2;
                    } else if (i23 == 4) {
                        i21 = 2;
                        i22 = 1;
                    }
                }
                i2 = i22 + i21;
            } else {
                i2 = i22;
                i22 = i5;
            }
            int i24 = i22 + i18;
            if (i24 < this.d) {
                int i25 = this.f2498e;
                int i26 = i24 * i25;
                int i27 = i26 + i20;
                int i28 = i27 + i19;
                if (i26 + i25 < i28) {
                    i28 = i26 + i25;
                }
                int i29 = this.r;
                int i30 = i5 * i29 * bVar.g;
                int i31 = ((i28 - i27) * i29) + i30;
                int i32 = i27;
                while (i32 < i28) {
                    int i33 = i17;
                    int i34 = i21;
                    int iB = this.r == 1 ? this.a[this.j[i30] & 255] : b(i30, i31, bVar.g);
                    if (iB != 0) {
                        iArr[i32] = iB;
                    } else if (!this.h && z) {
                        this.h = true;
                    }
                    i30 += this.r;
                    i32++;
                    i17 = i33;
                    i21 = i34;
                }
            }
            i5++;
            i17 = i17;
            i22 = i2;
            i21 = i21;
            i6 = 3;
            i7 = 2;
        }
        if (this.s && ((i = bVar.c) == 0 || i == 1)) {
            if (this.p == null) {
                this.p = j();
            }
            Bitmap bitmap2 = this.p;
            int i35 = this.f2498e;
            bitmap2.setPixels(iArr, 0, i35, 0, 0, i35, this.d);
        }
        Bitmap bitmapJ = j();
        int i36 = this.f2498e;
        bitmapJ.setPixels(iArr, 0, i36, 0, 0, i36, this.d);
        return bitmapJ;
    }

    boolean a() {
        if (this.g.d <= 0) {
            return false;
        }
        if (this.f == g() - 1) {
            this.i++;
        }
        int i = this.g.j;
        if (i != -1 && this.i > i) {
            return false;
        }
        this.f = (this.f + 1) % this.g.d;
        return true;
    }

    int e() {
        return this.f;
    }

    int f(int i) {
        if (i >= 0) {
            c cVar = this.g;
            if (i < cVar.d) {
                return cVar.f2504e.get(i).f2501b;
            }
        }
        return -1;
    }

    int g() {
        return this.g.d;
    }

    int i() {
        return this.g.i;
    }

    int k() {
        int i;
        if (this.g.d <= 0 || (i = this.f) < 0) {
            return 0;
        }
        return f(i);
    }

    synchronized Bitmap l() {
        if (this.g.d <= 0 || this.f < 0) {
            d0.b(y, "unable to decode frame, frameCount=" + this.g.d + " framePointer=" + this.f);
            this.f2499t = 1;
        }
        if (this.f2499t != 1 && this.f2499t != 2) {
            this.f2499t = 0;
            b bVar = this.g.f2504e.get(this.f);
            int i = this.f - 1;
            b bVar2 = i >= 0 ? this.g.f2504e.get(i) : null;
            int[] iArr = bVar.i != null ? bVar.i : this.g.f;
            this.a = iArr;
            if (iArr != null) {
                if (bVar.k) {
                    System.arraycopy(iArr, 0, this.m, 0, iArr.length);
                    int[] iArr2 = this.m;
                    this.a = iArr2;
                    iArr2[bVar.j] = 0;
                }
                return x(bVar, bVar2);
            }
            d0.b(y, "No Valid Color Table for frame #" + this.f);
            this.f2499t = 1;
            return null;
        }
        d0.b(y, "Unable to decode frame, status=" + this.f2499t);
        return null;
    }

    int m() {
        return this.g.m;
    }

    synchronized int n(byte[] bArr) {
        d dVarH = h();
        dVarH.p(bArr);
        c cVarB = dVarH.b();
        this.g = cVarB;
        if (bArr != null) {
            v(cVarB, bArr);
        }
        return this.f2499t;
    }

    void r() {
        this.i = 0;
    }

    synchronized void t(c cVar, ByteBuffer byteBuffer) {
        u(cVar, byteBuffer, 1);
    }

    synchronized void u(c cVar, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.f2499t = 0;
            this.g = cVar;
            this.h = false;
            this.f = -1;
            r();
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.q = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.q.order(ByteOrder.LITTLE_ENDIAN);
            this.s = false;
            Iterator<b> it = cVar.f2504e.iterator();
            while (it.hasNext()) {
                if (it.next().c == 3) {
                    this.s = true;
                    break;
                }
            }
            this.r = iHighestOneBit;
            this.f2498e = cVar.m / iHighestOneBit;
            this.d = cVar.i / iHighestOneBit;
            this.j = this.f2497b.c(cVar.m * cVar.i);
            this.k = this.f2497b.b(this.f2498e * this.d);
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void v(c cVar, byte[] bArr) {
        t(cVar, ByteBuffer.wrap(bArr));
    }

    boolean w(int i) {
        if (i < -1 || i >= g()) {
            return false;
        }
        this.f = i;
        return true;
    }

    a() {
        this(new e());
    }
}
