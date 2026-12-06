package com.facebook.imagepipeline.c;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.s;
import com.facebook.imagepipeline.cache.t;
import com.facebook.imagepipeline.cache.w;
import com.facebook.imagepipeline.memory.b0;
import com.facebook.imagepipeline.memory.c0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.x;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: ImagePipelineConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements j {
    private static c H = new c(null);
    private final k A;
    private final boolean B;
    private final p1.b.c.a C;
    private final com.facebook.imagepipeline.e.a D;
    private final s<com.facebook.cache.common.b, PooledByteBuffer> E;
    private final p1.b.d.b.d F;
    private final com.facebook.imagepipeline.cache.a G;
    private final p1.b.d.c.n<t> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a f2781b;
    private final com.facebook.imagepipeline.cache.i.b<com.facebook.cache.common.b> c;
    private final com.facebook.imagepipeline.cache.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f2782e;
    private final boolean f;
    private final g g;
    private final p1.b.d.c.n<t> h;
    private final f i;
    private final com.facebook.imagepipeline.cache.o j;
    private final com.facebook.imagepipeline.decoder.b k;
    private final com.facebook.imagepipeline.k.d l;
    private final Integer m;
    private final p1.b.d.c.n<Boolean> n;
    private final p1.b.b.a.c o;
    private final com.facebook.common.memory.c p;
    private final int q;
    private final j0 r;
    private final int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c0 f2783t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.facebook.imagepipeline.decoder.d f2784u;
    private final Set<com.facebook.imagepipeline.h.e> v;
    private final Set<com.facebook.imagepipeline.h.d> w;
    private final boolean x;
    private final p1.b.b.a.c y;
    private final com.facebook.imagepipeline.decoder.c z;

    /* JADX INFO: compiled from: ImagePipelineConfig.java */
    class a implements p1.b.d.c.n<Boolean> {
        a(i iVar) {
        }

        @Override // p1.b.d.c.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: ImagePipelineConfig.java */
    public static class b {
        private com.facebook.imagepipeline.decoder.c A;
        private int B;
        private final k.b C;
        private boolean D;
        private p1.b.c.a E;
        private com.facebook.imagepipeline.e.a F;
        private s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> G;
        private s<com.facebook.cache.common.b, PooledByteBuffer> H;
        private p1.b.d.b.d I;
        private com.facebook.imagepipeline.cache.a J;
        private Bitmap.Config a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p1.b.d.c.n<t> f2785b;
        private com.facebook.imagepipeline.cache.i.b<com.facebook.cache.common.b> c;
        private s.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.facebook.imagepipeline.cache.f f2786e;
        private final Context f;
        private boolean g;
        private p1.b.d.c.n<t> h;
        private f i;
        private com.facebook.imagepipeline.cache.o j;
        private com.facebook.imagepipeline.decoder.b k;
        private com.facebook.imagepipeline.k.d l;
        private Integer m;
        private p1.b.d.c.n<Boolean> n;
        private p1.b.b.a.c o;
        private com.facebook.common.memory.c p;
        private Integer q;
        private j0 r;
        private com.facebook.imagepipeline.b.f s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private c0 f2787t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private com.facebook.imagepipeline.decoder.d f2788u;
        private Set<com.facebook.imagepipeline.h.e> v;
        private Set<com.facebook.imagepipeline.h.d> w;
        private boolean x;
        private p1.b.b.a.c y;
        private g z;

        /* synthetic */ b(Context context, a aVar) {
            this(context);
        }

        public i K() {
            return new i(this, null);
        }

        public b L(boolean z) {
            this.g = z;
            return this;
        }

        public b M(j0 j0Var) {
            this.r = j0Var;
            return this;
        }

        public b N(Set<com.facebook.imagepipeline.h.e> set) {
            this.v = set;
            return this;
        }

        private b(Context context) {
            this.g = false;
            this.m = null;
            this.q = null;
            this.x = true;
            this.B = -1;
            this.C = new k.b(this);
            this.D = true;
            this.F = new com.facebook.imagepipeline.e.b();
            p1.b.d.c.k.g(context);
            this.f = context;
        }
    }

    /* JADX INFO: compiled from: ImagePipelineConfig.java */
    public static class c {
        private boolean a;

        /* synthetic */ c(a aVar) {
            this();
        }

        public boolean a() {
            return this.a;
        }

        private c() {
            this.a = false;
        }
    }

    /* synthetic */ i(b bVar, a aVar) {
        this(bVar);
    }

    public static c F() {
        return H;
    }

    private static p1.b.b.a.c G(Context context) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("DiskCacheConfig.getDefaultMainDiskCacheConfig");
            }
            return p1.b.b.a.c.m(context).n();
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    private static com.facebook.imagepipeline.k.d H(b bVar) {
        if (bVar.l != null && bVar.m != null) {
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }
        if (bVar.l != null) {
            return bVar.l;
        }
        return null;
    }

    private static int I(b bVar, k kVar) {
        if (bVar.q != null) {
            return bVar.q.intValue();
        }
        if (kVar.g() == 2 && Build.VERSION.SDK_INT >= 27) {
            return 2;
        }
        if (kVar.g() == 1) {
            return 1;
        }
        if (kVar.g() == 0) {
        }
        return 0;
    }

    public static b J(Context context) {
        return new b(context, null);
    }

    private static void K(p1.b.d.g.b bVar, k kVar, p1.b.d.g.a aVar) {
        p1.b.d.g.c.f6934b = bVar;
        p1.b.d.g.b.a aVarN = kVar.n();
        if (aVarN != null) {
            bVar.b(aVarN);
        }
        if (aVar != null) {
            bVar.a(aVar);
        }
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.d.c.n<t> A() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.decoder.b B() {
        return this.k;
    }

    @Override // com.facebook.imagepipeline.c.j
    public k C() {
        return this.A;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.d.c.n<t> D() {
        return this.h;
    }

    @Override // com.facebook.imagepipeline.c.j
    public f E() {
        return this.i;
    }

    @Override // com.facebook.imagepipeline.c.j
    public c0 a() {
        return this.f2783t;
    }

    @Override // com.facebook.imagepipeline.c.j
    public Set<com.facebook.imagepipeline.h.d> b() {
        return Collections.unmodifiableSet(this.w);
    }

    @Override // com.facebook.imagepipeline.c.j
    public int c() {
        return this.q;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.d.c.n<Boolean> d() {
        return this.n;
    }

    @Override // com.facebook.imagepipeline.c.j
    public g e() {
        return this.g;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.e.a f() {
        return this.D;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.cache.a g() {
        return this.G;
    }

    @Override // com.facebook.imagepipeline.c.j
    public Context getContext() {
        return this.f2782e;
    }

    @Override // com.facebook.imagepipeline.c.j
    public j0 h() {
        return this.r;
    }

    @Override // com.facebook.imagepipeline.c.j
    public s<com.facebook.cache.common.b, PooledByteBuffer> i() {
        return this.E;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.b.a.c j() {
        return this.o;
    }

    @Override // com.facebook.imagepipeline.c.j
    public Set<com.facebook.imagepipeline.h.e> k() {
        return Collections.unmodifiableSet(this.v);
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.cache.f l() {
        return this.d;
    }

    @Override // com.facebook.imagepipeline.c.j
    public boolean m() {
        return this.x;
    }

    @Override // com.facebook.imagepipeline.c.j
    public s.a n() {
        return this.f2781b;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.decoder.d o() {
        return this.f2784u;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.b.a.c p() {
        return this.y;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.cache.o q() {
        return this.j;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.cache.i.b<com.facebook.cache.common.b> r() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.c.j
    public boolean s() {
        return this.f;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.d.b.d t() {
        return this.F;
    }

    @Override // com.facebook.imagepipeline.c.j
    public Integer u() {
        return this.m;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.k.d v() {
        return this.l;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.common.memory.c w() {
        return this.p;
    }

    @Override // com.facebook.imagepipeline.c.j
    public com.facebook.imagepipeline.decoder.c x() {
        return this.z;
    }

    @Override // com.facebook.imagepipeline.c.j
    public boolean y() {
        return this.B;
    }

    @Override // com.facebook.imagepipeline.c.j
    public p1.b.c.a z() {
        return this.C;
    }

    private i(b bVar) {
        p1.b.d.c.n<t> jVar;
        p1.b.d.g.b bVarI;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ImagePipelineConfig()");
        }
        this.A = bVar.C.s();
        if (bVar.f2785b == null) {
            Object systemService = bVar.f.getSystemService("activity");
            p1.b.d.c.k.g(systemService);
            jVar = new com.facebook.imagepipeline.cache.j((ActivityManager) systemService);
        } else {
            jVar = bVar.f2785b;
        }
        this.a = jVar;
        this.f2781b = bVar.d == null ? new com.facebook.imagepipeline.cache.c() : bVar.d;
        this.c = bVar.c;
        if (bVar.a == null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
        } else {
            Bitmap.Config unused = bVar.a;
        }
        this.d = bVar.f2786e == null ? com.facebook.imagepipeline.cache.k.f() : bVar.f2786e;
        Context context = bVar.f;
        p1.b.d.c.k.g(context);
        this.f2782e = context;
        this.g = bVar.z == null ? new com.facebook.imagepipeline.c.c(new e()) : bVar.z;
        this.f = bVar.g;
        this.h = bVar.h == null ? new com.facebook.imagepipeline.cache.l() : bVar.h;
        this.j = bVar.j == null ? w.o() : bVar.j;
        this.k = bVar.k;
        this.l = H(bVar);
        this.m = bVar.m;
        this.n = bVar.n == null ? new a(this) : bVar.n;
        this.o = bVar.o == null ? G(bVar.f) : bVar.o;
        this.p = bVar.p == null ? com.facebook.common.memory.d.b() : bVar.p;
        this.q = I(bVar, this.A);
        this.s = bVar.B < 0 ? 30000 : bVar.B;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ImagePipelineConfig->mNetworkFetcher");
        }
        this.r = bVar.r == null ? new x(this.s) : bVar.r;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        com.facebook.imagepipeline.b.f unused2 = bVar.s;
        this.f2783t = bVar.f2787t == null ? new c0(b0.n().m()) : bVar.f2787t;
        this.f2784u = bVar.f2788u == null ? new com.facebook.imagepipeline.decoder.f() : bVar.f2788u;
        this.v = bVar.v == null ? new HashSet<>() : bVar.v;
        this.w = bVar.w == null ? new HashSet<>() : bVar.w;
        this.x = bVar.x;
        this.y = bVar.y == null ? this.o : bVar.y;
        this.z = bVar.A;
        this.i = bVar.i == null ? new com.facebook.imagepipeline.c.b(this.f2783t.e()) : bVar.i;
        this.B = bVar.D;
        this.C = bVar.E;
        this.D = bVar.F;
        s unused3 = bVar.G;
        this.G = bVar.J == null ? new com.facebook.imagepipeline.cache.g() : bVar.J;
        this.E = bVar.H;
        this.F = bVar.I;
        p1.b.d.g.b bVarM = this.A.m();
        if (bVarM != null) {
            K(bVarM, this.A, new com.facebook.imagepipeline.b.d(a()));
        } else if (this.A.y() && p1.b.d.g.c.a && (bVarI = p1.b.d.g.c.i()) != null) {
            K(bVarI, this.A, new com.facebook.imagepipeline.b.d(a()));
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }
}
