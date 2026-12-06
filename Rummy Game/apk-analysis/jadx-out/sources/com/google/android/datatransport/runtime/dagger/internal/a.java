package com.google.android.datatransport.runtime.dagger.internal;

import javax.inject.Provider;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements Provider<T>, com.google.android.datatransport.runtime.w.a<T> {
    private static final Object c = new Object();
    private volatile Provider<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f3331b = c;

    private a(Provider<T> provider) {
        this.a = provider;
    }

    public static <P extends Provider<T>, T> com.google.android.datatransport.runtime.w.a<T> a(P p) {
        if (p instanceof com.google.android.datatransport.runtime.w.a) {
            return (com.google.android.datatransport.runtime.w.a) p;
        }
        d.b(p);
        return new a(p);
    }

    public static <P extends Provider<T>, T> Provider<T> b(P p) {
        d.b(p);
        return p instanceof a ? p : new a(p);
    }

    public static Object c(Object obj, Object obj2) {
        if (!(obj != c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t2 = (T) this.f3331b;
        if (t2 == c) {
            synchronized (this) {
                t2 = (T) this.f3331b;
                if (t2 == c) {
                    t2 = this.a.get();
                    c(this.f3331b, t2);
                    this.f3331b = t2;
                    this.a = null;
                }
            }
        }
        return t2;
    }
}
