package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.measurement.internal.x7;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c extends e {
    private final x7 a;

    public c(x7 x7Var) {
        super(null);
        r.k(x7Var);
        this.a = x7Var;
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final long D() {
        return this.a.D();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final int a(String str) {
        return this.a.a(str);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final List b(String str, String str2) {
        return this.a.b(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final Map c(String str, String str2, boolean z) {
        return this.a.c(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String d() {
        return this.a.d();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String e() {
        return this.a.e();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void f(Bundle bundle) {
        this.a.f(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String g() {
        return this.a.g();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String h() {
        return this.a.h();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void i(String str, String str2, Bundle bundle) {
        this.a.i(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void j(String str) {
        this.a.j(str);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void k(String str, String str2, Bundle bundle) {
        this.a.k(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void l(String str) {
        this.a.l(str);
    }
}
