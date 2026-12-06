package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
final class w<T> implements kotlin.t.d<T>, kotlin.t.j.a.e {
    private final kotlin.t.d<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.t.g f5944b;

    /* JADX WARN: Multi-variable type inference failed */
    public w(kotlin.t.d<? super T> dVar, kotlin.t.g gVar) {
        this.a = dVar;
        this.f5944b = gVar;
    }

    @Override // kotlin.t.j.a.e
    public kotlin.t.j.a.e getCallerFrame() {
        kotlin.t.d<T> dVar = this.a;
        if (dVar instanceof kotlin.t.j.a.e) {
            return (kotlin.t.j.a.e) dVar;
        }
        return null;
    }

    @Override // kotlin.t.d
    public kotlin.t.g getContext() {
        return this.f5944b;
    }

    @Override // kotlin.t.j.a.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.t.d
    public void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
