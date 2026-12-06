package kotlinx.coroutines;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x2 {
    public static final x2 a = new x2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<j1> f6054b = new ThreadLocal<>();

    private x2() {
    }

    public final j1 a() {
        return f6054b.get();
    }

    public final j1 b() {
        j1 j1Var = f6054b.get();
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1VarA = m1.a();
        f6054b.set(j1VarA);
        return j1VarA;
    }

    public final void c() {
        f6054b.set(null);
    }

    public final void d(j1 j1Var) {
        f6054b.set(j1Var);
    }
}
