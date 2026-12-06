package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.l.p;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.engine.y.k;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private j c;
    private com.bumptech.glide.load.engine.y.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.engine.y.b f2178e;
    private com.bumptech.glide.load.engine.z.h f;
    private com.bumptech.glide.load.engine.a0.a g;
    private com.bumptech.glide.load.engine.a0.a h;
    private com.bumptech.glide.load.engine.z.a.InterfaceC0125a i;
    private com.bumptech.glide.load.engine.z.i j;
    private com.bumptech.glide.l.d k;
    private p.b n;
    private com.bumptech.glide.load.engine.a0.a o;
    private boolean p;
    private List<com.bumptech.glide.request.f<Object>> q;
    private final Map<Class<?>, i<?, ?>> a = new u.b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f2177b = new f.a();
    private int l = 4;
    private com.bumptech.glide.c.a m = new a(this);

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements com.bumptech.glide.c.a {
        a(d dVar) {
        }

        @Override // com.bumptech.glide.c.a
        public com.bumptech.glide.request.g F() {
            return new com.bumptech.glide.request.g();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class c {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class C0115d {
        private C0115d() {
        }
    }

    com.bumptech.glide.c a(Context context) {
        if (this.g == null) {
            this.g = com.bumptech.glide.load.engine.a0.a.g();
        }
        if (this.h == null) {
            this.h = com.bumptech.glide.load.engine.a0.a.e();
        }
        if (this.o == null) {
            this.o = com.bumptech.glide.load.engine.a0.a.c();
        }
        if (this.j == null) {
            this.j = new com.bumptech.glide.load.engine.z.i.a(context).a();
        }
        if (this.k == null) {
            this.k = new com.bumptech.glide.l.f();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new k(iB);
            } else {
                this.d = new com.bumptech.glide.load.engine.y.f();
            }
        }
        if (this.f2178e == null) {
            this.f2178e = new com.bumptech.glide.load.engine.y.j(this.j.a());
        }
        if (this.f == null) {
            this.f = new com.bumptech.glide.load.engine.z.g(this.j.d());
        }
        if (this.i == null) {
            this.i = new com.bumptech.glide.load.engine.z.f(context);
        }
        if (this.c == null) {
            this.c = new j(this.f, this.i, this.h, this.g, com.bumptech.glide.load.engine.a0.a.h(), this.o, this.p);
        }
        List<com.bumptech.glide.request.f<Object>> list = this.q;
        if (list == null) {
            this.q = Collections.emptyList();
        } else {
            this.q = Collections.unmodifiableList(list);
        }
        f fVarB = this.f2177b.b();
        return new com.bumptech.glide.c(context, this.c, this.f, this.d, this.f2178e, new p(this.n, fVarB), this.k, this.l, this.m, this.a, this.q, fVarB);
    }

    void b(p.b bVar) {
        this.n = bVar;
    }
}
