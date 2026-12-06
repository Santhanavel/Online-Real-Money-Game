package androidx.work.impl.m;

/* JADX INFO: compiled from: NetworkState.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1810b;
    private boolean c;
    private boolean d;

    public b(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.f1810b = z2;
        this.c = z3;
        this.d = z4;
    }

    public boolean a() {
        return this.a;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.f1810b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.f1810b == bVar.f1810b && this.c == bVar.c && this.d == bVar.d;
    }

    public int hashCode() {
        int i = this.a ? 1 : 0;
        if (this.f1810b) {
            i += 16;
        }
        if (this.c) {
            i += 256;
        }
        return this.d ? i + 4096 : i;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.a), Boolean.valueOf(this.f1810b), Boolean.valueOf(this.c), Boolean.valueOf(this.d));
    }
}
