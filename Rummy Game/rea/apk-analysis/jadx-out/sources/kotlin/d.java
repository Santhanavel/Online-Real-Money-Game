package kotlin;

/* JADX INFO: compiled from: KotlinVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Comparable<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f5834e = e.a();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5835b;
    private final int c;
    private final int d;

    public d(int i, int i2, int i3) {
        this.a = i;
        this.f5835b = i2;
        this.c = i3;
        this.d = b(i, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0020  */
    private final int b(int i, int i2, int i3) {
        boolean z;
        if (i >= 0 && i < 256) {
            if (i2 >= 0 && i2 < 256) {
                z = i3 >= 0 && i3 < 256;
            }
        }
        if (z) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        kotlin.u.d.l.e(dVar, "other");
        return this.d - dVar.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.d == dVar.d;
    }

    public int hashCode() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.f5835b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
