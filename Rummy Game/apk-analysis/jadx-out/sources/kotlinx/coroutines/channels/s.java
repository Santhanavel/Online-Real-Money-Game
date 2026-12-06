package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface s<E> {
    void b(CancellationException cancellationException);

    Object e();

    Object g(kotlin.t.d<? super h<? extends E>> dVar);
}
