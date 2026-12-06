package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class u implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final f.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f2282b;
    private int c;
    private int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.c f2283e;
    private List<com.bumptech.glide.load.j.n<File, ?>> f;
    private int g;
    private volatile com.bumptech.glide.load.j.n.a<?> h;
    private File i;
    private v j;

    u(g<?> gVar, f.a aVar) {
        this.f2282b = gVar;
        this.a = aVar;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        List<com.bumptech.glide.load.c> listC = this.f2282b.c();
        boolean z = false;
        if (listC.isEmpty()) {
            return false;
        }
        List<Class<?>> listM = this.f2282b.m();
        if (listM.isEmpty()) {
            if (File.class.equals(this.f2282b.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f2282b.i() + " to " + this.f2282b.q());
        }
        while (true) {
            if (this.f != null && a()) {
                this.h = null;
                while (!z && a()) {
                    List<com.bumptech.glide.load.j.n<File, ?>> list = this.f;
                    int i = this.g;
                    this.g = i + 1;
                    this.h = list.get(i).b(this.i, this.f2282b.s(), this.f2282b.f(), this.f2282b.k());
                    if (this.h != null && this.f2282b.t(this.h.c.a())) {
                        this.h.c.f(this.f2282b.l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= listM.size()) {
                int i3 = this.c + 1;
                this.c = i3;
                if (i3 >= listC.size()) {
                    return false;
                }
                this.d = 0;
            }
            com.bumptech.glide.load.c cVar = listC.get(this.c);
            Class<?> cls = listM.get(this.d);
            this.j = new v(this.f2282b.b(), cVar, this.f2282b.o(), this.f2282b.s(), this.f2282b.f(), this.f2282b.r(cls), cls, this.f2282b.k());
            File fileB = this.f2282b.d().b(this.j);
            this.i = fileB;
            if (fileB != null) {
                this.f2283e = cVar;
                this.f = this.f2282b.j(fileB);
                this.g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.a.a(this.j, exc, this.h.c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        com.bumptech.glide.load.j.n.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void d(Object obj) {
        this.a.d(this.f2283e, obj, this.h.c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }
}
