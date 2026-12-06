package kotlinx.coroutines;

/* JADX INFO: compiled from: Unconfined.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a3 extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a3 f5869b = new a3();

    private a3() {
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        d3 d3Var = (d3) gVar.get(d3.f5894b);
        if (d3Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        d3Var.a = true;
    }

    @Override // kotlinx.coroutines.i0
    public boolean W(kotlin.t.g gVar) {
        return false;
    }

    @Override // kotlinx.coroutines.i0
    public i0 Y(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.i0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
