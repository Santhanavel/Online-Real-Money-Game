package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class r0 implements com.google.android.gms.common.api.e.a {
    final /* synthetic */ com.google.android.gms.common.api.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.f f3593b;
    final /* synthetic */ q.a c;

    r0(com.google.android.gms.common.api.e eVar, com.google.android.gms.tasks.f fVar, q.a aVar, u0 u0Var) {
        this.a = eVar;
        this.f3593b = fVar;
        this.c = aVar;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        if (!status.a0()) {
            this.f3593b.b(b.a(status));
        } else {
            this.f3593b.c(this.c.a(this.a.c(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
