package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JobCancellationException extends CancellationException implements g0<JobCancellationException> {
    public final z1 a;

    public JobCancellationException(String str, Throwable th, z1 z1Var) {
        super(str);
        this.a = z1Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // kotlinx.coroutines.g0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JobCancellationException a() {
        if (!r0.c()) {
            return null;
        }
        String message = getMessage();
        kotlin.u.d.l.c(message);
        return new JobCancellationException(message, this, this.a);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!kotlin.u.d.l.a(jobCancellationException.getMessage(), getMessage()) || !kotlin.u.d.l.a(jobCancellationException.a, this.a) || !kotlin.u.d.l.a(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        if (r0.c()) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.u.d.l.c(message);
        int iHashCode = ((message.hashCode() * 31) + this.a.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause == null ? 0 : cause.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
