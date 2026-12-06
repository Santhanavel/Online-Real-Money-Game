package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements l, com.bumptech.glide.load.engine.z.h.a, o.a {
    private static final boolean i = Log.isLoggable("Engine", 2);
    private final q a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2260b;
    private final com.bumptech.glide.load.engine.z.h c;
    private final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f2261e;
    private final c f;
    private final a g;
    private final com.bumptech.glide.load.engine.a h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {
        final DecodeJob.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.core.util.e<DecodeJob<?>> f2262b = com.bumptech.glide.p.l.a.d(150, new C0124a());
        private int c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0124a implements com.bumptech.glide.p.l.a.d<DecodeJob<?>> {
            C0124a() {
            }

            @Override // com.bumptech.glide.p.l.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.a, aVar.f2262b);
            }
        }

        a(DecodeJob.e eVar) {
            this.a = eVar;
        }

        <R> DecodeJob<R> a(com.bumptech.glide.e eVar, Object obj, m mVar, com.bumptech.glide.load.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.f fVar, DecodeJob.b<R> bVar) {
            DecodeJob decodeJobB = this.f2262b.b();
            com.bumptech.glide.p.j.d(decodeJobB);
            DecodeJob decodeJob = decodeJobB;
            int i3 = this.c;
            this.c = i3 + 1;
            decodeJob.n(eVar, obj, mVar, cVar, i, i2, cls, cls2, priority, iVar, map, z, z2, z3, fVar, bVar, i3);
            return decodeJob;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {
        final com.bumptech.glide.load.engine.a0.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.engine.a0.a f2263b;
        final com.bumptech.glide.load.engine.a0.a c;
        final com.bumptech.glide.load.engine.a0.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l f2264e;
        final o.a f;
        final androidx.core.util.e<k<?>> g = com.bumptech.glide.p.l.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements com.bumptech.glide.p.l.a.d<k<?>> {
            a() {
            }

            @Override // com.bumptech.glide.p.l.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k<?> create() {
                b bVar = b.this;
                return new k<>(bVar.a, bVar.f2263b, bVar.c, bVar.d, bVar.f2264e, bVar.f, bVar.g);
            }
        }

        b(com.bumptech.glide.load.engine.a0.a aVar, com.bumptech.glide.load.engine.a0.a aVar2, com.bumptech.glide.load.engine.a0.a aVar3, com.bumptech.glide.load.engine.a0.a aVar4, l lVar, o.a aVar5) {
            this.a = aVar;
            this.f2263b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.f2264e = lVar;
            this.f = aVar5;
        }

        <R> k<R> a(com.bumptech.glide.load.c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
            k kVarB = this.g.b();
            com.bumptech.glide.p.j.d(kVarB);
            k kVar = kVarB;
            kVar.l(cVar, z, z2, z3, z4);
            return kVar;
        }

        void b() {
            com.bumptech.glide.p.e.c(this.a);
            com.bumptech.glide.p.e.c(this.f2263b);
            com.bumptech.glide.p.e.c(this.c);
            com.bumptech.glide.p.e.c(this.d);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements DecodeJob.e {
        private final com.bumptech.glide.load.engine.z.a.InterfaceC0125a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.z.a f2265b;

        c(com.bumptech.glide.load.engine.z.a.InterfaceC0125a interfaceC0125a) {
            this.a = interfaceC0125a;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public com.bumptech.glide.load.engine.z.a a() {
            if (this.f2265b == null) {
                synchronized (this) {
                    if (this.f2265b == null) {
                        this.f2265b = this.a.F();
                    }
                    if (this.f2265b == null) {
                        this.f2265b = new com.bumptech.glide.load.engine.z.b();
                    }
                }
            }
            return this.f2265b;
        }

        synchronized void b() {
            if (this.f2265b == null) {
                return;
            }
            this.f2265b.clear();
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {
        private final k<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.h f2266b;

        d(com.bumptech.glide.request.h hVar, k<?> kVar) {
            this.f2266b = hVar;
            this.a = kVar;
        }

        public void a() {
            synchronized (j.this) {
                this.a.r(this.f2266b);
            }
        }
    }

    public j(com.bumptech.glide.load.engine.z.h hVar, com.bumptech.glide.load.engine.z.a.InterfaceC0125a interfaceC0125a, com.bumptech.glide.load.engine.a0.a aVar, com.bumptech.glide.load.engine.a0.a aVar2, com.bumptech.glide.load.engine.a0.a aVar3, com.bumptech.glide.load.engine.a0.a aVar4, boolean z) {
        this(hVar, interfaceC0125a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private o<?> f(com.bumptech.glide.load.c cVar) {
        t<?> tVarD = this.c.d(cVar);
        if (tVarD == null) {
            return null;
        }
        return tVarD instanceof o ? (o) tVarD : new o<>(tVarD, true, true, cVar, this);
    }

    private o<?> h(com.bumptech.glide.load.c cVar) {
        o<?> oVarE = this.h.e(cVar);
        if (oVarE != null) {
            oVarE.a();
        }
        return oVarE;
    }

    private o<?> i(com.bumptech.glide.load.c cVar) {
        o<?> oVarF = f(cVar);
        if (oVarF != null) {
            oVarF.a();
            this.h.a(cVar, oVarF);
        }
        return oVarF;
    }

    private o<?> j(m mVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        o<?> oVarH = h(mVar);
        if (oVarH != null) {
            if (i) {
                k("Loaded resource from active resources", j, mVar);
            }
            return oVarH;
        }
        o<?> oVarI = i(mVar);
        if (oVarI == null) {
            return null;
        }
        if (i) {
            k("Loaded resource from cache", j, mVar);
        }
        return oVarI;
    }

    private static void k(String str, long j, com.bumptech.glide.load.c cVar) {
        Log.v("Engine", str + " in " + com.bumptech.glide.p.f.a(j) + "ms, key: " + cVar);
    }

    private <R> d n(com.bumptech.glide.e eVar, Object obj, com.bumptech.glide.load.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, com.bumptech.glide.load.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor, m mVar, long j) {
        k<?> kVarA = this.a.a(mVar, z6);
        if (kVarA != null) {
            kVarA.b(hVar, executor);
            if (i) {
                k("Added to existing load", j, mVar);
            }
            return new d(hVar, kVarA);
        }
        k<R> kVarA2 = this.d.a(mVar, z3, z4, z5, z6);
        DecodeJob<R> decodeJobA = this.g.a(eVar, obj, mVar, cVar, i2, i3, cls, cls2, priority, iVar, map, z, z2, z6, fVar, kVarA2);
        this.a.c(mVar, kVarA2);
        kVarA2.b(hVar, executor);
        kVarA2.s(decodeJobA);
        if (i) {
            k("Started new load", j, mVar);
        }
        return new d(hVar, kVarA2);
    }

    @Override // com.bumptech.glide.load.engine.z.h.a
    public void a(t<?> tVar) {
        this.f2261e.a(tVar, true);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void b(k<?> kVar, com.bumptech.glide.load.c cVar, o<?> oVar) {
        if (oVar != null) {
            if (oVar.e()) {
                this.h.a(cVar, oVar);
            }
        }
        this.a.d(cVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void c(k<?> kVar, com.bumptech.glide.load.c cVar) {
        this.a.d(cVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.o.a
    public void d(com.bumptech.glide.load.c cVar, o<?> oVar) {
        this.h.d(cVar);
        if (oVar.e()) {
            this.c.c(cVar, oVar);
        } else {
            this.f2261e.a(oVar, false);
        }
    }

    public void e() {
        this.f.a().clear();
    }

    public <R> d g(com.bumptech.glide.e eVar, Object obj, com.bumptech.glide.load.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, com.bumptech.glide.load.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor) {
        long jB = i ? com.bumptech.glide.p.f.b() : 0L;
        m mVarA = this.f2260b.a(obj, cVar, i2, i3, map, cls, cls2, fVar);
        synchronized (this) {
            o<?> oVarJ = j(mVarA, z3, jB);
            if (oVarJ == null) {
                return n(eVar, obj, cVar, i2, i3, cls, cls2, priority, iVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, mVarA, jB);
            }
            hVar.c(oVarJ, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void l(t<?> tVar) {
        if (!(tVar instanceof o)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((o) tVar).f();
    }

    public void m() {
        this.d.b();
        this.f.b();
        this.h.g();
    }

    j(com.bumptech.glide.load.engine.z.h hVar, com.bumptech.glide.load.engine.z.a.InterfaceC0125a interfaceC0125a, com.bumptech.glide.load.engine.a0.a aVar, com.bumptech.glide.load.engine.a0.a aVar2, com.bumptech.glide.load.engine.a0.a aVar3, com.bumptech.glide.load.engine.a0.a aVar4, q qVar, n nVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, w wVar, boolean z) {
        this.c = hVar;
        this.f = new c(interfaceC0125a);
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z) : aVar5;
        this.h = aVar7;
        aVar7.f(this);
        this.f2260b = nVar == null ? new n() : nVar;
        this.a = qVar == null ? new q() : qVar;
        this.d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.g = aVar6 == null ? new a(this.f) : aVar6;
        this.f2261e = wVar == null ? new w() : wVar;
        hVar.e(this);
    }
}
