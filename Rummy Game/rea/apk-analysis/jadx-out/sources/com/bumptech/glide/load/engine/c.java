package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final List<com.bumptech.glide.load.c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f2251b;
    private final f.a c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.c f2252e;
    private List<com.bumptech.glide.load.j.n<File, ?>> f;
    private int g;
    private volatile com.bumptech.glide.load.j.n.a<?> h;
    private File i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        while (true) {
            boolean z = false;
            if (this.f != null && a()) {
                this.h = null;
                while (!z && a()) {
                    List<com.bumptech.glide.load.j.n<File, ?>> list = this.f;
                    int i = this.g;
                    this.g = i + 1;
                    this.h = list.get(i).b(this.i, this.f2251b.s(), this.f2251b.f(), this.f2251b.k());
                    if (this.h != null && this.f2251b.t(this.h.c.a())) {
                        this.h.c.f(this.f2251b.l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= this.a.size()) {
                return false;
            }
            com.bumptech.glide.load.c cVar = this.a.get(this.d);
            File fileB = this.f2251b.d().b(new d(cVar, this.f2251b.o()));
            this.i = fileB;
            if (fileB != null) {
                this.f2252e = cVar;
                this.f = this.f2251b.j(fileB);
                this.g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.c.a(this.f2252e, exc, this.h.c, DataSource.DATA_DISK_CACHE);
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
        this.c.d(this.f2252e, obj, this.h.c, DataSource.DATA_DISK_CACHE, this.f2252e);
    }

    c(List<com.bumptech.glide.load.c> list, g<?> gVar, f.a aVar) {
        this.d = -1;
        this.a = list;
        this.f2251b = gVar;
        this.c = aVar;
    }
}
