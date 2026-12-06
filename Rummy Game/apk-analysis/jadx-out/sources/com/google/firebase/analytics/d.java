package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.a3;
import com.google.android.gms.measurement.internal.x7;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d implements x7 {
    final /* synthetic */ a3 a;

    d(a3 a3Var) {
        this.a = a3Var;
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final long D() {
        return this.a.t();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final int a(String str) {
        return this.a.s(str);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final List b(String str, String str2) {
        return this.a.E(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final Map c(String str, String str2, boolean z) {
        return this.a.F(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String d() {
        return this.a.C();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String e() {
        return this.a.D();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void f(Bundle bundle) {
        this.a.d(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String g() {
        return this.a.A();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String h() {
        return this.a.B();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void i(String str, String str2, Bundle bundle) {
        this.a.N(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void j(String str) {
        this.a.J(str);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void k(String str, String str2, Bundle bundle) {
        this.a.K(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void l(String str) {
        this.a.L(str);
    }
}
