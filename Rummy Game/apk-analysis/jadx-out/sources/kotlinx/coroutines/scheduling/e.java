package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.p1;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public class e extends p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6043b;
    private final int c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6044e;
    private CoroutineScheduler f = a0();

    public e(int i, int i2, long j, String str) {
        this.f6043b = i;
        this.c = i2;
        this.d = j;
        this.f6044e = str;
    }

    private final CoroutineScheduler a0() {
        return new CoroutineScheduler(this.f6043b, this.c, this.d, this.f6044e);
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        CoroutineScheduler.l(this.f, runnable, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.i0
    public void T(kotlin.t.g gVar, Runnable runnable) {
        CoroutineScheduler.l(this.f, runnable, null, true, 2, null);
    }

    public final void i0(Runnable runnable, h hVar, boolean z) {
        this.f.g(runnable, hVar, z);
    }
}
