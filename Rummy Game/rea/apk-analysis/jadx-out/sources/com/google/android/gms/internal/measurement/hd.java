package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class hd implements gd {
    public static final u6 a;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        r6VarA.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        r6VarA.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        a = r6VarA.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        r6VarA.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.gd
    public final boolean zza() {
        return ((Boolean) a.b()).booleanValue();
    }
}
