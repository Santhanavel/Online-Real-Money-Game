package okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: compiled from: StreamResetException.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(ErrorCode errorCode) {
        super("stream was reset: " + errorCode);
        kotlin.u.d.l.e(errorCode, "errorCode");
        this.a = errorCode;
    }
}
