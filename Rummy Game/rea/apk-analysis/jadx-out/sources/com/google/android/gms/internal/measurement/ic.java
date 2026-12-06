package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ic implements hc {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        r6VarA.f("measurement.client.consent_state_v1", true);
        r6VarA.f("measurement.client.3p_consent_state_v1", true);
        r6VarA.f("measurement.service.consent_state_v1_W36", true);
        a = r6VarA.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final long zza() {
        return ((Long) a.b()).longValue();
    }
}
