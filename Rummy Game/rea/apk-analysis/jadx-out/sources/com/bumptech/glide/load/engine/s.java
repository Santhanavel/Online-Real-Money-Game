package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes.dex */
final class s<Z> implements t<Z>, com.bumptech.glide.p.l.a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final androidx.core.util.e<s<?>> f2280e = com.bumptech.glide.p.l.a.d(20, new a());
    private final com.bumptech.glide.p.l.c a = com.bumptech.glide.p.l.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t<Z> f2281b;
    private boolean c;
    private boolean d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements com.bumptech.glide.p.l.a.d<s<?>> {
        a() {
        }

        @Override // com.bumptech.glide.p.l.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s<?> create() {
            return new s<>();
        }
    }

    s() {
    }

    private void a(t<Z> tVar) {
        this.d = false;
        this.c = true;
        this.f2281b = tVar;
    }

    static <Z> s<Z> d(t<Z> tVar) {
        s sVarB = f2280e.b();
        com.bumptech.glide.p.j.d(sVarB);
        s sVar = sVarB;
        sVar.a(tVar);
        return sVar;
    }

    private void f() {
        this.f2281b = null;
        f2280e.a(this);
    }

    @Override // com.bumptech.glide.load.engine.t
    public int b() {
        return this.f2281b.b();
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Z> c() {
        return this.f2281b.c();
    }

    @Override // com.bumptech.glide.p.l.a.f
    public com.bumptech.glide.p.l.c e() {
        return this.a;
    }

    synchronized void g() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    public Z get() {
        return this.f2281b.get();
    }

    @Override // com.bumptech.glide.load.engine.t
    public synchronized void recycle() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.f2281b.recycle();
            f();
        }
    }
}
