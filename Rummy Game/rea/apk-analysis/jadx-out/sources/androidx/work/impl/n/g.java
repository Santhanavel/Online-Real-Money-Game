package androidx.work.impl.n;

/* JADX INFO: compiled from: SystemIdInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1824b;

    public g(String str, int i) {
        this.a = str;
        this.f1824b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f1824b != gVar.f1824b) {
            return false;
        }
        return this.a.equals(gVar.a);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f1824b;
    }
}
