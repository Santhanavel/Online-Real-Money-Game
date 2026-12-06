package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class bb extends za {
    bb() {
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ int a(Object obj) {
        return ((ab) obj).a();
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ int b(Object obj) {
        return ((ab) obj).b();
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ Object c(Object obj) {
        return ((v8) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2) {
        ab abVar = (ab) obj2;
        return abVar.equals(ab.c()) ? obj : ab.d((ab) obj, abVar);
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ Object e() {
        return ab.e();
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* bridge */ /* synthetic */ void f(Object obj, int i, long j) {
        ((ab) obj).h(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.za
    final void g(Object obj) {
        ((v8) obj).zzc.f();
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ void h(Object obj, Object obj2) {
        ((v8) obj).zzc = (ab) obj2;
    }

    @Override // com.google.android.gms.internal.measurement.za
    final /* synthetic */ void i(Object obj, qb qbVar) throws IOException {
        ((ab) obj).i(qbVar);
    }
}
