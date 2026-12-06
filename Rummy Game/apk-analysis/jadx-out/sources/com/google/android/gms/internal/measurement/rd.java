package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class rd implements qd {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3764b;
    public static final u6 c;
    public static final u6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u6 f3765e;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        a = r6VarA.f("measurement.test.boolean_flag", false);
        f3764b = r6VarA.c("measurement.test.double_flag", -3.0d);
        c = r6VarA.d("measurement.test.int_flag", -2L);
        d = r6VarA.d("measurement.test.long_flag", -1L);
        f3765e = r6VarA.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.qd
    public final long D() {
        return ((Long) c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.qd
    public final long E() {
        return ((Long) d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.qd
    public final String F() {
        return (String) f3765e.b();
    }

    @Override // com.google.android.gms.internal.measurement.qd
    public final boolean f() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qd
    public final double zza() {
        return ((Double) f3764b.b()).doubleValue();
    }
}
