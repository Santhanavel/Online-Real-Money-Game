package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
final class i1 implements u1 {
    private final boolean a;

    public i1(boolean z) {
        this.a = z;
    }

    @Override // kotlinx.coroutines.u1
    public boolean a() {
        return this.a;
    }

    @Override // kotlinx.coroutines.u1
    public l2 g() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
