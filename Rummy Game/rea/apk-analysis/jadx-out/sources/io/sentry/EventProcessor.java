package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* JADX INFO: loaded from: classes3.dex */
public interface EventProcessor {
    SentryEvent process(SentryEvent sentryEvent, Object obj);

    SentryTransaction process(SentryTransaction sentryTransaction, Object obj);
}
