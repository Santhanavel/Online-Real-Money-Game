package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l0 implements com.google.android.gms.common.api.internal.e<g> {
    private final com.google.android.gms.tasks.f<f> a;

    public l0(com.google.android.gms.tasks.f<f> fVar) {
        this.a = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        g gVar = (g) obj;
        Status status = gVar.getStatus();
        if (status.a0()) {
            this.a.c(new f(gVar));
        } else if (status.T()) {
            this.a.b(new ResolvableApiException(status));
        } else {
            this.a.b(new ApiException(status));
        }
    }
}
