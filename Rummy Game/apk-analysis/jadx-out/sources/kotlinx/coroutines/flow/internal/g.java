package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g<T> extends f<T, T> {
    public /* synthetic */ g(kotlinx.coroutines.flow.e eVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, int i2, kotlin.u.d.g gVar2) {
        this(eVar, (i2 & 2) != 0 ? kotlin.t.h.a : gVar, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected d<T> k(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return new g(this.d, gVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public kotlinx.coroutines.flow.e<T> l() {
        return (kotlinx.coroutines.flow.e<T>) this.d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlinx.coroutines.flow.internal.f
    protected Object s(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objA = this.d.a((kotlinx.coroutines.flow.f<? super S>) fVar, dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }

    public g(kotlinx.coroutines.flow.e<? extends T> eVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(eVar, gVar, i, bufferOverflow);
    }
}
