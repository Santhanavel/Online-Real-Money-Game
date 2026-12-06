package io.sentry;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes3.dex */
@ApiStatus.Internal
public interface TransactionFinishedCallback {
    void execute(ITransaction iTransaction);
}
