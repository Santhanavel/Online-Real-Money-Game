package com.google.android.gms.common.api.internal;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 {
    private static final ExecutorService a = p1.c.a.c.b.d.i.a().a(2, new com.google.android.gms.common.util.r.c("GAC_Executor"), 2);

    public static ExecutorService a() {
        return a;
    }
}
