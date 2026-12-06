package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.h0;
import kotlinx.coroutines.p1;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends p1 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6042b = new a();
    private static final i0 c = l.f6048b.Y(h0.d("kotlinx.coroutines.io.parallelism", kotlin.x.i.b(64, f0.a()), 0, 0, 12, null));

    private a() {
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        c.N(gVar, runnable);
    }

    @Override // kotlinx.coroutines.i0
    public void T(kotlin.t.g gVar, Runnable runnable) {
        c.T(gVar, runnable);
    }

    @Override // kotlinx.coroutines.i0
    public i0 Y(int i) {
        return l.f6048b.Y(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        N(kotlin.t.h.a, runnable);
    }

    @Override // kotlinx.coroutines.i0
    public String toString() {
        return "Dispatchers.IO";
    }
}
