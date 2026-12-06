package okhttp3.k0.j.i;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: AndroidLog.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Handler {
    public static final d a = new d();

    private d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        kotlin.u.d.l.e(logRecord, "record");
        c cVar = c.c;
        String loggerName = logRecord.getLoggerName();
        kotlin.u.d.l.d(loggerName, "record.loggerName");
        int iB = e.b(logRecord);
        String message = logRecord.getMessage();
        kotlin.u.d.l.d(message, "record.message");
        cVar.a(loggerName, iB, message, logRecord.getThrown());
    }
}
