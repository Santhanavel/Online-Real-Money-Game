package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class vc implements uc {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        r6VarA.f("measurement.client.consent.suppress_1p_in_ga4f_install", true);
        a = r6VarA.f("measurement.client.consent.gmpappid_worker_thread_fix", true);
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final boolean zza() {
        return true;
    }
}
