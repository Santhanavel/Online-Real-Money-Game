package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes.dex */
class k<R> implements DecodeJob.b<R>, com.bumptech.glide.p.l.a.f {
    private static final c z = new c();
    final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.p.l.c f2267b;
    private final o.a c;
    private final androidx.core.util.e<k<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f2268e;
    private final l f;
    private final com.bumptech.glide.load.engine.a0.a g;
    private final com.bumptech.glide.load.engine.a0.a h;
    private final com.bumptech.glide.load.engine.a0.a i;
    private final com.bumptech.glide.load.engine.a0.a j;
    private final AtomicInteger k;
    private com.bumptech.glide.load.c l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private t<?> q;
    DataSource r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    GlideException f2269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2270u;
    o<?> v;
    private DecodeJob<R> w;
    private volatile boolean x;
    private boolean y;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {
        private final com.bumptech.glide.request.h a;

        a(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.h()) {
                synchronized (k.this) {
                    if (k.this.a.b(this.a)) {
                        k.this.f(this.a);
                    }
                    k.this.i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {
        private final com.bumptech.glide.request.h a;

        b(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.h()) {
                synchronized (k.this) {
                    if (k.this.a.b(this.a)) {
                        k.this.v.a();
                        k.this.g(this.a);
                        k.this.r(this.a);
                    }
                    k.this.i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static class c {
        c() {
        }

        public <R> o<R> a(t<R> tVar, boolean z, com.bumptech.glide.load.c cVar, o.a aVar) {
            return new o<>(tVar, z, true, cVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {
        final com.bumptech.glide.request.h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f2273b;

        d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.a = hVar;
            this.f2273b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {
        private final List<d> a;

        e() {
            this(new ArrayList(2));
        }

        private static d e(com.bumptech.glide.request.h hVar) {
            return new d(hVar, com.bumptech.glide.p.e.a());
        }

        void a(com.bumptech.glide.request.h hVar, Executor executor) {
            this.a.add(new d(hVar, executor));
        }

        boolean b(com.bumptech.glide.request.h hVar) {
            return this.a.contains(e(hVar));
        }

        void clear() {
            this.a.clear();
        }

        e d() {
            return new e(new ArrayList(this.a));
        }

        void h(com.bumptech.glide.request.h hVar) {
            this.a.remove(e(hVar));
        }

        boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        int size() {
            return this.a.size();
        }

        e(List<d> list) {
            this.a = list;
        }
    }

    k(com.bumptech.glide.load.engine.a0.a aVar, com.bumptech.glide.load.engine.a0.a aVar2, com.bumptech.glide.load.engine.a0.a aVar3, com.bumptech.glide.load.engine.a0.a aVar4, l lVar, o.a aVar5, androidx.core.util.e<k<?>> eVar) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, eVar, z);
    }

    private com.bumptech.glide.load.engine.a0.a j() {
        if (this.n) {
            return this.i;
        }
        return this.o ? this.j : this.h;
    }

    private boolean m() {
        return this.f2270u || this.s || this.x;
    }

    private synchronized void q() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.f2270u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.w(false);
        this.w = null;
        this.f2269t = null;
        this.r = null;
        this.d.a(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.f2269t = glideException;
        }
        n();
    }

    synchronized void b(com.bumptech.glide.request.h hVar, Executor executor) {
        this.f2267b.c();
        this.a.a(hVar, executor);
        boolean z2 = true;
        if (this.s) {
            k(1);
            executor.execute(new b(hVar));
        } else if (this.f2270u) {
            k(1);
            executor.execute(new a(hVar));
        } else {
            if (this.x) {
                z2 = false;
            }
            com.bumptech.glide.p.j.a(z2, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(t<R> tVar, DataSource dataSource, boolean z2) {
        synchronized (this) {
            this.q = tVar;
            this.r = dataSource;
            this.y = z2;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    @Override // com.bumptech.glide.p.l.a.f
    public com.bumptech.glide.p.l.c e() {
        return this.f2267b;
    }

    void f(com.bumptech.glide.request.h hVar) {
        try {
            hVar.a(this.f2269t);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void g(com.bumptech.glide.request.h hVar) {
        try {
            hVar.c(this.v, this.r, this.y);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.b();
        this.f.c(this, this.l);
    }

    void i() {
        o<?> oVar;
        synchronized (this) {
            this.f2267b.c();
            com.bumptech.glide.p.j.a(m(), "Not yet complete!");
            int iDecrementAndGet = this.k.decrementAndGet();
            com.bumptech.glide.p.j.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                oVar = this.v;
                q();
            } else {
                oVar = null;
            }
        }
        if (oVar != null) {
            oVar.f();
        }
    }

    synchronized void k(int i) {
        com.bumptech.glide.p.j.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && this.v != null) {
            this.v.a();
        }
    }

    synchronized k<R> l(com.bumptech.glide.load.c cVar, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = cVar;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        return this;
    }

    void n() {
        synchronized (this) {
            this.f2267b.c();
            if (this.x) {
                q();
                return;
            }
            if (this.a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.f2270u) {
                throw new IllegalStateException("Already failed once");
            }
            this.f2270u = true;
            com.bumptech.glide.load.c cVar = this.l;
            e eVarD = this.a.d();
            k(eVarD.size() + 1);
            this.f.b(this, cVar, null);
            for (d dVar : eVarD) {
                dVar.f2273b.execute(new a(dVar.a));
            }
            i();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            this.f2267b.c();
            if (this.x) {
                this.q.recycle();
                q();
                return;
            }
            if (this.a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.s) {
                throw new IllegalStateException("Already have resource");
            }
            this.v = this.f2268e.a(this.q, this.m, this.l, this.c);
            this.s = true;
            e eVarD = this.a.d();
            k(eVarD.size() + 1);
            this.f.b(this, this.l, this.v);
            for (d dVar : eVarD) {
                dVar.f2273b.execute(new b(dVar.a));
            }
            i();
        }
    }

    boolean p() {
        return this.p;
    }

    synchronized void r(com.bumptech.glide.request.h hVar) {
        this.f2267b.c();
        this.a.h(hVar);
        if (this.a.isEmpty()) {
            h();
            if ((this.s || this.f2270u) && this.k.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        this.w = decodeJob;
        (decodeJob.C() ? this.g : j()).execute(decodeJob);
    }

    k(com.bumptech.glide.load.engine.a0.a aVar, com.bumptech.glide.load.engine.a0.a aVar2, com.bumptech.glide.load.engine.a0.a aVar3, com.bumptech.glide.load.engine.a0.a aVar4, l lVar, o.a aVar5, androidx.core.util.e<k<?>> eVar, c cVar) {
        this.a = new e();
        this.f2267b = com.bumptech.glide.p.l.c.a();
        this.k = new AtomicInteger();
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.j = aVar4;
        this.f = lVar;
        this.c = aVar5;
        this.d = eVar;
        this.f2268e = cVar;
    }
}
