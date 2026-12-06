package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3800e;
    final /* synthetic */ String f;
    final /* synthetic */ Context g;
    final /* synthetic */ Bundle h;
    final /* synthetic */ a3 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x1(a3 a3Var, String str, String str2, Context context, Bundle bundle) {
        super(a3Var, true);
        this.i = a3Var;
        this.f3800e = str;
        this.f = str2;
        this.g = context;
        this.h = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            a3 a3Var = this.i;
            if (a3.r(this.f3800e, this.f)) {
                String str4 = this.f;
                str2 = this.f3800e;
                str3 = str4;
                str = this.i.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            com.google.android.gms.common.internal.r.k(this.g);
            a3 a3Var2 = this.i;
            a3Var2.h = a3Var2.w(this.g, true);
            if (this.i.h == null) {
                Log.w(this.i.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.g, ModuleDescriptor.MODULE_ID);
            int iC = DynamiteModule.c(this.g, ModuleDescriptor.MODULE_ID);
            n1 n1Var = new n1(64000L, Math.max(iA, iC), iC < iA, str, str2, str3, this.h, com.google.android.gms.measurement.internal.j5.a(this.g));
            e1 e1Var = this.i.h;
            com.google.android.gms.common.internal.r.k(e1Var);
            e1Var.initialize(com.google.android.gms.dynamic.b.x(this.g), n1Var, this.a);
        } catch (Exception e2) {
            this.i.o(e2, true, false);
        }
    }
}
