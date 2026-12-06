package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed implements dd {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        a = r6VarA.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        r6VarA.f("measurement.client.sessions.check_on_startup", true);
        r6VarA.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.dd
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.dd
    public final boolean zza() {
        return true;
    }
}
