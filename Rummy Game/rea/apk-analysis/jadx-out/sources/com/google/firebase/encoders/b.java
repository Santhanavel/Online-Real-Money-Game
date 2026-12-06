package com.google.firebase.encoders;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f4676b;

    /* JADX INFO: renamed from: com.google.firebase.encoders.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class C0273b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f4677b = null;

        C0273b(String str) {
            this.a = str;
        }

        public b a() {
            return new b(this.a, this.f4677b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f4677b)));
        }

        public <T extends Annotation> C0273b b(T t2) {
            if (this.f4677b == null) {
                this.f4677b = new HashMap();
            }
            this.f4677b.put(t2.annotationType(), t2);
            return this;
        }
    }

    public static C0273b a(String str) {
        return new C0273b(str);
    }

    public static b d(String str) {
        return new b(str, Collections.emptyMap());
    }

    public String b() {
        return this.a;
    }

    public <T extends Annotation> T c(Class<T> cls) {
        return (T) this.f4676b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.f4676b.equals(bVar.f4676b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f4676b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.f4676b.values() + "}";
    }

    private b(String str, Map<Class<?>, Object> map) {
        this.a = str;
        this.f4676b = map;
    }
}
