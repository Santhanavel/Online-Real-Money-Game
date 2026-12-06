package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.crash.FirebaseCrash;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class o implements com.google.firebase.analytics.a.a.b {
    private final ExecutorService a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3651b;
    private final FirebaseCrash.a c;

    public o(Context context, ExecutorService executorService, FirebaseCrash.a aVar) {
        this.f3651b = context.getApplicationContext();
        this.a = executorService;
        this.c = aVar;
    }

    @Override // com.google.firebase.analytics.a.a.b
    public final void a(int i, Bundle bundle) {
        if (i != 3 || this.c == null || bundle == null) {
            return;
        }
        this.a.execute(new d(this.f3651b, this.c, bundle.getString("name"), bundle.getLong("timestampInMillis"), bundle.getBundle("params")));
    }
}
