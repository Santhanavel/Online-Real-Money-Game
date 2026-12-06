package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static <R extends i> e<R> a(R r, d dVar) {
        com.google.android.gms.common.internal.r.l(r, "Result must not be null");
        com.google.android.gms.common.internal.r.b(!r.getStatus().a0(), "Status code must not be SUCCESS");
        p pVar = new p(dVar, r);
        pVar.i(r);
        return pVar;
    }

    public static e<Status> b(Status status, d dVar) {
        com.google.android.gms.common.internal.r.l(status, "Result must not be null");
        s sVar = new s(dVar);
        sVar.i(status);
        return sVar;
    }
}
