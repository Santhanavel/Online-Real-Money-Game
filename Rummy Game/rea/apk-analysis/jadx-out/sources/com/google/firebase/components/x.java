package com.google.firebase.components;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes2.dex */
class x<T> implements com.google.firebase.m.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f4463b = null;
    private volatile Set<com.google.firebase.m.b<T>> a = Collections.newSetFromMap(new ConcurrentHashMap());

    x(Collection<com.google.firebase.m.b<T>> collection) {
        this.a.addAll(collection);
    }

    static x<?> b(Collection<com.google.firebase.m.b<?>> collection) {
        return new x<>((Set) collection);
    }

    private synchronized void d() {
        Iterator<com.google.firebase.m.b<T>> it = this.a.iterator();
        while (it.hasNext()) {
            this.f4463b.add(it.next().get());
        }
        this.a = null;
    }

    synchronized void a(com.google.firebase.m.b<T> bVar) {
        if (this.f4463b == null) {
            this.a.add(bVar);
        } else {
            this.f4463b.add(bVar.get());
        }
    }

    @Override // com.google.firebase.m.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f4463b == null) {
            synchronized (this) {
                if (this.f4463b == null) {
                    this.f4463b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.f4463b);
    }
}
