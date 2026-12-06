package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class pc implements oc {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3751b;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).b().a();
        r6VarA.f("measurement.collection.event_safelist", true);
        a = r6VarA.f("measurement.service.store_null_safelist", true);
        f3751b = r6VarA.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.oc
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.oc
    public final boolean E() {
        return ((Boolean) f3751b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.oc
    public final boolean zza() {
        return true;
    }
}
