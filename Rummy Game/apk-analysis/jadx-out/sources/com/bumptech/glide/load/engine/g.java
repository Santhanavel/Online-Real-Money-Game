package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class g<Transcode> {
    private final List<com.bumptech.glide.load.j.n.a<?>> a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.load.c> f2255b = new ArrayList();
    private com.bumptech.glide.e c;
    private Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2256e;
    private int f;
    private Class<?> g;
    private DecodeJob.e h;
    private com.bumptech.glide.load.f i;
    private Map<Class<?>, com.bumptech.glide.load.i<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private com.bumptech.glide.load.c n;
    private Priority o;
    private i p;
    private boolean q;
    private boolean r;

    g() {
    }

    void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.f2255b.clear();
        this.m = false;
    }

    com.bumptech.glide.load.engine.y.b b() {
        return this.c.b();
    }

    List<com.bumptech.glide.load.c> c() {
        if (!this.m) {
            this.m = true;
            this.f2255b.clear();
            List<com.bumptech.glide.load.j.n.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                com.bumptech.glide.load.j.n.a<?> aVar = listG.get(i);
                if (!this.f2255b.contains(aVar.a)) {
                    this.f2255b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.f2325b.size(); i2++) {
                    if (!this.f2255b.contains(aVar.f2325b.get(i2))) {
                        this.f2255b.add(aVar.f2325b.get(i2));
                    }
                }
            }
        }
        return this.f2255b;
    }

    com.bumptech.glide.load.engine.z.a d() {
        return this.h.a();
    }

    i e() {
        return this.p;
    }

    int f() {
        return this.f;
    }

    List<com.bumptech.glide.load.j.n.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                com.bumptech.glide.load.j.n.a<?> aVarB = ((com.bumptech.glide.load.j.n) listI.get(i)).b(this.d, this.f2256e, this.f, this.i);
                if (aVarB != null) {
                    this.a.add(aVarB);
                }
            }
        }
        return this.a;
    }

    <Data> r<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    Class<?> i() {
        return this.d.getClass();
    }

    List<com.bumptech.glide.load.j.n<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.c.i().i(file);
    }

    com.bumptech.glide.load.f k() {
        return this.i;
    }

    Priority l() {
        return this.o;
    }

    List<Class<?>> m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    <Z> com.bumptech.glide.load.h<Z> n(t<Z> tVar) {
        return this.c.i().k(tVar);
    }

    com.bumptech.glide.load.c o() {
        return this.n;
    }

    <X> com.bumptech.glide.load.a<X> p(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.c.i().m(x);
    }

    Class<?> q() {
        return this.k;
    }

    <Z> com.bumptech.glide.load.i<Z> r(Class<Z> cls) {
        com.bumptech.glide.load.i<Z> iVar = (com.bumptech.glide.load.i) this.j.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, com.bumptech.glide.load.i<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (com.bumptech.glide.load.i) entry.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return com.bumptech.glide.load.k.c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f2256e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(com.bumptech.glide.e eVar, Object obj, com.bumptech.glide.load.c cVar, int i, int i2, i iVar, Class<?> cls, Class<R> cls2, Priority priority, com.bumptech.glide.load.f fVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, DecodeJob.e eVar2) {
        this.c = eVar;
        this.d = obj;
        this.n = cVar;
        this.f2256e = i;
        this.f = i2;
        this.p = iVar;
        this.g = cls;
        this.h = eVar2;
        this.k = cls2;
        this.o = priority;
        this.i = fVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    boolean v(t<?> tVar) {
        return this.c.i().n(tVar);
    }

    boolean w() {
        return this.r;
    }

    boolean x(com.bumptech.glide.load.c cVar) {
        List<com.bumptech.glide.load.j.n.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }
}
