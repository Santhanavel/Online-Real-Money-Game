package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {
    public static final void a(kotlin.t.g gVar, Throwable th) {
        try {
            j0 j0Var = (j0) gVar.get(j0.P);
            if (j0Var == null) {
                k0.a(gVar, th);
            } else {
                j0Var.handleException(gVar, th);
            }
        } catch (Throwable th2) {
            k0.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        kotlin.b.a(runtimeException, th);
        return runtimeException;
    }
}
