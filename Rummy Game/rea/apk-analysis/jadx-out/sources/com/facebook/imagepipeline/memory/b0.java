package com.facebook.imagepipeline.memory;

/* JADX INFO: compiled from: PoolConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 {
    private final d0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f2862b;
    private final d0 c;
    private final com.facebook.common.memory.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f2863e;
    private final e0 f;
    private final d0 g;
    private final e0 h;
    private final String i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;

    /* JADX INFO: compiled from: PoolConfig.java */
    public static class b {
        private d0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e0 f2864b;
        private d0 c;
        private com.facebook.common.memory.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d0 f2865e;
        private e0 f;
        private d0 g;
        private e0 h;
        private String i;
        private int j;
        private int k;
        private boolean l;
        public boolean m;

        public b0 m() {
            return new b0(this);
        }

        private b() {
        }
    }

    public static b n() {
        return new b();
    }

    public int a() {
        return this.k;
    }

    public int b() {
        return this.j;
    }

    public d0 c() {
        return this.a;
    }

    public e0 d() {
        return this.f2862b;
    }

    public String e() {
        return this.i;
    }

    public d0 f() {
        return this.c;
    }

    public d0 g() {
        return this.f2863e;
    }

    public e0 h() {
        return this.f;
    }

    public com.facebook.common.memory.c i() {
        return this.d;
    }

    public d0 j() {
        return this.g;
    }

    public e0 k() {
        return this.h;
    }

    public boolean l() {
        return this.m;
    }

    public boolean m() {
        return this.l;
    }

    private b0(b bVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("PoolConfig()");
        }
        this.a = bVar.a == null ? j.a() : bVar.a;
        this.f2862b = bVar.f2864b == null ? y.h() : bVar.f2864b;
        this.c = bVar.c == null ? l.b() : bVar.c;
        this.d = bVar.d == null ? com.facebook.common.memory.d.b() : bVar.d;
        this.f2863e = bVar.f2865e == null ? m.a() : bVar.f2865e;
        this.f = bVar.f == null ? y.h() : bVar.f;
        this.g = bVar.g == null ? k.a() : bVar.g;
        this.h = bVar.h == null ? y.h() : bVar.h;
        this.i = bVar.i == null ? "legacy" : bVar.i;
        this.j = bVar.j;
        this.k = bVar.k > 0 ? bVar.k : 4194304;
        this.l = bVar.l;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        this.m = bVar.m;
    }
}
