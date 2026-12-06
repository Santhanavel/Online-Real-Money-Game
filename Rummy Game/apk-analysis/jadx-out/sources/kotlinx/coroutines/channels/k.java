package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.o1;

/* JADX INFO: compiled from: Channels.common.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class k {
    public static final void a(s<?> sVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = o1.a("Channel was consumed, consumer had failed", th);
            }
        }
        sVar.b(cancellationExceptionA);
    }
}
