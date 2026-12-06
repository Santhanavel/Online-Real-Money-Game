package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class na implements Callable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ua f3954b;

    na(ua uaVar, hb hbVar) {
        this.f3954b = uaVar;
        this.a = hbVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        ua uaVar = this.f3954b;
        String str = this.a.a;
        com.google.android.gms.common.internal.r.k(str);
        if (uaVar.T(str).i(zzah.ANALYTICS_STORAGE) && i.b(this.a.v).i(zzah.ANALYTICS_STORAGE)) {
            return this.f3954b.R(this.a).f0();
        }
        this.f3954b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
