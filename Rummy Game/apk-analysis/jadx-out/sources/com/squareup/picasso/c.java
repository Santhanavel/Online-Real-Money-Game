package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BitmapHunter.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f5197t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f5198u = new a();
    private static final AtomicInteger v = new AtomicInteger();
    private static final t w = new b();
    final int a = v.incrementAndGet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Picasso f5199b;
    final i c;
    final com.squareup.picasso.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final v f5200e;
    final String f;
    final r g;
    final int h;
    int i;
    final t j;
    com.squareup.picasso.a k;
    List<com.squareup.picasso.a> l;
    Bitmap m;
    Future<?> n;
    Picasso.LoadedFrom o;
    Exception p;
    int q;
    int r;
    Picasso.Priority s;

    /* JADX INFO: compiled from: BitmapHunter.java */
    static class a extends ThreadLocal<StringBuilder> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    /* JADX INFO: compiled from: BitmapHunter.java */
    static class b extends t {
        b() {
        }

        @Override // com.squareup.picasso.t
        public boolean c(r rVar) {
            return true;
        }

        @Override // com.squareup.picasso.t
        public t.a f(r rVar, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + rVar);
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapHunter.java */
    static class RunnableC0302c implements Runnable {
        final /* synthetic */ z a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RuntimeException f5201b;

        RunnableC0302c(z zVar, RuntimeException runtimeException) {
            this.a = zVar;
            this.f5201b = runtimeException;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException("Transformation " + this.a.b() + " crashed with exception.", this.f5201b);
        }
    }

    /* JADX INFO: compiled from: BitmapHunter.java */
    static class d implements Runnable {
        final /* synthetic */ StringBuilder a;

        d(StringBuilder sb) {
            this.a = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new NullPointerException(this.a.toString());
        }
    }

    /* JADX INFO: compiled from: BitmapHunter.java */
    static class e implements Runnable {
        final /* synthetic */ z a;

        e(z zVar) {
            this.a = zVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.a.b() + " returned input Bitmap but recycled it.");
        }
    }

    /* JADX INFO: compiled from: BitmapHunter.java */
    static class f implements Runnable {
        final /* synthetic */ z a;

        f(z zVar) {
            this.a = zVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.a.b() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    c(Picasso picasso, i iVar, com.squareup.picasso.d dVar, v vVar, com.squareup.picasso.a aVar, t tVar) {
        this.f5199b = picasso;
        this.c = iVar;
        this.d = dVar;
        this.f5200e = vVar;
        this.k = aVar;
        this.f = aVar.d();
        this.g = aVar.i();
        this.s = aVar.h();
        this.h = aVar.e();
        this.i = aVar.f();
        this.j = tVar;
        this.r = tVar.e();
    }

    static Bitmap a(List<z> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            z zVar = list.get(i);
            try {
                Bitmap bitmapA = zVar.a(bitmap);
                if (bitmapA == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(zVar.b());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<z> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().b());
                        sb.append('\n');
                    }
                    Picasso.p.post(new d(sb));
                    return null;
                }
                if (bitmapA == bitmap && bitmap.isRecycled()) {
                    Picasso.p.post(new e(zVar));
                    return null;
                }
                if (bitmapA != bitmap && !bitmap.isRecycled()) {
                    Picasso.p.post(new f(zVar));
                    return null;
                }
                i++;
                bitmap = bitmapA;
            } catch (RuntimeException e2) {
                Picasso.p.post(new RunnableC0302c(zVar, e2));
                return null;
            }
        }
        return bitmap;
    }

    private Picasso.Priority d() {
        Picasso.Priority priorityH = Picasso.Priority.LOW;
        List<com.squareup.picasso.a> list = this.l;
        boolean z = true;
        boolean z2 = (list == null || list.isEmpty()) ? false : true;
        if (this.k == null && !z2) {
            z = false;
        }
        if (!z) {
            return priorityH;
        }
        com.squareup.picasso.a aVar = this.k;
        if (aVar != null) {
            priorityH = aVar.h();
        }
        if (z2) {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                Picasso.Priority priorityH2 = this.l.get(i).h();
                if (priorityH2.ordinal() > priorityH.ordinal()) {
                    priorityH = priorityH2;
                }
            }
        }
        return priorityH;
    }

    static Bitmap e(InputStream inputStream, r rVar) throws IOException {
        m mVar = new m(inputStream);
        long jB = mVar.b(65536);
        BitmapFactory.Options optionsD = t.d(rVar);
        boolean zG = t.g(optionsD);
        boolean zT = b0.t(mVar);
        mVar.a(jB);
        if (zT) {
            byte[] bArrX = b0.x(mVar);
            if (zG) {
                BitmapFactory.decodeByteArray(bArrX, 0, bArrX.length, optionsD);
                t.b(rVar.h, rVar.i, optionsD, rVar);
            }
            return BitmapFactory.decodeByteArray(bArrX, 0, bArrX.length, optionsD);
        }
        if (zG) {
            BitmapFactory.decodeStream(mVar, null, optionsD);
            t.b(rVar.h, rVar.i, optionsD, rVar);
            mVar.a(jB);
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(mVar, null, optionsD);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    static c g(Picasso picasso, i iVar, com.squareup.picasso.d dVar, v vVar, com.squareup.picasso.a aVar) {
        r rVarI = aVar.i();
        List<t> listI = picasso.i();
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            t tVar = listI.get(i);
            if (tVar.c(rVarI)) {
                return new c(picasso, iVar, dVar, vVar, aVar, tVar);
            }
        }
        return new c(picasso, iVar, dVar, vVar, aVar, w);
    }

    private static boolean t(boolean z, int i, int i2, int i3, int i4) {
        return !z || i > i3 || i2 > i4;
    }

    static Bitmap w(r rVar, Bitmap bitmap, int i) {
        int i2;
        int i3;
        int i4;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int iCeil;
        int i5;
        int i6;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z = rVar.l;
        Matrix matrix = new Matrix();
        int i7 = 0;
        if (rVar.e()) {
            int i8 = rVar.h;
            int i9 = rVar.i;
            float f8 = rVar.m;
            if (f8 != 0.0f) {
                if (rVar.p) {
                    matrix.setRotate(f8, rVar.n, rVar.o);
                } else {
                    matrix.setRotate(f8);
                }
            }
            if (rVar.j) {
                float f9 = i8;
                float f10 = width;
                float f11 = f9 / f10;
                float f12 = i9;
                float f13 = height;
                float f14 = f12 / f13;
                if (f11 > f14) {
                    iCeil = (int) Math.ceil(f13 * (f14 / f11));
                    i6 = (height - iCeil) / 2;
                    f14 = f12 / iCeil;
                    f7 = f11;
                    i5 = width;
                } else {
                    int iCeil2 = (int) Math.ceil(f10 * (f11 / f14));
                    f7 = f9 / iCeil2;
                    iCeil = height;
                    i7 = (width - iCeil2) / 2;
                    i5 = iCeil2;
                    i6 = 0;
                }
                if (t(z, width, height, i8, i9)) {
                    matrix.preScale(f7, f14);
                }
                i4 = i6;
                i2 = i5;
                i3 = iCeil;
            } else {
                if (rVar.k) {
                    float f15 = i8 / width;
                    float f16 = i9 / height;
                    if (f15 >= f16) {
                        f15 = f16;
                    }
                    if (t(z, width, height, i8, i9)) {
                        matrix.preScale(f15, f15);
                    }
                } else if ((i8 != 0 || i9 != 0) && (i8 != width || i9 != height)) {
                    if (i8 != 0) {
                        f3 = i8;
                        f4 = width;
                    } else {
                        f3 = i9;
                        f4 = height;
                    }
                    float f17 = f3 / f4;
                    if (i9 != 0) {
                        f5 = i9;
                        f6 = height;
                    } else {
                        f5 = i8;
                        f6 = width;
                    }
                    float f18 = f5 / f6;
                    if (t(z, width, height, i8, i9)) {
                        matrix.preScale(f17, f18);
                    }
                }
                i2 = width;
                i3 = height;
                i4 = 0;
            }
        } else {
            i2 = width;
            i3 = height;
            i4 = 0;
        }
        if (i != 0) {
            matrix.preRotate(i);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i7, i4, i2, i3, matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    static void x(r rVar) {
        String strA = rVar.a();
        StringBuilder sb = f5198u.get();
        sb.ensureCapacity(strA.length() + 8);
        sb.replace(8, sb.length(), strA);
        Thread.currentThread().setName(sb.toString());
    }

    void b(com.squareup.picasso.a aVar) {
        boolean z = this.f5199b.n;
        r rVar = aVar.f5193b;
        if (this.k == null) {
            this.k = aVar;
            if (z) {
                List<com.squareup.picasso.a> list = this.l;
                if (list == null || list.isEmpty()) {
                    b0.v("Hunter", "joined", rVar.d(), "to empty hunter");
                    return;
                } else {
                    b0.v("Hunter", "joined", rVar.d(), b0.m(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.l == null) {
            this.l = new ArrayList(3);
        }
        this.l.add(aVar);
        if (z) {
            b0.v("Hunter", "joined", rVar.d(), b0.m(this, "to "));
        }
        Picasso.Priority priorityH = aVar.h();
        if (priorityH.ordinal() > this.s.ordinal()) {
            this.s = priorityH;
        }
    }

    boolean c() {
        Future<?> future;
        if (this.k != null) {
            return false;
        }
        List<com.squareup.picasso.a> list = this.l;
        return (list == null || list.isEmpty()) && (future = this.n) != null && future.cancel(false);
    }

    void f(com.squareup.picasso.a aVar) {
        boolean zRemove;
        if (this.k == aVar) {
            this.k = null;
            zRemove = true;
        } else {
            List<com.squareup.picasso.a> list = this.l;
            zRemove = list != null ? list.remove(aVar) : false;
        }
        if (zRemove && aVar.h() == this.s) {
            this.s = d();
        }
        if (this.f5199b.n) {
            b0.v("Hunter", "removed", aVar.f5193b.d(), b0.m(this, "from "));
        }
    }

    com.squareup.picasso.a h() {
        return this.k;
    }

    List<com.squareup.picasso.a> i() {
        return this.l;
    }

    r j() {
        return this.g;
    }

    Exception k() {
        return this.p;
    }

    String l() {
        return this.f;
    }

    Picasso.LoadedFrom m() {
        return this.o;
    }

    int n() {
        return this.h;
    }

    Picasso o() {
        return this.f5199b;
    }

    Picasso.Priority p() {
        return this.s;
    }

    Bitmap q() {
        return this.m;
    }

    Bitmap r() throws IOException {
        Bitmap bitmapW;
        if (MemoryPolicy.shouldReadFromMemoryCache(this.h)) {
            bitmapW = this.d.a(this.f);
            if (bitmapW != null) {
                this.f5200e.d();
                this.o = Picasso.LoadedFrom.MEMORY;
                if (this.f5199b.n) {
                    b0.v("Hunter", "decoded", this.g.d(), "from cache");
                }
                return bitmapW;
            }
        } else {
            bitmapW = null;
        }
        this.g.c = this.r == 0 ? NetworkPolicy.OFFLINE.index : this.i;
        t.a aVarF = this.j.f(this.g, this.i);
        if (aVarF != null) {
            this.o = aVarF.c();
            this.q = aVarF.b();
            bitmapW = aVarF.a();
            if (bitmapW == null) {
                InputStream inputStreamD = aVarF.d();
                try {
                    Bitmap bitmapE = e(inputStreamD, this.g);
                    b0.e(inputStreamD);
                    bitmapW = bitmapE;
                } catch (Throwable th) {
                    b0.e(inputStreamD);
                    throw th;
                }
            }
        }
        if (bitmapW != null) {
            if (this.f5199b.n) {
                b0.u("Hunter", "decoded", this.g.d());
            }
            this.f5200e.b(bitmapW);
            if (this.g.f() || this.q != 0) {
                synchronized (f5197t) {
                    if (this.g.e() || this.q != 0) {
                        bitmapW = w(this.g, bitmapW, this.q);
                        if (this.f5199b.n) {
                            b0.u("Hunter", "transformed", this.g.d());
                        }
                    }
                    if (this.g.b()) {
                        bitmapW = a(this.g.g, bitmapW);
                        if (this.f5199b.n) {
                            b0.v("Hunter", "transformed", this.g.d(), "from custom transformations");
                        }
                    }
                }
                if (bitmapW != null) {
                    this.f5200e.c(bitmapW);
                }
            }
        }
        return bitmapW;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        x(this.g);
                        if (this.f5199b.n) {
                            b0.u("Hunter", "executing", b0.l(this));
                        }
                        Bitmap bitmapR = r();
                        this.m = bitmapR;
                        if (bitmapR == null) {
                            this.c.e(this);
                        } else {
                            this.c.d(this);
                        }
                    } catch (IOException e2) {
                        this.p = e2;
                        this.c.g(this);
                    }
                } catch (Downloader.ResponseException e3) {
                    if (!e3.a || e3.f5185b != 504) {
                        this.p = e3;
                    }
                    this.c.e(this);
                } catch (n.a e4) {
                    this.p = e4;
                    this.c.g(this);
                }
            } catch (Exception e5) {
                this.p = e5;
                this.c.e(this);
            } catch (OutOfMemoryError e6) {
                StringWriter stringWriter = new StringWriter();
                this.f5200e.a().a(new PrintWriter(stringWriter));
                this.p = new RuntimeException(stringWriter.toString(), e6);
                this.c.e(this);
            }
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    boolean s() {
        Future<?> future = this.n;
        return future != null && future.isCancelled();
    }

    boolean u(boolean z, NetworkInfo networkInfo) {
        if (!(this.r > 0)) {
            return false;
        }
        this.r--;
        return this.j.h(z, networkInfo);
    }

    boolean v() {
        return this.j.i();
    }
}
