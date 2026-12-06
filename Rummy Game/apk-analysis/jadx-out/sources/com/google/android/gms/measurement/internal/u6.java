package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u6 {
    final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4018b;
    String c;
    String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f4019e;
    long f;
    com.google.android.gms.internal.measurement.n1 g;
    boolean h;
    final Long i;
    String j;

    public u6(Context context, com.google.android.gms.internal.measurement.n1 n1Var, Long l) {
        this.h = true;
        com.google.android.gms.common.internal.r.k(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.r.k(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (n1Var != null) {
            this.g = n1Var;
            this.f4018b = n1Var.f;
            this.c = n1Var.f3736e;
            this.d = n1Var.d;
            this.h = n1Var.c;
            this.f = n1Var.f3735b;
            this.j = n1Var.h;
            Bundle bundle = n1Var.g;
            if (bundle != null) {
                this.f4019e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
