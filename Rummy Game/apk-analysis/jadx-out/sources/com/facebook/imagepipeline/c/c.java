package com.facebook.imagepipeline.c;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DiskStorageCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements g {
    private d a;

    public c(d dVar) {
        this.a = dVar;
    }

    public static p1.b.b.a.e b(p1.b.b.a.c cVar, p1.b.b.a.d dVar) {
        return c(cVar, dVar, Executors.newSingleThreadExecutor());
    }

    public static p1.b.b.a.e c(p1.b.b.a.c cVar, p1.b.b.a.d dVar, Executor executor) {
        return new p1.b.b.a.e(dVar, cVar.h(), new p1.b.b.a.e.c(cVar.k(), cVar.j(), cVar.f()), cVar.e(), cVar.d(), cVar.g(), executor, cVar.i());
    }

    @Override // com.facebook.imagepipeline.c.g
    public p1.b.b.a.i a(p1.b.b.a.c cVar) {
        return b(cVar, this.a.a(cVar));
    }
}
