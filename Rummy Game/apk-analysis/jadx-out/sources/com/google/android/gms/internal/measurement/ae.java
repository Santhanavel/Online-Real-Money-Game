package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ae implements zd {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3663b;
    public static final u6 c;
    public static final u6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u6 f3664e;
    public static final u6 f;
    public static final u6 g;
    public static final u6 h;
    public static final u6 i;
    public static final u6 j;
    public static final u6 k;
    public static final u6 l;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).b().a();
        a = r6VarA.f("measurement.redaction.app_instance_id", true);
        f3663b = r6VarA.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        c = r6VarA.f("measurement.redaction.config_redacted_fields", true);
        d = r6VarA.f("measurement.redaction.device_info", true);
        f3664e = r6VarA.f("measurement.redaction.e_tag", false);
        f = r6VarA.f("measurement.redaction.enhanced_uid", true);
        g = r6VarA.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        h = r6VarA.f("measurement.redaction.google_signals", true);
        i = r6VarA.f("measurement.redaction.no_aiid_in_config_request", true);
        j = r6VarA.f("measurement.redaction.upload_redacted_fields", true);
        k = r6VarA.f("measurement.redaction.upload_subdomain_override", true);
        l = r6VarA.f("measurement.redaction.user_id", true);
        r6VarA.d("measurement.id.redaction", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean E() {
        return ((Boolean) f3663b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean F() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean a() {
        return ((Boolean) f3664e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean b() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean c() {
        return ((Boolean) l.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean d() {
        return ((Boolean) i.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean e() {
        return ((Boolean) j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean f() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean g() {
        return ((Boolean) g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean h() {
        return ((Boolean) h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean i() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zd
    public final boolean zza() {
        return true;
    }
}
