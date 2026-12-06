package com.bumptech.glide.l;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    private final Set<com.bumptech.glide.request.d> a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.request.d> f2210b = new ArrayList();
    private boolean c;

    public boolean a(com.bumptech.glide.request.d dVar) {
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(dVar);
        if (!this.f2210b.remove(dVar) && !zRemove) {
            z = false;
        }
        if (z) {
            dVar.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = com.bumptech.glide.p.k.j(this.a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.request.d) it.next());
        }
        this.f2210b.clear();
    }

    public boolean c() {
        return this.c;
    }

    public void d() {
        this.c = true;
        for (com.bumptech.glide.request.d dVar : com.bumptech.glide.p.k.j(this.a)) {
            if (dVar.isRunning() || dVar.k()) {
                dVar.clear();
                this.f2210b.add(dVar);
            }
        }
    }

    public void e() {
        this.c = true;
        for (com.bumptech.glide.request.d dVar : com.bumptech.glide.p.k.j(this.a)) {
            if (dVar.isRunning()) {
                dVar.e();
                this.f2210b.add(dVar);
            }
        }
    }

    public void f() {
        for (com.bumptech.glide.request.d dVar : com.bumptech.glide.p.k.j(this.a)) {
            if (!dVar.k() && !dVar.g()) {
                dVar.clear();
                if (this.c) {
                    this.f2210b.add(dVar);
                } else {
                    dVar.i();
                }
            }
        }
    }

    public void g() {
        this.c = false;
        for (com.bumptech.glide.request.d dVar : com.bumptech.glide.p.k.j(this.a)) {
            if (!dVar.k() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        this.f2210b.clear();
    }

    public void h(com.bumptech.glide.request.d dVar) {
        this.a.add(dVar);
        if (!this.c) {
            dVar.i();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f2210b.add(dVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
