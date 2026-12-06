package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v<T> implements kotlinx.coroutines.flow.f<T> {
    private final kotlinx.coroutines.channels.w<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public v(kotlinx.coroutines.channels.w<? super T> wVar) {
        this.a = wVar;
    }

    @Override // kotlinx.coroutines.flow.f
    public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objU = this.a.u(t2, dVar);
        return objU == kotlin.coroutines.intrinsics.c.d() ? objU : kotlin.q.a;
    }
}
