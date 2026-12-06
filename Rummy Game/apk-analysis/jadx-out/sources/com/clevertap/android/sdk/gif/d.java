package com.clevertap.android.sdk.gif;

import com.clevertap.android.sdk.d0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
class d {
    private final byte[] a = new byte[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2505b = 0;
    private c c;
    private ByteBuffer d;

    d() {
    }

    private boolean a() {
        return this.c.l != 0;
    }

    private int c() {
        try {
            return this.d.get() & 255;
        } catch (Exception unused) {
            this.c.l = 1;
            return 0;
        }
    }

    private void d() {
        this.c.c.f2502e = m();
        this.c.c.f = m();
        this.c.c.g = m();
        this.c.c.h = m();
        int iC = c();
        boolean z = (iC & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iC & 7) + 1);
        this.c.c.d = (iC & 64) != 0;
        if (z) {
            this.c.c.i = f(iPow);
        } else {
            this.c.c.i = null;
        }
        this.c.c.a = this.d.position();
        r();
        if (a()) {
            return;
        }
        c cVar = this.c;
        cVar.d++;
        cVar.f2504e.add(cVar.c);
    }

    private int e() {
        int iC = c();
        this.f2505b = iC;
        int i = 0;
        if (iC > 0) {
            while (i < this.f2505b) {
                try {
                    int i2 = this.f2505b - i;
                    this.d.get(this.a, i, i2);
                    i += i2;
                } catch (Exception unused) {
                    this.c.l = 1;
                }
            }
        }
        return i;
    }

    private int[] f(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.d.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e2) {
            d0.c("GifHeaderParser", "Format Error Reading Color Table", e2);
            this.c.l = 1;
        }
        return iArr;
    }

    private void g() {
        h(Integer.MAX_VALUE);
    }

    private void h(int i) {
        boolean z = false;
        while (!z && !a() && this.c.d <= i) {
            int iC = c();
            if (iC == 33) {
                int iC2 = c();
                if (iC2 == 1) {
                    q();
                } else if (iC2 == 249) {
                    this.c.c = new b();
                    i();
                } else if (iC2 == 254) {
                    q();
                } else if (iC2 != 255) {
                    q();
                } else {
                    e();
                    String str = "";
                    for (int i2 = 0; i2 < 11; i2++) {
                        str = str + ((char) this.a[i2]);
                    }
                    if (str.equals("NETSCAPE2.0")) {
                        l();
                    } else {
                        q();
                    }
                }
            } else if (iC == 44) {
                c cVar = this.c;
                if (cVar.c == null) {
                    cVar.c = new b();
                }
                d();
            } else if (iC != 59) {
                this.c.l = 1;
            } else {
                z = true;
            }
        }
    }

    private void i() {
        c();
        int iC = c();
        b bVar = this.c.c;
        int i = (iC & 28) >> 2;
        bVar.c = i;
        if (i == 0) {
            bVar.c = 1;
        }
        this.c.c.k = (iC & 1) != 0;
        int iM = m();
        if (iM < 2) {
            iM = 10;
        }
        b bVar2 = this.c.c;
        bVar2.f2501b = iM * 10;
        bVar2.j = c();
        c();
    }

    private void j() {
        String str = "";
        for (int i = 0; i < 6; i++) {
            str = str + ((char) c());
        }
        if (!str.startsWith("GIF")) {
            this.c.l = 1;
            return;
        }
        k();
        if (!this.c.g || a()) {
            return;
        }
        c cVar = this.c;
        cVar.f = f(cVar.h);
        c cVar2 = this.c;
        cVar2.a = cVar2.f[cVar2.f2503b];
    }

    private void k() {
        this.c.m = m();
        this.c.i = m();
        int iC = c();
        this.c.g = (iC & 128) != 0;
        c cVar = this.c;
        cVar.h = 2 << (iC & 7);
        cVar.f2503b = c();
        this.c.k = c();
    }

    private void l() {
        do {
            e();
            byte[] bArr = this.a;
            if (bArr[0] == 1) {
                int i = bArr[1] & 255;
                int i2 = bArr[2] & 255;
                c cVar = this.c;
                int i3 = (i2 << 8) | i;
                cVar.j = i3;
                if (i3 == 0) {
                    cVar.j = -1;
                }
            }
            if (this.f2505b <= 0) {
                return;
            }
        } while (!a());
    }

    private int m() {
        return this.d.getShort();
    }

    private void n() {
        this.d = null;
        Arrays.fill(this.a, (byte) 0);
        this.c = new c();
        this.f2505b = 0;
    }

    private void q() {
        int iC;
        do {
            try {
                iC = c();
                this.d.position(this.d.position() + iC);
            } catch (IllegalArgumentException unused) {
                return;
            }
        } while (iC > 0);
    }

    private void r() {
        c();
        q();
    }

    c b() {
        if (this.d == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        j();
        if (!a()) {
            g();
            c cVar = this.c;
            if (cVar.d < 0) {
                cVar.l = 1;
            }
        }
        return this.c;
    }

    public d o(ByteBuffer byteBuffer) {
        n();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.d = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.d.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public d p(byte[] bArr) {
        if (bArr != null) {
            o(ByteBuffer.wrap(bArr));
        } else {
            this.d = null;
            this.c.l = 2;
        }
        return this;
    }
}
