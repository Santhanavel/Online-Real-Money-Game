package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
final class l extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f6048b = new l();

    private l() {
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        b.g.i0(runnable, k.g, false);
    }

    @Override // kotlinx.coroutines.i0
    public void T(kotlin.t.g gVar, Runnable runnable) {
        b.g.i0(runnable, k.g, true);
    }
}
