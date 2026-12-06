package kotlinx.coroutines.flow;

import java.util.List;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
final class v<T> implements x<T>, Object<T>, kotlinx.coroutines.flow.internal.o<T> {
    private final /* synthetic */ x<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public v(x<? extends T> xVar, z1 z1Var) {
        this.a = xVar;
    }

    @Override // kotlinx.coroutines.flow.x, kotlinx.coroutines.flow.e
    public Object a(f<? super T> fVar, kotlin.t.d<?> dVar) {
        return this.a.a(fVar, dVar);
    }

    @Override // kotlinx.coroutines.flow.x
    public List<T> c() {
        return this.a.c();
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public e<T> d(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return z.e(this, gVar, i, bufferOverflow);
    }
}
