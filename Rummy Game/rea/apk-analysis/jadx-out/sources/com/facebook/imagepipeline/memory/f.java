package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: Bucket.java */
/* JADX INFO: loaded from: classes.dex */
class f<V> {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2871b;
    final Queue c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2872e;

    public f(int i, int i2, int i3, boolean z) {
        p1.b.d.c.k.i(i > 0);
        p1.b.d.c.k.i(i2 >= 0);
        p1.b.d.c.k.i(i3 >= 0);
        this.a = i;
        this.f2871b = i2;
        this.c = new LinkedList();
        this.f2872e = i3;
        this.d = z;
    }

    void a(V v) {
        this.c.add(v);
    }

    public void b() {
        p1.b.d.c.k.i(this.f2872e > 0);
        this.f2872e--;
    }

    @Deprecated
    public V c() {
        V vG = g();
        if (vG != null) {
            this.f2872e++;
        }
        return vG;
    }

    int d() {
        return this.c.size();
    }

    public void e() {
        this.f2872e++;
    }

    public boolean f() {
        return this.f2872e + d() > this.f2871b;
    }

    public V g() {
        return (V) this.c.poll();
    }

    public void h(V v) {
        p1.b.d.c.k.g(v);
        if (this.d) {
            p1.b.d.c.k.i(this.f2872e > 0);
            this.f2872e--;
            a(v);
        } else {
            int i = this.f2872e;
            if (i <= 0) {
                p1.b.d.d.a.k("BUCKET", "Tried to release value %s from an empty bucket!", v);
            } else {
                this.f2872e = i - 1;
                a(v);
            }
        }
    }
}
