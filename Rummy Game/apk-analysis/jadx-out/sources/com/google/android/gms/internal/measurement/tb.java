package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class tb implements sb {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3776b;
    public static final u6 c;
    public static final u6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u6 f3777e;
    public static final u6 f;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).b().a();
        a = r6VarA.f("measurement.adid_zero.app_instance_id_fix", true);
        f3776b = r6VarA.f("measurement.adid_zero.service", true);
        c = r6VarA.f("measurement.adid_zero.adid_uid", true);
        d = r6VarA.f("measurement.adid_zero.remove_lair_if_adidzero_false", true);
        f3777e = r6VarA.f("measurement.adid_zero.remove_lair_if_userid_cleared", true);
        f = r6VarA.f("measurement.adid_zero.remove_lair_on_id_value_change_only", true);
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean E() {
        return ((Boolean) f3776b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean F() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean a() {
        return ((Boolean) f3777e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean b() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean f() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.sb
    public final boolean zza() {
        return true;
    }
}
