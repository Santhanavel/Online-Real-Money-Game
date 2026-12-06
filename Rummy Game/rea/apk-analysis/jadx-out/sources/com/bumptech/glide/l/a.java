package com.bumptech.glide.l;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ActivityFragmentLifecycle.java */
/* JADX INFO: loaded from: classes.dex */
class a implements l {
    private final Set<m> a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2203b;
    private boolean c;

    a() {
    }

    @Override // com.bumptech.glide.l.l
    public void a(m mVar) {
        this.a.add(mVar);
        if (this.c) {
            mVar.onDestroy();
        } else if (this.f2203b) {
            mVar.onStart();
        } else {
            mVar.onStop();
        }
    }

    @Override // com.bumptech.glide.l.l
    public void b(m mVar) {
        this.a.remove(mVar);
    }

    void c() {
        this.c = true;
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onDestroy();
        }
    }

    void d() {
        this.f2203b = true;
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStart();
        }
    }

    void e() {
        this.f2203b = false;
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStop();
        }
    }
}
