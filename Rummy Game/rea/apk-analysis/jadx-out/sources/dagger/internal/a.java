package dagger.internal;

import javax.inject.Provider;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements Provider<T> {
    private static final Object c = new Object();
    private volatile Provider<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f5601b = c;

    private a(Provider<T> provider) {
        this.a = provider;
    }

    public static <P extends Provider<T>, T> Provider<T> a(P p) {
        b.b(p);
        return p instanceof a ? p : new a(p);
    }

    public static Object b(Object obj, Object obj2) {
        if (!(obj != c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t2 = (T) this.f5601b;
        if (t2 == c) {
            synchronized (this) {
                t2 = (T) this.f5601b;
                if (t2 == c) {
                    t2 = this.a.get();
                    b(this.f5601b, t2);
                    this.f5601b = t2;
                    this.a = null;
                }
            }
        }
        return t2;
    }
}
