package com.bumptech.glide.load.engine.y;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements com.bumptech.glide.load.engine.y.b {
    private final h<a, Object> a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2294b = new b();
    private final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    private final Map<Class<?>, com.bumptech.glide.load.engine.y.a<?>> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2295e;
    private int f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements m {
        private final b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2296b;
        private Class<?> c;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.y.m
        public void a() {
            this.a.c(this);
        }

        void b(int i, Class<?> cls) {
            this.f2296b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2296b == aVar.f2296b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.f2296b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f2296b + "array=" + this.c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends d<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.y.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    public j(int i) {
        this.f2295e = i;
    }

    private void e(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapL = l(cls);
        Integer num = (Integer) navigableMapL.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    private void f() {
        g(this.f2295e);
    }

    private void g(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            com.bumptech.glide.p.j.d(objF);
            com.bumptech.glide.load.engine.y.a aVarH = h(objF);
            this.f -= aVarH.c(objF) * aVarH.b();
            e(aVarH.c(objF), objF.getClass());
            if (Log.isLoggable(aVarH.a(), 2)) {
                Log.v(aVarH.a(), "evicted: " + aVarH.c(objF));
            }
        }
    }

    private <T> com.bumptech.glide.load.engine.y.a<T> h(T t2) {
        return i(t2.getClass());
    }

    private <T> com.bumptech.glide.load.engine.y.a<T> i(Class<T> cls) {
        com.bumptech.glide.load.engine.y.a<T> gVar = (com.bumptech.glide.load.engine.y.a) this.d.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new i();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                gVar = new g();
            }
            this.d.put(cls, gVar);
        }
        return gVar;
    }

    private <T> T j(a aVar) {
        return (T) this.a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.y.a<T> aVarI = i(cls);
        T t2 = (T) j(aVar);
        if (t2 != null) {
            this.f -= aVarI.c(t2) * aVarI.b();
            e(aVarI.c(t2), cls);
        }
        if (t2 != null) {
            return t2;
        }
        if (Log.isLoggable(aVarI.a(), 2)) {
            Log.v(aVarI.a(), "Allocated " + aVar.f2296b + " bytes");
        }
        return aVarI.newArray(aVar.f2296b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i = this.f;
        return i == 0 || this.f2295e / i >= 2;
    }

    private boolean n(int i) {
        return i <= this.f2295e / 2;
    }

    private boolean o(int i, Integer num) {
        return num != null && (m() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.engine.y.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                g(this.f2295e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.y.b
    public synchronized void b() {
        g(0);
    }

    @Override // com.bumptech.glide.load.engine.y.b
    public synchronized <T> T c(int i, Class<T> cls) {
        return (T) k(this.f2294b.e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.y.b
    public synchronized <T> T d(int i, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = l(cls).ceilingKey(Integer.valueOf(i));
        return (T) k(o(i, numCeilingKey) ? this.f2294b.e(numCeilingKey.intValue(), cls) : this.f2294b.e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.y.b
    public synchronized <T> void put(T t2) {
        Class<?> cls = t2.getClass();
        com.bumptech.glide.load.engine.y.a<T> aVarI = i(cls);
        int iC = aVarI.c(t2);
        int iB = aVarI.b() * iC;
        if (n(iB)) {
            a aVarE = this.f2294b.e(iC, cls);
            this.a.d(aVarE, t2);
            NavigableMap<Integer, Integer> navigableMapL = l(cls);
            Integer num = (Integer) navigableMapL.get(Integer.valueOf(aVarE.f2296b));
            Integer numValueOf = Integer.valueOf(aVarE.f2296b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iB;
            f();
        }
    }
}
