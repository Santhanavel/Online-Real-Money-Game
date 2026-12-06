package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k<A, B> implements Serializable {
    private final A a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f5836b;

    public k(A a, B b2) {
        this.a = a;
        this.f5836b = b2;
    }

    public final A a() {
        return this.a;
    }

    public final B b() {
        return this.f5836b;
    }

    public final A c() {
        return this.a;
    }

    public final B d() {
        return this.f5836b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.u.d.l.a(this.a, kVar.a) && kotlin.u.d.l.a(this.f5836b, kVar.f5836b);
    }

    public int hashCode() {
        A a = this.a;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b2 = this.f5836b;
        return iHashCode + (b2 != null ? b2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.a + ", " + this.f5836b + ')';
    }
}
