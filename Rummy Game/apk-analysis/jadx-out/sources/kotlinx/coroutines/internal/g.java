package kotlinx.coroutines.internal;

import kotlinx.coroutines.o0;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements o0 {
    private final kotlin.t.g a;

    public g(kotlin.t.g gVar) {
        this.a = gVar;
    }

    @Override // kotlinx.coroutines.o0
    public kotlin.t.g j() {
        return this.a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + j() + ')';
    }
}
