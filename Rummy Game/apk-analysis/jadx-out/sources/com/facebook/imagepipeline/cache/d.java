package com.facebook.imagepipeline.cache;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: BoundedLinkedHashSet.java */
/* JADX INFO: loaded from: classes.dex */
public class d<E> {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedHashSet<E> f2813b;

    public d(int i) {
        this.f2813b = new LinkedHashSet<>(i);
        this.a = i;
    }

    public synchronized boolean a(E e2) {
        if (this.f2813b.size() == this.a) {
            this.f2813b.remove(this.f2813b.iterator().next());
        }
        this.f2813b.remove(e2);
        return this.f2813b.add(e2);
    }

    public synchronized boolean b(E e2) {
        return this.f2813b.contains(e2);
    }
}
