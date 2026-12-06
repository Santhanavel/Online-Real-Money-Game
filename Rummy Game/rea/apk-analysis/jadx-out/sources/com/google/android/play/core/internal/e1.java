package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class e1<T> implements f1, c1 {
    private static final Object c = new Object();
    private volatile f1<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f4380b = c;

    private e1(f1<T> f1Var) {
        this.a = f1Var;
    }

    public static <P extends f1<T>, T> f1<T> b(P p) {
        q0.i(p);
        return p instanceof e1 ? p : new e1(p);
    }

    public static <P extends f1<T>, T> c1<T> c(P p) {
        if (p instanceof c1) {
            return (c1) p;
        }
        q0.i(p);
        return new e1(p);
    }

    @Override // com.google.android.play.core.internal.f1
    public final T a() {
        T tA = (T) this.f4380b;
        if (tA == c) {
            synchronized (this) {
                tA = (T) this.f4380b;
                if (tA == c) {
                    tA = this.a.a();
                    Object obj = this.f4380b;
                    if (obj != c && obj != tA) {
                        String strValueOf = String.valueOf(obj);
                        String strValueOf2 = String.valueOf(tA);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 118 + String.valueOf(strValueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(strValueOf);
                        sb.append(" & ");
                        sb.append(strValueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.f4380b = tA;
                    this.a = null;
                }
            }
        }
        return tA;
    }
}
