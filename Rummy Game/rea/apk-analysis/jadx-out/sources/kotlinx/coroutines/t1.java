package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements u1 {
    private final l2 a;

    public t1(l2 l2Var) {
        this.a = l2Var;
    }

    @Override // kotlinx.coroutines.u1
    public boolean a() {
        return false;
    }

    @Override // kotlinx.coroutines.u1
    public l2 g() {
        return this.a;
    }

    public String toString() {
        return r0.c() ? g().E("New") : super.toString();
    }
}
