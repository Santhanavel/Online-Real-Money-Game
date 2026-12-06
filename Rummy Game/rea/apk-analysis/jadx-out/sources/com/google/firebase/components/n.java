package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n<T> {
    private final Set<Class<? super T>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<u> f4450b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q<T> f4451e;
    private final Set<Class<?>> f;

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {
        private final Set<Class<? super T>> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<u> f4452b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q<T> f4453e;
        private Set<Class<?>> f;

        static /* synthetic */ b a(b bVar) {
            bVar.g();
            return bVar;
        }

        private b<T> g() {
            this.d = 1;
            return this;
        }

        private b<T> h(int i) {
            z.d(this.c == 0, "Instantiation type has already been set.");
            this.c = i;
            return this;
        }

        private void i(Class<?> cls) {
            z.a(!this.a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(u uVar) {
            z.c(uVar, "Null dependency");
            i(uVar.c());
            this.f4452b.add(uVar);
            return this;
        }

        public b<T> c() {
            h(1);
            return this;
        }

        public n<T> d() {
            z.d(this.f4453e != null, "Missing required property: factory.");
            return new n<>(new HashSet(this.a), new HashSet(this.f4452b), this.c, this.d, this.f4453e, this.f);
        }

        public b<T> e() {
            h(2);
            return this;
        }

        public b<T> f(q<T> qVar) {
            z.c(qVar, "Null factory");
            this.f4453e = qVar;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.a = new HashSet();
            this.f4452b = new HashSet();
            this.c = 0;
            this.d = 0;
            this.f = new HashSet();
            z.c(cls, "Null interface");
            this.a.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
            }
            Collections.addAll(this.a, clsArr);
        }
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> b(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> n<T> g(final T t2, Class<T> cls) {
        b bVarH = h(cls);
        bVarH.f(new q() { // from class: com.google.firebase.components.b
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                Object obj = t2;
                n.l(obj, oVar);
                return obj;
            }
        });
        return bVarH.d();
    }

    public static <T> b<T> h(Class<T> cls) {
        b<T> bVarA = a(cls);
        b.a(bVarA);
        return bVarA;
    }

    static /* synthetic */ Object l(Object obj, o oVar) {
        return obj;
    }

    static /* synthetic */ Object m(Object obj, o oVar) {
        return obj;
    }

    @SafeVarargs
    public static <T> n<T> n(final T t2, Class<T> cls, Class<? super T>... clsArr) {
        b bVarB = b(cls, clsArr);
        bVarB.f(new q() { // from class: com.google.firebase.components.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                Object obj = t2;
                n.m(obj, oVar);
                return obj;
            }
        });
        return bVarB.d();
    }

    public Set<u> c() {
        return this.f4450b;
    }

    public q<T> d() {
        return this.f4451e;
    }

    public Set<Class<? super T>> e() {
        return this.a;
    }

    public Set<Class<?>> f() {
        return this.f;
    }

    public boolean i() {
        return this.c == 1;
    }

    public boolean j() {
        return this.c == 2;
    }

    public boolean k() {
        return this.d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{" + this.c + ", type=" + this.d + ", deps=" + Arrays.toString(this.f4450b.toArray()) + "}";
    }

    private n(Set<Class<? super T>> set, Set<u> set2, int i, int i2, q<T> qVar, Set<Class<?>> set3) {
        this.a = Collections.unmodifiableSet(set);
        this.f4450b = Collections.unmodifiableSet(set2);
        this.c = i;
        this.d = i2;
        this.f4451e = qVar;
        this.f = Collections.unmodifiableSet(set3);
    }
}
