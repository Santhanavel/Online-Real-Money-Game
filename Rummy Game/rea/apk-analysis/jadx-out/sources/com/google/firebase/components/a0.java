package com.google.firebase.components;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes2.dex */
final class a0 extends m {
    private final Set<Class<?>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<?>> f4442b;
    private final Set<Class<?>> c;
    private final Set<Class<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<Class<?>> f4443e;
    private final Set<Class<?>> f;
    private final o g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements com.google.firebase.l.c {
        private final Set<Class<?>> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.l.c f4444b;

        public a(Set<Class<?>> set, com.google.firebase.l.c cVar) {
            this.a = set;
            this.f4444b = cVar;
        }

        @Override // com.google.firebase.l.c
        public void c(com.google.firebase.l.a<?> aVar) {
            if (!this.a.contains(aVar.b())) {
                throw new DependencyException(String.format("Attempting to publish an undeclared event %s.", aVar));
            }
            this.f4444b.c(aVar);
        }
    }

    a0(n<?> nVar, o oVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (u uVar : nVar.c()) {
            if (uVar.e()) {
                if (uVar.g()) {
                    hashSet4.add(uVar.c());
                } else {
                    hashSet.add(uVar.c());
                }
            } else if (uVar.d()) {
                hashSet3.add(uVar.c());
            } else if (uVar.g()) {
                hashSet5.add(uVar.c());
            } else {
                hashSet2.add(uVar.c());
            }
        }
        if (!nVar.f().isEmpty()) {
            hashSet.add(com.google.firebase.l.c.class);
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.f4442b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.f4443e = Collections.unmodifiableSet(hashSet5);
        this.f = nVar.f();
        this.g = oVar;
    }

    @Override // com.google.firebase.components.m, com.google.firebase.components.o
    public <T> T a(Class<T> cls) {
        if (!this.a.contains(cls)) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t2 = (T) this.g.a(cls);
        return !cls.equals(com.google.firebase.l.c.class) ? t2 : (T) new a(this.f, (com.google.firebase.l.c) t2);
    }

    @Override // com.google.firebase.components.o
    public <T> com.google.firebase.m.b<T> b(Class<T> cls) {
        if (this.f4442b.contains(cls)) {
            return this.g.b(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.o
    public <T> com.google.firebase.m.b<Set<T>> c(Class<T> cls) {
        if (this.f4443e.contains(cls)) {
            return this.g.c(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.m, com.google.firebase.components.o
    public <T> Set<T> d(Class<T> cls) {
        if (this.d.contains(cls)) {
            return this.g.d(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // com.google.firebase.components.o
    public <T> com.google.firebase.m.a<T> e(Class<T> cls) {
        if (this.c.contains(cls)) {
            return this.g.e(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", cls));
    }
}
