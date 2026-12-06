package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class nd implements md {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        a = r6VarA.f("measurement.validation.internal_limits_internal_event_params", true);
        r6VarA.d("measurement.id.validation.internal_limits_internal_event_params", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.md
    public final boolean zza() {
        return ((Boolean) a.b()).booleanValue();
    }
}
