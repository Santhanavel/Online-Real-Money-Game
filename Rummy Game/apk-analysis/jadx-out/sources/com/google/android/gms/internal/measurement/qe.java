package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class qe implements oe {
    public static final u6 a = new r6(k6.a("com.google.android.gms.measurement")).a().f("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.oe
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.oe
    public final boolean zza() {
        return true;
    }
}
