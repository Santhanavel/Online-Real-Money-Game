package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface o<T> extends kotlinx.coroutines.flow.e<T> {

    /* JADX INFO: compiled from: ChannelFlow.kt */
    public static final class a {
        public static /* synthetic */ kotlinx.coroutines.flow.e a(o oVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i2 & 1) != 0) {
                gVar = kotlin.t.h.a;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            if ((i2 & 4) != 0) {
                bufferOverflow = BufferOverflow.SUSPEND;
            }
            return oVar.d(gVar, i, bufferOverflow);
        }
    }

    kotlinx.coroutines.flow.e<T> d(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow);
}
