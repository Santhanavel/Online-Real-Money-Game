package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class k {
    public static final <T> e<T> a(e<? extends T> eVar, int i, BufferOverflow bufferOverflow) {
        int i2;
        BufferOverflow bufferOverflow2;
        boolean z = true;
        if (!(i >= 0 || i == -2 || i == -1)) {
            throw new IllegalArgumentException(kotlin.u.d.l.l("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", Integer.valueOf(i)).toString());
        }
        if (i == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == -1) {
            bufferOverflow2 = BufferOverflow.DROP_OLDEST;
            i2 = 0;
        } else {
            i2 = i;
            bufferOverflow2 = bufferOverflow;
        }
        return eVar instanceof kotlinx.coroutines.flow.internal.o ? kotlinx.coroutines.flow.internal.o.a.a((kotlinx.coroutines.flow.internal.o) eVar, null, i2, bufferOverflow2, 1, null) : new kotlinx.coroutines.flow.internal.g(eVar, null, i2, bufferOverflow2, 2, null);
    }

    public static /* synthetic */ e b(e eVar, int i, BufferOverflow bufferOverflow, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return g.a(eVar, i, bufferOverflow);
    }
}
