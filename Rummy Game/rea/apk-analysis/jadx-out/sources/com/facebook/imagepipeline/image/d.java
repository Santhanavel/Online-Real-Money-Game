package com.facebook.imagepipeline.image;

import android.graphics.ColorSpace;
import android.util.Pair;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imageutils.HeifExifUtil;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: EncodedImage.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements Closeable {
    private static boolean m;
    private final com.facebook.common.references.a<PooledByteBuffer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<FileInputStream> f2848b;
    private p1.b.h.c c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2849e;
    private int f;
    private int g;
    private int h;
    private int i;
    private com.facebook.imagepipeline.common.a j;
    private ColorSpace k;
    private boolean l;

    public d(com.facebook.common.references.a<PooledByteBuffer> aVar) {
        this.c = p1.b.h.c.f6941b;
        this.d = -1;
        this.f2849e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        k.b(Boolean.valueOf(com.facebook.common.references.a.s(aVar)));
        this.a = aVar.clone();
        this.f2848b = null;
    }

    private void J() {
        p1.b.h.c cVarC = p1.b.h.d.c(y());
        this.c = cVarC;
        Pair<Integer, Integer> pairJ0 = p1.b.h.b.b(cVarC) ? j0() : i0().b();
        if (cVarC == p1.b.h.b.a && this.d == -1) {
            if (pairJ0 != null) {
                int iB = com.facebook.imageutils.c.b(y());
                this.f2849e = iB;
                this.d = com.facebook.imageutils.c.a(iB);
                return;
            }
            return;
        }
        if (cVarC == p1.b.h.b.k && this.d == -1) {
            int iA = HeifExifUtil.a(y());
            this.f2849e = iA;
            this.d = com.facebook.imageutils.c.a(iA);
        } else if (this.d == -1) {
            this.d = 0;
        }
    }

    public static boolean N(d dVar) {
        return dVar.d >= 0 && dVar.f >= 0 && dVar.g >= 0;
    }

    public static boolean W(d dVar) {
        return dVar != null && dVar.T();
    }

    private void a0() {
        if (this.f < 0 || this.g < 0) {
            Y();
        }
    }

    public static d b(d dVar) {
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    public static void c(d dVar) {
        if (dVar != null) {
            dVar.close();
        }
    }

    private com.facebook.imageutils.b i0() throws Throwable {
        InputStream inputStreamY;
        try {
            inputStreamY = y();
            try {
                com.facebook.imageutils.b bVarB = com.facebook.imageutils.a.b(inputStreamY);
                this.k = bVarB.a();
                Pair<Integer, Integer> pairB = bVarB.b();
                if (pairB != null) {
                    this.f = ((Integer) pairB.first).intValue();
                    this.g = ((Integer) pairB.second).intValue();
                }
                if (inputStreamY != null) {
                    try {
                        inputStreamY.close();
                    } catch (IOException unused) {
                    }
                }
                return bVarB;
            } catch (Throwable th) {
                th = th;
                if (inputStreamY != null) {
                    try {
                        inputStreamY.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamY = null;
        }
    }

    private Pair<Integer, Integer> j0() {
        Pair<Integer, Integer> pairG = com.facebook.imageutils.f.g(y());
        if (pairG != null) {
            this.f = ((Integer) pairG.first).intValue();
            this.g = ((Integer) pairG.second).intValue();
        }
        return pairG;
    }

    public void A0(int i) {
        this.h = i;
    }

    public int D() {
        a0();
        return this.d;
    }

    public int E() {
        return this.h;
    }

    public int F() {
        com.facebook.common.references.a<PooledByteBuffer> aVar = this.a;
        return (aVar == null || aVar.l() == null) ? this.i : this.a.l().size();
    }

    public void F0(int i) {
        this.f = i;
    }

    public int G() {
        a0();
        return this.f;
    }

    protected boolean H() {
        return this.l;
    }

    public boolean L(int i) {
        p1.b.h.c cVar = this.c;
        if ((cVar != p1.b.h.b.a && cVar != p1.b.h.b.l) || this.f2848b != null) {
            return true;
        }
        k.g(this.a);
        PooledByteBuffer pooledByteBufferL = this.a.l();
        return pooledByteBufferL.d(i + (-2)) == -1 && pooledByteBufferL.d(i - 1) == -39;
    }

    public synchronized boolean T() {
        return com.facebook.common.references.a.s(this.a) || this.f2848b != null;
    }

    public void Y() {
        if (!m) {
            J();
        } else {
            if (this.l) {
                return;
            }
            J();
            this.l = true;
        }
    }

    public d a() {
        d dVar;
        n<FileInputStream> nVar = this.f2848b;
        if (nVar != null) {
            dVar = new d(nVar, this.i);
        } else {
            com.facebook.common.references.a aVarF = com.facebook.common.references.a.f(this.a);
            if (aVarF == null) {
                dVar = null;
            } else {
                try {
                    dVar = new d((com.facebook.common.references.a<PooledByteBuffer>) aVarF);
                } catch (Throwable th) {
                    com.facebook.common.references.a.g(aVarF);
                    throw th;
                }
            }
            com.facebook.common.references.a.g(aVarF);
        }
        if (dVar != null) {
            dVar.f(this);
        }
        return dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.facebook.common.references.a.g(this.a);
    }

    public void f(d dVar) {
        this.c = dVar.x();
        this.f = dVar.G();
        this.g = dVar.w();
        this.d = dVar.D();
        this.f2849e = dVar.p();
        this.h = dVar.E();
        this.i = dVar.F();
        this.j = dVar.l();
        this.k = dVar.m();
        this.l = dVar.H();
    }

    public com.facebook.common.references.a<PooledByteBuffer> g() {
        return com.facebook.common.references.a.f(this.a);
    }

    public com.facebook.imagepipeline.common.a l() {
        return this.j;
    }

    public ColorSpace m() {
        a0();
        return this.k;
    }

    public void m0(com.facebook.imagepipeline.common.a aVar) {
        this.j = aVar;
    }

    public int p() {
        a0();
        return this.f2849e;
    }

    public void r0(int i) {
        this.f2849e = i;
    }

    public String s(int i) {
        com.facebook.common.references.a<PooledByteBuffer> aVarG = g();
        if (aVarG == null) {
            return "";
        }
        int iMin = Math.min(F(), i);
        byte[] bArr = new byte[iMin];
        try {
            PooledByteBuffer pooledByteBufferL = aVarG.l();
            if (pooledByteBufferL == null) {
                aVarG.close();
                return "";
            }
            pooledByteBufferL.k(0, bArr, 0, iMin);
            aVarG.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } catch (Throwable th) {
            aVarG.close();
            throw th;
        }
    }

    public int w() {
        a0();
        return this.g;
    }

    public p1.b.h.c x() {
        a0();
        return this.c;
    }

    public void x0(int i) {
        this.g = i;
    }

    public InputStream y() {
        n<FileInputStream> nVar = this.f2848b;
        if (nVar != null) {
            return nVar.get();
        }
        com.facebook.common.references.a aVarF = com.facebook.common.references.a.f(this.a);
        if (aVarF == null) {
            return null;
        }
        try {
            return new com.facebook.common.memory.h((PooledByteBuffer) aVarF.l());
        } finally {
            com.facebook.common.references.a.g(aVarF);
        }
    }

    public void y0(p1.b.h.c cVar) {
        this.c = cVar;
    }

    public InputStream z() {
        InputStream inputStreamY = y();
        k.g(inputStreamY);
        return inputStreamY;
    }

    public void z0(int i) {
        this.d = i;
    }

    public d(n<FileInputStream> nVar) {
        this.c = p1.b.h.c.f6941b;
        this.d = -1;
        this.f2849e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        k.g(nVar);
        this.a = null;
        this.f2848b = nVar;
    }

    public d(n<FileInputStream> nVar, int i) {
        this(nVar);
        this.i = i;
    }
}
