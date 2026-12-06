package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class x implements f, f.a {
    private final g<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f2287b;
    private int c;
    private c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f2288e;
    private volatile com.bumptech.glide.load.j.n.a<?> f;
    private d g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements com.bumptech.glide.load.data.d.a<Object> {
        final /* synthetic */ com.bumptech.glide.load.j.n.a a;

        a(com.bumptech.glide.load.j.n.a aVar) {
            this.a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (x.this.g(this.a)) {
                x.this.i(this.a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void d(Object obj) {
            if (x.this.g(this.a)) {
                x.this.h(this.a, obj);
            }
        }
    }

    x(g<?> gVar, f.a aVar) {
        this.a = gVar;
        this.f2287b = aVar;
    }

    private void e(Object obj) {
        long jB = com.bumptech.glide.p.f.b();
        try {
            com.bumptech.glide.load.a<X> aVarP = this.a.p(obj);
            e eVar = new e(aVarP, obj, this.a.k());
            this.g = new d(this.f.a, this.a.o());
            this.a.d().a(this.g, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.g + ", data: " + obj + ", encoder: " + aVarP + ", duration: " + com.bumptech.glide.p.f.a(jB));
            }
            this.f.c.b();
            this.d = new c(Collections.singletonList(this.f.a), this.a, this);
        } catch (Throwable th) {
            this.f.c.b();
            throw th;
        }
    }

    private boolean f() {
        return this.c < this.a.g().size();
    }

    private void j(com.bumptech.glide.load.j.n.a<?> aVar) {
        this.f.c.f(this.a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(com.bumptech.glide.load.c cVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        this.f2287b.a(cVar, exc, dVar, this.f.c.e());
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        Object obj = this.f2288e;
        if (obj != null) {
            this.f2288e = null;
            e(obj);
        }
        c cVar = this.d;
        if (cVar != null && cVar.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List<com.bumptech.glide.load.j.n.a<?>> listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = listG.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.e()) || this.a.t(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        com.bumptech.glide.load.j.n.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(com.bumptech.glide.load.c cVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, com.bumptech.glide.load.c cVar2) {
        this.f2287b.d(cVar, obj, dVar, this.f.c.e(), cVar);
    }

    boolean g(com.bumptech.glide.load.j.n.a<?> aVar) {
        com.bumptech.glide.load.j.n.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(com.bumptech.glide.load.j.n.a<?> aVar, Object obj) {
        i iVarE = this.a.e();
        if (obj != null && iVarE.c(aVar.c.e())) {
            this.f2288e = obj;
            this.f2287b.c();
        } else {
            f.a aVar2 = this.f2287b;
            com.bumptech.glide.load.c cVar = aVar.a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.c;
            aVar2.d(cVar, obj, dVar, dVar.e(), this.g);
        }
    }

    void i(com.bumptech.glide.load.j.n.a<?> aVar, Exception exc) {
        f.a aVar2 = this.f2287b;
        d dVar = this.g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.c;
        aVar2.a(dVar, exc, dVar2, dVar2.e());
    }
}
