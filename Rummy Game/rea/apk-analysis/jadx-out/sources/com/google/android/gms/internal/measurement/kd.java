package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class kd implements jd {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        r6VarA.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        r6VarA.f("measurement.lifecycle.app_backgrounded_tracking", true);
        a = r6VarA.f("measurement.lifecycle.app_in_background_parameter", false);
        r6VarA.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.jd
    public final boolean zza() {
        return ((Boolean) a.b()).booleanValue();
    }
}
