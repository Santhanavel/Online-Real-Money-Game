package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class lc implements kc {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3730b;
    public static final u6 c;
    public static final u6 d;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).b().a();
        a = r6VarA.f("measurement.enhanced_campaign.client", true);
        f3730b = r6VarA.f("measurement.enhanced_campaign.service", true);
        c = r6VarA.f("measurement.enhanced_campaign.srsltid.client", true);
        d = r6VarA.f("measurement.enhanced_campaign.srsltid.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean E() {
        return ((Boolean) f3730b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean F() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean f() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean zza() {
        return true;
    }
}
