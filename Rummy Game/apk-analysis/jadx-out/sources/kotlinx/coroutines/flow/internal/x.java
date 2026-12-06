package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.g0;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
final class x extends kotlinx.coroutines.flow.y<Integer> implements g0<Integer> {
    public x(int i) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        h(Integer.valueOf(i));
    }

    public final boolean a0(int i) {
        boolean zH;
        synchronized (this) {
            zH = h(Integer.valueOf(N().intValue() + i));
        }
        return zH;
    }
}
