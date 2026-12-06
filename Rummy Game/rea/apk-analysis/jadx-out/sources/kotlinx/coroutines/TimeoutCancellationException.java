package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TimeoutCancellationException extends CancellationException implements g0<TimeoutCancellationException> {
    public final z1 a;

    public TimeoutCancellationException(String str, z1 z1Var) {
        super(str);
        this.a = z1Var;
    }

    @Override // kotlinx.coroutines.g0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TimeoutCancellationException a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.a);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }

    public TimeoutCancellationException(String str) {
        this(str, null);
    }
}
