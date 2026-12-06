package kotlinx.coroutines.channels;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final <E> e<E> a(int i, BufferOverflow bufferOverflow, kotlin.u.c.l<? super E, kotlin.q> lVar) {
        if (i == -2) {
            return new d(bufferOverflow == BufferOverflow.SUSPEND ? e.R.a() : 1, bufferOverflow, lVar);
        }
        if (i == -1) {
            if ((bufferOverflow != BufferOverflow.SUSPEND ? 0 : 1) != 0) {
                return new m(lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == 0) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new u(lVar) : new d(1, bufferOverflow, lVar);
        }
        if (i != Integer.MAX_VALUE) {
            return (i == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) ? new m(lVar) : new d(i, bufferOverflow, lVar);
        }
        return new n(lVar);
    }

    public static /* synthetic */ e b(int i, BufferOverflow bufferOverflow, kotlin.u.c.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        return a(i, bufferOverflow, lVar);
    }
}
