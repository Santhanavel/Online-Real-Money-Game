package com.bumptech.glide.p.l;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final g<Object> a = new C0138a();

    /* JADX INFO: renamed from: com.bumptech.glide.p.l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0138a implements g<Object> {
        C0138a() {
        }

        @Override // com.bumptech.glide.p.l.a.g
        public void a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.p.l.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // com.bumptech.glide.p.l.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T create();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements androidx.core.util.e<T> {
        private final d<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f2405b;
        private final androidx.core.util.e<T> c;

        e(androidx.core.util.e<T> eVar, d<T> dVar, g<T> gVar) {
            this.c = eVar;
            this.a = dVar;
            this.f2405b = gVar;
        }

        @Override // androidx.core.util.e
        public boolean a(T t2) {
            if (t2 instanceof f) {
                ((f) t2).e().b(true);
            }
            this.f2405b.a(t2);
            return this.c.a(t2);
        }

        @Override // androidx.core.util.e
        public T b() {
            T tB = this.c.b();
            if (tB == null) {
                tB = this.a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).e().b(false);
            }
            return tB;
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        com.bumptech.glide.p.l.c e();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(T t2);
    }

    private static <T extends f> androidx.core.util.e<T> a(androidx.core.util.e<T> eVar, d<T> dVar) {
        return b(eVar, dVar, c());
    }

    private static <T> androidx.core.util.e<T> b(androidx.core.util.e<T> eVar, d<T> dVar, g<T> gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) a;
    }

    public static <T extends f> androidx.core.util.e<T> d(int i, d<T> dVar) {
        return a(new androidx.core.util.f(i), dVar);
    }

    public static <T> androidx.core.util.e<List<T>> e() {
        return f(20);
    }

    public static <T> androidx.core.util.e<List<T>> f(int i) {
        return b(new androidx.core.util.f(i), new b(), new c());
    }
}
