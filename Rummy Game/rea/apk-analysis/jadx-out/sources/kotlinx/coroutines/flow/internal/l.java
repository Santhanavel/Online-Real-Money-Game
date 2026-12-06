package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.internal.c0;

/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
final class l<T> extends c0<T> {
    public l(kotlin.t.g gVar, kotlin.t.d<? super T> dVar) {
        super(gVar, dVar);
    }

    @Override // kotlinx.coroutines.g2
    public boolean U(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return P(th);
    }
}
