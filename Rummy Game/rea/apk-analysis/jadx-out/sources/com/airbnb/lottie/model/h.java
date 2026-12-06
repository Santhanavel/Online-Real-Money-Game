package com.airbnb.lottie.model;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes.dex */
public class h<T> {
    T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f2066b;

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void b(T t2, T t3) {
        this.a = t2;
        this.f2066b = t3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof androidx.core.util.d)) {
            return false;
        }
        androidx.core.util.d dVar = (androidx.core.util.d) obj;
        return a(dVar.a, this.a) && a(dVar.f1255b, this.f2066b);
    }

    public int hashCode() {
        T t2 = this.a;
        int iHashCode = t2 == null ? 0 : t2.hashCode();
        T t3 = this.f2066b;
        return iHashCode ^ (t3 != null ? t3.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.a) + " " + String.valueOf(this.f2066b) + "}";
    }
}
