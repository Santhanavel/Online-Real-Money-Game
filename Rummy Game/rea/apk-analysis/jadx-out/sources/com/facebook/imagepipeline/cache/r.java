package com.facebook.imagepipeline.cache;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: LruCountingMemoryCache.java */
/* JADX INFO: loaded from: classes.dex */
public class r<K, V> implements i<K, V>, s<K, V> {
    private final i.b<K> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final h<K, i.a<K, V>> f2826b;
    final h<K, i.a<K, V>> c;
    private final y<V> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p1.b.d.c.n<t> f2827e;
    protected t f;
    private long g;

    /* JADX INFO: compiled from: LruCountingMemoryCache.java */
    class a implements y<i.a<K, V>> {
        final /* synthetic */ y a;

        a(r rVar, y yVar) {
            this.a = yVar;
        }

        @Override // com.facebook.imagepipeline.cache.y
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(i.a<K, V> aVar) {
            return this.a.a(aVar.f2822b.l());
        }
    }

    /* JADX INFO: compiled from: LruCountingMemoryCache.java */
    class b implements com.facebook.common.references.h<V> {
        final /* synthetic */ i.a a;

        b(i.a aVar) {
            this.a = aVar;
        }

        @Override // com.facebook.common.references.h
        public void a(V v) {
            r.this.x(this.a);
        }
    }

    public r(y<V> yVar, s.a aVar, p1.b.d.c.n<t> nVar, i.b<K> bVar) {
        new WeakHashMap();
        this.d = yVar;
        this.f2826b = new h<>(z(yVar));
        this.c = new h<>(z(yVar));
        this.f2827e = nVar;
        t tVar = nVar.get();
        p1.b.d.c.k.h(tVar, "mMemoryCacheParamsSupplier returned null");
        this.f = tVar;
        this.g = SystemClock.uptimeMillis();
        this.a = bVar;
    }

    private synchronized boolean h(V v) {
        int iA;
        iA = this.d.a(v);
        return iA <= this.f.f2830e && j() <= this.f.f2829b - 1 && k() <= this.f.a - iA;
    }

    private synchronized void i(i.a<K, V> aVar) {
        p1.b.d.c.k.g(aVar);
        p1.b.d.c.k.i(aVar.c > 0);
        aVar.c--;
    }

    private synchronized void l(i.a<K, V> aVar) {
        p1.b.d.c.k.g(aVar);
        p1.b.d.c.k.i(!aVar.d);
        aVar.c++;
    }

    private synchronized void m(i.a<K, V> aVar) {
        p1.b.d.c.k.g(aVar);
        p1.b.d.c.k.i(!aVar.d);
        aVar.d = true;
    }

