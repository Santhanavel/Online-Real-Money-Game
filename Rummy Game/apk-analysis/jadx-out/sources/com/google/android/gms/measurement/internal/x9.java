package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x9 implements Runnable {
    final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f4041b;
    final /* synthetic */ y9 c;

    x9(y9 y9Var, long j, long j2) {
        this.c = y9Var;
        this.a = j;
        this.f4041b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.f4048b.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.w9
            @Override // java.lang.Runnable
            public final void run() {
                x9 x9Var = this.a;
                y9 y9Var = x9Var.c;
                long j = x9Var.a;
                long j2 = x9Var.f4041b;
                y9Var.f4048b.h();
                y9Var.f4048b.a.b().q().a("Application going to the background");
                y9Var.f4048b.a.F().q.a(true);
                Bundle bundle = new Bundle();
                if (!y9Var.f4048b.a.z().D()) {
                    y9Var.f4048b.f3865e.b(j2);
                    y9Var.f4048b.f3865e.d(false, false, j2);
                }
                y9Var.f4048b.a.I().w(ReactScrollViewHelper.AUTO, "_ab", j, bundle);
            }
        });
    }
}
