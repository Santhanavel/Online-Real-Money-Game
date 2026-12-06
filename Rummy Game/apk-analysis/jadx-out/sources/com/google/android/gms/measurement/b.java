package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.measurement.internal.q5;
import com.google.android.gms.measurement.internal.w7;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b extends e {
    private final q5 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w7 f3838b;

    public b(q5 q5Var) {
        super(null);
        r.k(q5Var);
        this.a = q5Var;
        this.f3838b = q5Var.I();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final long D() {
        return this.a.N().r0();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final int a(String str) {
        this.f3838b.T(str);
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final List b(String str, String str2) {
        return this.f3838b.c0(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final Map c(String str, String str2, boolean z) {
        return this.f3838b.d0(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String d() {
        return this.f3838b.a0();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String e() {
        return this.f3838b.Y();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void f(Bundle bundle) {
        this.f3838b.E(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String g() {
        return this.f3838b.Y();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final String h() {
        return this.f3838b.Z();
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void i(String str, String str2, Bundle bundle) {
        this.f3838b.s(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void j(String str) {
        this.a.y().l(str, this.a.c().c());
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void k(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.x7
    public final void l(String str) {
        this.a.y().m(str, this.a.c().c());
    }
}
