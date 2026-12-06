package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r1 {
    public static final i0 a(Executor executor) {
        c1 c1Var = executor instanceof c1 ? (c1) executor : null;
        i0 i0Var = c1Var != null ? c1Var.a : null;
        return i0Var == null ? new q1(executor) : i0Var;
    }

    public static final p1 b(ExecutorService executorService) {
        return new q1(executorService);
    }
}
