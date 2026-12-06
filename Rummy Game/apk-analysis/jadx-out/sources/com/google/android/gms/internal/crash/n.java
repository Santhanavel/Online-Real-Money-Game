package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.crash.FirebaseCrash;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    private final com.google.firebase.analytics.a.a a;

    public n(com.google.firebase.analytics.a.a aVar) {
        this.a = aVar;
    }

    public final void a(Context context, ExecutorService executorService, FirebaseCrash.a aVar) {
        this.a.g("crash", new o(context, executorService, aVar));
    }

    public final void b(boolean z, long j) {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", z ? 1 : 0);
        bundle.putLong(PaymentConstants.TIMESTAMP, j);
        this.a.c("crash", "_ae", bundle);
    }
}
