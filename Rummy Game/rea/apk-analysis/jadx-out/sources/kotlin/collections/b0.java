package kotlin.collections;

/* JADX INFO: compiled from: IndexedValue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b0<T> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f5823b;

    public b0(int i, T t2) {
        this.a = i;
        this.f5823b = t2;
    }

    public final int a() {
        return this.a;
    }

    public final T b() {
        return this.f5823b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.a == b0Var.a && kotlin.u.d.l.a(this.f5823b, b0Var.f5823b);
    }

    public int hashCode() {
        int i = this.a * 31;
        T t2 = this.f5823b;
        return i + (t2 == null ? 0 : t2.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.f5823b + ')';
    }
}
