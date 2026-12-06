package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
final class b0<T> {
    public final e<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5899b;
    public final BufferOverflow c;
    public final kotlin.t.g d;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(e<? extends T> eVar, int i, BufferOverflow bufferOverflow, kotlin.t.g gVar) {
        this.a = eVar;
        this.f5899b = i;
        this.c = bufferOverflow;
        this.d = gVar;
    }
}
