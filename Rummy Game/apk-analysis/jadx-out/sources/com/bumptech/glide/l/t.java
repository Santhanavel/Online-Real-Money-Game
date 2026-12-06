package com.bumptech.glide.l;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements m {
    private final Set<com.bumptech.glide.request.j.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void e() {
        this.a.clear();
    }

    public List<com.bumptech.glide.request.j.j<?>> i() {
        return com.bumptech.glide.p.k.j(this.a);
    }

    public void j(com.bumptech.glide.request.j.j<?> jVar) {
        this.a.add(jVar);
    }

    public void k(com.bumptech.glide.request.j.j<?> jVar) {
        this.a.remove(jVar);
    }

    @Override // com.bumptech.glide.l.m
    public void onDestroy() {
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.request.j.j) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.l.m
    public void onStart() {
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.request.j.j) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.l.m
    public void onStop() {
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.request.j.j) it.next()).onStop();
        }
    }
}
