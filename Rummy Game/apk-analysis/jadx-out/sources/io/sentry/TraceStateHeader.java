package io.sentry;

import io.sentry.vendor.Base64;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@ApiStatus.Experimental
public final class TraceStateHeader {
    public static final String TRACE_STATE_HEADER = "tracestate";
    private static final Charset UTF8_CHARSET = Charset.forName("UTF-8");
    private final String value;

    public TraceStateHeader(String str) {
        this.value = str;
    }

    @VisibleForTesting
    static String base64decode(String str) {
        return new String(Base64.decode(str, 3), UTF8_CHARSET);
    }

    @VisibleForTesting
    static String base64encode(String str) {
        return Base64.encodeToString(str.getBytes(UTF8_CHARSET), 3);
    }

    public static TraceStateHeader fromTraceState(TraceState traceState, ISerializer iSerializer, ILogger iLogger) {
        return new TraceStateHeader(base64encode(toJson(traceState, iSerializer, iLogger)));
    }

    private static String toJson(TraceState traceState, ISerializer iSerializer, ILogger iLogger) {
        StringWriter stringWriter = new StringWriter();
        try {
            iSerializer.serialize(traceState, stringWriter);
            return stringWriter.toString();
        } catch (IOException e2) {
            iLogger.log(SentryLevel.ERROR, "Failed to serialize trace state header", e2);
            return "{}";
        }
    }

    public String getName() {
        return TRACE_STATE_HEADER;
    }

    public String getValue() {
        return this.value;
    }
}
