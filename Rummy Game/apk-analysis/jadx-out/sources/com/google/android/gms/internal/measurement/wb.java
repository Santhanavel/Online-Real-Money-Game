package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class wb implements vb {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        a = r6VarA.f("measurement.androidId.delete_feature", true);
        r6VarA.f("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.vb
    public final boolean zza() {
        return ((Boolean) a.b()).booleanValue();
    }
}
