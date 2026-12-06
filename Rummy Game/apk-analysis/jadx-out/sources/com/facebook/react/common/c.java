package com.facebook.react.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: compiled from: MapBuilder.java */
    public static final class b<K, V> {
        private Map a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3014b;

        public Map<K, V> a() {
            if (!this.f3014b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.f3014b = false;
            return this.a;
        }

        public b<K, V> b(K k, V v) {
            if (!this.f3014b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.a.put(k, v);
            return this;
        }

        private b() {
            this.a = c.b();
            this.f3014b = true;
        }
    }

    public static <K, V> b<K, V> a() {
        return new b<>();
    }

    public static <K, V> HashMap<K, V> b() {
        return new HashMap<>();
    }

    public static <K, V> Map<K, V> c() {
        return b();
    }

    public static <K, V> Map<K, V> d(K k, V v) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        return mapC;
    }

    public static <K, V> Map<K, V> e(K k, V v, K k2, V v2) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        mapC.put(k2, v2);
        return mapC;
    }

    public static <K, V> Map<K, V> f(K k, V v, K k2, V v2, K k3, V v3) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        mapC.put(k2, v2);
        mapC.put(k3, v3);
        return mapC;
    }

    public static <K, V> Map<K, V> g(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        mapC.put(k2, v2);
        mapC.put(k3, v3);
        mapC.put(k4, v4);
        return mapC;
    }

    public static <K, V> Map<K, V> h(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        mapC.put(k2, v2);
        mapC.put(k3, v3);
        mapC.put(k4, v4);
        mapC.put(k5, v5);
        return mapC;
    }

    public static <K, V> Map<K, V> i(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        Map<K, V> mapC = c();
        mapC.put(k, v);
        mapC.put(k2, v2);
        mapC.put(k3, v3);
        mapC.put(k4, v4);
        mapC.put(k5, v5);
        mapC.put(k6, v6);
        mapC.put(k7, v7);
        return mapC;
    }
}
