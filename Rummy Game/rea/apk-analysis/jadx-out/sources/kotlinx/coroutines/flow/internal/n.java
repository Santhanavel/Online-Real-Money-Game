package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: FlowExceptions.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final void a(AbortFlowException abortFlowException, kotlinx.coroutines.flow.f<?> fVar) {
        if (abortFlowException.a() != fVar) {
            throw abortFlowException;
        }
    }
}