    private synchronized void n(ArrayList<i.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<i.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                m(it.next());
            }
        }
    }

    private synchronized boolean o(i.a<K, V> aVar) {
        if (aVar.d || aVar.c != 0) {
            return false;
        }
        this.f2826b.g(aVar.a, aVar);
        return true;
    }

    private void p(ArrayList<i.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<i.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                com.facebook.common.references.a.g(w(it.next()));
            }
        }
    }

    private static <K, V> void r(i.a<K, V> aVar) {
        i.b<K> bVar;
        if (aVar == null || (bVar = aVar.f2823e) == null) {
            return;
        }
        bVar.a(aVar.a, true);
    }

    private static <K, V> void s(i.a<K, V> aVar) {
        i.b<K> bVar;
        if (aVar == null || (bVar = aVar.f2823e) == null) {
            return;
        }
        bVar.a(aVar.a, false);
    }

    private void t(ArrayList<i.a<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<i.a<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                s(it.next());
            }
        }
    }

    private synchronized void u() {
        if (this.g + this.f.f > SystemClock.uptimeMillis()) {
            return;
        }
        this.g = SystemClock.uptimeMillis();
        t tVar = this.f2827e.get();
        p1.b.d.c.k.h(tVar, "mMemoryCacheParamsSupplier returned null");
        this.f = tVar;
    }

    private synchronized com.facebook.common.references.a<V> v(i.a<K, V> aVar) {
        l(aVar);
        return com.facebook.common.references.a.z(aVar.f2822b.l(), new b(aVar));
    }

    private synchronized com.facebook.common.references.a<V> w(i.a<K, V> aVar) {
        p1.b.d.c.k.g(aVar);
        return (aVar.d && aVar.c == 0) ? aVar.f2822b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(i.a<K, V> aVar) {
        boolean zO;
        com.facebook.common.references.a<V> aVarW;
        p1.b.d.c.k.g(aVar);
        synchronized (this) {
            i(aVar);
            zO = o(aVar);
            aVarW = w(aVar);
        }
        com.facebook.common.references.a.g(aVarW);
        if (!zO) {
            aVar = null;
        }
        r(aVar);
        u();
        q();
    }

    private synchronized ArrayList<i.a<K, V>> y(int i, int i2) {
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        if (this.f2826b.b() <= iMax && this.f2826b.e() <= iMax2) {
            return null;
        }
        ArrayList<i.a<K, V>> arrayList = new ArrayList<>();
        while (true) {
            if (this.f2826b.b() <= iMax && this.f2826b.e() <= iMax2) {
                return arrayList;
            }
            K kC = this.f2826b.c();
            if (kC == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f2826b.b()), Integer.valueOf(this.f2826b.e())));
            }
            this.f2826b.h(kC);
            arrayList.add(this.c.h(kC));
        }
    }

    private y<i.a<K, V>> z(y<V> yVar) {
        return new a(this, yVar);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public void b(K k) {
        p1.b.d.c.k.g(k);
        synchronized (this) {
            i.a<K, V> aVarH = this.f2826b.h(k);
            if (aVarH != null) {
                this.f2826b.g(k, aVarH);
            }
        }
    }

    @Override // com.facebook.imagepipeline.cache.s
    public com.facebook.common.references.a<V> c(K k, com.facebook.common.references.a<V> aVar) {
        return g(k, aVar, this.a);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public int d(p1.b.d.c.l<K> lVar) {
        ArrayList<i.a<K, V>> arrayListI;
        ArrayList<i.a<K, V>> arrayListI2;
        synchronized (this) {
            arrayListI = this.f2826b.i(lVar);
            arrayListI2 = this.c.i(lVar);
            n(arrayListI2);
        }
        p(arrayListI2);
        t(arrayListI);
        u();
        q();
        return arrayListI2.size();
    }

    @Override // com.facebook.imagepipeline.cache.s
    public synchronized boolean e(p1.b.d.c.l<K> lVar) {
        return !this.c.d(lVar).isEmpty();
    }

    public com.facebook.common.references.a<V> g(K k, com.facebook.common.references.a<V> aVar, i.b<K> bVar) {
        i.a<K, V> aVarH;
        com.facebook.common.references.a<V> aVarV;
        com.facebook.common.references.a<V> aVarW;
        p1.b.d.c.k.g(k);
        p1.b.d.c.k.g(aVar);
        u();
        synchronized (this) {
            aVarH = this.f2826b.h(k);
            i.a<K, V> aVarH2 = this.c.h(k);
            aVarV = null;
            if (aVarH2 != null) {
                m(aVarH2);
                aVarW = w(aVarH2);
            } else {
                aVarW = null;
            }
            if (h(aVar.l())) {
                i.a<K, V> aVarA = i.a.a(k, aVar, bVar);
                this.c.g(k, aVarA);
                aVarV = v(aVarA);
            }
        }
        com.facebook.common.references.a.g(aVarW);
        s(aVarH);
        q();
        return aVarV;
    }

    @Override // com.facebook.imagepipeline.cache.s
    public com.facebook.common.references.a<V> get(K k) {
        i.a<K, V> aVarH;
        com.facebook.common.references.a<V> aVarV;
        p1.b.d.c.k.g(k);
        synchronized (this) {
            aVarH = this.f2826b.h(k);
            i.a<K, V> aVarA = this.c.a(k);
            aVarV = aVarA != null ? v(aVarA) : null;
        }
        s(aVarH);
        u();
        q();
        return aVarV;
    }

    public synchronized int j() {
        return this.c.b() - this.f2826b.b();
    }

    public synchronized int k() {
        return this.c.e() - this.f2826b.e();
    }

    public void q() {
        ArrayList<i.a<K, V>> arrayListY;
        synchronized (this) {
            arrayListY = y(Math.min(this.f.d, this.f.f2829b - j()), Math.min(this.f.c, this.f.a - k()));
            n(arrayListY);
        }
        p(arrayListY);
        t(arrayListY);
    }
}
