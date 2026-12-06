package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: classes.dex */
final class q {
    private final Map<com.bumptech.glide.load.c, k<?>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.bumptech.glide.load.c, k<?>> f2278b = new HashMap();

    q() {
    }

    private Map<com.bumptech.glide.load.c, k<?>> b(boolean z) {
        return z ? this.f2278b : this.a;
    }

    k<?> a(com.bumptech.glide.load.c cVar, boolean z) {
        return b(z).get(cVar);
    }

    void c(com.bumptech.glide.load.c cVar, k<?> kVar) {
        b(kVar.p()).put(cVar, kVar);
    }

    void d(com.bumptech.glide.load.c cVar, k<?> kVar) {
        Map<com.bumptech.glide.load.c, k<?>> mapB = b(kVar.p());
        if (kVar.equals(mapB.get(cVar))) {
            mapB.remove(cVar);
        }
    }
}
