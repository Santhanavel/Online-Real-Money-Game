package io.sentry;

import com.google.logging.type.LogSeverity;

/* JADX INFO: loaded from: classes3.dex */
public enum SpanStatus {
    OK(LogSeverity.INFO_VALUE, 299),
    CANCELLED(499),
    INTERNAL_ERROR(LogSeverity.ERROR_VALUE),
    UNKNOWN(LogSeverity.ERROR_VALUE),
    UNKNOWN_ERROR(LogSeverity.ERROR_VALUE),
    INVALID_ARGUMENT(LogSeverity.WARNING_VALUE),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(404),
    ALREADY_EXISTS(409),
    PERMISSION_DENIED(403),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(LogSeverity.WARNING_VALUE),
    ABORTED(409),
    OUT_OF_RANGE(LogSeverity.WARNING_VALUE),
    UNIMPLEMENTED(501),
    UNAVAILABLE(503),
    DATA_LOSS(LogSeverity.ERROR_VALUE),
    UNAUTHENTICATED(401);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    SpanStatus(int i) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i;
    }

    public static SpanStatus fromHttpStatusCode(int i) {
        for (SpanStatus spanStatus : values()) {
            if (spanStatus.matches(i)) {
                return spanStatus;
            }
        }
        return null;
    }

    private boolean matches(int i) {
        return i >= this.minHttpStatusCode && i <= this.maxHttpStatusCode;
    }

    public static SpanStatus fromHttpStatusCode(Integer num, SpanStatus spanStatus) {
        SpanStatus spanStatusFromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : spanStatus;
        return spanStatusFromHttpStatusCode != null ? spanStatusFromHttpStatusCode : spanStatus;
    }

    SpanStatus(int i, int i2) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i2;
    }
}
