package com.facebook.imagepipeline.c;

import android.content.Context;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.s;

/* JADX INFO: compiled from: ImagePipelineExperiments.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private final int A;
    private final boolean B;
    private final boolean C;
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1.b.d.g.b.a f2789b;
    private final boolean c;
    private final p1.b.d.g.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2790e;
    private final boolean f;
    private final int g;
    private final int h;
    private boolean i;
    private final int j;
    private final boolean k;
    private final boolean l;
    private final d m;
    private final p1.b.d.c.n<Boolean> n;
    private final boolean o;
    private final boolean p;
    private final int q;
    private final p1.b.d.c.n<Boolean> r;
    private final boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f2791t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2792u;
    private boolean v;
    private boolean w;
    private final boolean x;
    private final boolean y;
    private final boolean z;

    /* JADX INFO: compiled from: ImagePipelineExperiments.java */
    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p1.b.d.g.b.a f2793b;
        private p1.b.d.g.b d;
        private d m;
        public p1.b.d.c.n<Boolean> n;
        public boolean o;
        public boolean p;
        public int q;
        public boolean s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f2796u;
        public boolean v;
        private boolean a = false;
        private boolean c = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2794e = false;
        private boolean f = false;
        private int g = 0;
        private int h = 0;
        public boolean i = false;
        private int j = 2048;
        private boolean k = false;
        private boolean l = false;
        public p1.b.d.c.n<Boolean> r = p1.b.d.c.o.a(Boolean.FALSE);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f2795t = 0;
        public boolean w = true;
        public boolean x = true;
        private boolean y = false;
        private boolean z = false;
        private int A = 20;
        private boolean B = false;
        private boolean C = false;

        public b(i.b bVar) {
        }

        public k s() {
            return new k(this);
        }
    }

    /* JADX INFO: compiled from: ImagePipelineExperiments.java */
    public static class c implements d {
        @Override // com.facebook.imagepipeline.c.k.d
        public o a(Context context, com.facebook.common.memory.a aVar, com.facebook.imagepipeline.decoder.b bVar, com.facebook.imagepipeline.decoder.d dVar, boolean z, boolean z2, boolean z3, f fVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.j jVar, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, s<com.facebook.cache.common.b, PooledByteBuffer> sVar2, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar2, com.facebook.imagepipeline.b.f fVar3, int i, int i2, boolean z4, int i3, com.facebook.imagepipeline.c.a aVar2, boolean z5, int i4) {
            return new o(context, aVar, bVar, dVar, z, z2, z3, fVar, gVar, sVar, sVar2, eVar, eVar2, fVar2, fVar3, i, i2, z4, i3, aVar2, z5, i4);
        }
    }

    /* JADX INFO: compiled from: ImagePipelineExperiments.java */
    public interface d {
        o a(Context context, com.facebook.common.memory.a aVar, com.facebook.imagepipeline.decoder.b bVar, com.facebook.imagepipeline.decoder.d dVar, boolean z, boolean z2, boolean z3, f fVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.j jVar, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, s<com.facebook.cache.common.b, PooledByteBuffer> sVar2, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar2, com.facebook.imagepipeline.b.f fVar3, int i, int i2, boolean z4, int i3, com.facebook.imagepipeline.c.a aVar2, boolean z5, int i4);
    }

    public boolean A() {
        return this.p;
    }

    public boolean B() {
        return this.f2792u;
    }

    public boolean C() {
        return this.B;
    }

    public boolean a() {
        return this.C;
    }

    public int b() {
        return this.q;
    }

    public boolean c() {
        return this.i;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.j;
    }

    public long g() {
        return this.f2791t;
    }

    public d h() {
        return this.m;
    }

    public p1.b.d.c.n<Boolean> i() {
        return this.r;
    }

    public int j() {
        return this.A;
    }

    public boolean k() {
        return this.f;
    }

    public boolean l() {
        return this.f2790e;
    }

    public p1.b.d.g.b m() {
        return this.d;
    }

    public p1.b.d.g.b.a n() {
        return this.f2789b;
    }

    public boolean o() {
        return this.c;
    }

    public boolean p() {
        return this.z;
    }

    public boolean q() {
        return this.w;
    }

    public boolean r() {
        return this.y;
    }

    public boolean s() {
        return this.x;
    }

    public boolean t() {
        return this.s;
    }

    public boolean u() {
        return this.o;
    }

    public p1.b.d.c.n<Boolean> v() {
        return this.n;
    }

    public boolean w() {
        return this.k;
    }

    public boolean x() {
        return this.l;
    }

    public boolean y() {
        return this.a;
    }

    public boolean z() {
        return this.v;
    }

    private k(b bVar) {
        this.a = bVar.a;
        this.f2789b = bVar.f2793b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.f2790e = bVar.f2794e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
        if (bVar.m == null) {
            this.m = new c();
        } else {
            this.m = bVar.m;
        }
        this.n = bVar.n;
        this.o = bVar.o;
        this.p = bVar.p;
        this.q = bVar.q;
        this.r = bVar.r;
        this.s = bVar.s;
        this.f2791t = bVar.f2795t;
        this.f2792u = bVar.f2796u;
        this.v = bVar.v;
        this.w = bVar.w;
        this.x = bVar.x;
        this.y = bVar.y;
        this.z = bVar.z;
        this.A = bVar.A;
        this.B = bVar.B;
        this.C = bVar.C;
    }
}
