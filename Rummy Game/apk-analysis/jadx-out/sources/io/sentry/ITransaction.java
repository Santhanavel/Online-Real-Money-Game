package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes3.dex */
public interface ITransaction extends ISpan {
    @ApiStatus.ScheduledForRemoval
    @Deprecated
    Contexts getContexts();

    SentryId getEventId();

    Span getLatestActiveSpan();

    String getName();

    @ApiStatus.ScheduledForRemoval
    @Deprecated
    Request getRequest();

    List<Span> getSpans();

    Boolean isSampled();

    void setName(String str);

    @ApiStatus.ScheduledForRemoval
    @Deprecated
    void setRequest(Request request);
}
