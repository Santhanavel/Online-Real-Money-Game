package com.google.firebase.components;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes2.dex */
class v implements com.google.firebase.l.d, com.google.firebase.l.c {
    private final Map<Class<?>, ConcurrentHashMap<com.google.firebase.l.b<Object>, Executor>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<com.google.firebase.l.a<?>> f4461b = new ArrayDeque();
    private final Executor c;

    v(Executor executor) {
        this.c = executor;
    }

    private synchronized Set<Map.Entry<com.google.firebase.l.b<Object>, Executor>> f(com.google.firebase.l.a<?> aVar) {
        ConcurrentHashMap<com.google.firebase.l.b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.a.get(aVar.b());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.l.d
    public <T> void a(Class<T> cls, com.google.firebase.l.b<? super T> bVar) {
        b(cls, this.c, bVar);
    }

    @Override // com.google.firebase.l.d
    public synchronized <T> void b(Class<T> cls, Executor executor, com.google.firebase.l.b<? super T> bVar) {
        z.b(cls);
        z.b(bVar);
        z.b(executor);
        if (!this.a.containsKey(cls)) {
            this.a.put(cls, new ConcurrentHashMap<>());
        }
        this.a.get(cls).put(bVar, executor);
    }

    @Override // com.google.firebase.l.c
    public void c(final com.google.firebase.l.a<?> aVar) {
        z.b(aVar);
        synchronized (this) {
            if (this.f4461b != null) {
                this.f4461b.add(aVar);
                return;
            }
            for (final Map.Entry<com.google.firebase.l.b<Object>, Executor> entry : f(aVar)) {
                entry.getValue().execute(new Runnable() { // from class: com.google.firebase.components.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((com.google.firebase.l.b) entry.getKey()).a(aVar);
                    }
                });
            }
        }
    }

    @Override // com.google.firebase.l.d
    public synchronized <T> void d(Class<T> cls, com.google.firebase.l.b<? super T> bVar) {
        z.b(cls);
        z.b(bVar);
        if (this.a.containsKey(cls)) {
            ConcurrentHashMap<com.google.firebase.l.b<Object>, Executor> concurrentHashMap = this.a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(cls);
            }
        }
    }

    void e() {
        Queue<com.google.firebase.l.a<?>> queue;
        synchronized (this) {
            queue = null;
            if (this.f4461b != null) {
                Queue<com.google.firebase.l.a<?>> queue2 = this.f4461b;
                this.f4461b = null;
                queue = queue2;
            }
        }
        if (queue != null) {
            Iterator<com.google.firebase.l.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }
    }
}
