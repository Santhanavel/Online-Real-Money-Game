package io.sentry;

import com.xiaomi.mipush.sdk.Constants;
import io.sentry.exception.InvalidSentryTraceHeaderException;
import io.sentry.protocol.SentryId;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryTraceHeader {
    public static final String SENTRY_TRACE_HEADER = "sentry-trace";
    private final Boolean sampled;
    private final SpanId spanId;
    private final SentryId traceId;

    public SentryTraceHeader(SentryId sentryId, SpanId spanId, Boolean bool) {
        this.traceId = sentryId;
        this.spanId = spanId;
        this.sampled = bool;
    }

    public String getName() {
        return SENTRY_TRACE_HEADER;
    }

    public SpanId getSpanId() {
        return this.spanId;
    }

    public SentryId getTraceId() {
        return this.traceId;
    }

    public String getValue() {
        Boolean bool = this.sampled;
        if (bool == null) {
            return String.format("%s-%s", this.traceId, this.spanId);
        }
        Object[] objArr = new Object[3];
        objArr[0] = this.traceId;
        objArr[1] = this.spanId;
        objArr[2] = bool.booleanValue() ? com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE : "0";
        return String.format("%s-%s-%s", objArr);
    }

    public Boolean isSampled() {
        return this.sampled;
    }

    public SentryTraceHeader(String str) throws InvalidSentryTraceHeaderException {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER, -1);
        if (strArrSplit.length >= 2) {
            if (strArrSplit.length == 3) {
                this.sampled = Boolean.valueOf(com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE.equals(strArrSplit[2]));
            } else {
                this.sampled = null;
            }
            try {
                this.traceId = new SentryId(strArrSplit[0]);
                this.spanId = new SpanId(strArrSplit[1]);
                return;
            } catch (Throwable th) {
                throw new InvalidSentryTraceHeaderException(str, th);
            }
        }
        throw new InvalidSentryTraceHeaderException(str);
    }
}
