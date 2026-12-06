package io.sentry;

import io.sentry.protocol.Message;
import io.sentry.protocol.SentryId;

/* JADX INFO: compiled from: ISentryClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d0 {
    public static SentryId $default$captureMessage(ISentryClient _this, String str, SentryLevel sentryLevel, Scope scope) {
        SentryEvent sentryEvent = new SentryEvent();
        Message message = new Message();
        message.setFormatted(str);
        sentryEvent.setMessage(message);
        sentryEvent.setLevel(sentryLevel);
        return _this.captureEvent(sentryEvent, scope);
    }
}
