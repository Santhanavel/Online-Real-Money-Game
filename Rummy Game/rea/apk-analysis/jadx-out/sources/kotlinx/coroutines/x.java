package kotlinx.coroutines;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: classes3.dex */
final class x<T> extends g2 implements w<T> {
    public x(z1 z1Var) {
        super(true);
        j0(z1Var);
    }

    @Override // kotlinx.coroutines.w
    public boolean D(Throwable th) {
        return o0(new b0(th, false, 2, null));
    }

    @Override // kotlinx.coroutines.w
    public boolean E(T t2) {
        return o0(t2);
    }

    @Override // kotlinx.coroutines.g2
    public boolean d0() {
        return true;
    }

    @Override // kotlinx.coroutines.v0
    public Object s(kotlin.t.d<? super T> dVar) {
        return M(dVar);
    }
}
