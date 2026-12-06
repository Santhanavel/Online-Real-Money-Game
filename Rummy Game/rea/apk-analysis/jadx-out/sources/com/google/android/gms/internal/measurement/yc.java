package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc implements xc {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3809b;
    public static final u6 c;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        r6VarA.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        a = r6VarA.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f3809b = r6VarA.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        c = r6VarA.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.xc
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xc
    public final boolean E() {
        return ((Boolean) f3809b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xc
    public final boolean F() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xc
    public final boolean zza() {
        return true;
    }
}
