package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class p9 implements ja {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v9 f3749b = new m9();
    private final v9 a;

    public p9() {
        v9 v9Var;
        v9[] v9VarArr = new v9[2];
        v9VarArr[0] = q8.c();
        try {
            v9Var = (v9) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            v9Var = f3749b;
        }
        v9VarArr[1] = v9Var;
        o9 o9Var = new o9(v9VarArr);
        b9.f(o9Var, "messageInfoFactory");
        this.a = o9Var;
    }

    private static boolean b(u9 u9Var) {
        return u9Var.E() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final ia a(Class cls) {
        ka.g(cls);
        u9 u9VarA = this.a.a(cls);
        if (u9VarA.D()) {
            return v8.class.isAssignableFrom(cls) ? ba.j(ka.b(), l8.b(), u9VarA.zza()) : ba.j(ka.b0(), l8.a(), u9VarA.zza());
        }
        if (v8.class.isAssignableFrom(cls)) {
            return b(u9VarA) ? aa.F(cls, u9VarA, da.b(), k9.d(), ka.b(), l8.b(), t9.b()) : aa.F(cls, u9VarA, da.b(), k9.d(), ka.b(), null, t9.b());
        }
        return b(u9VarA) ? aa.F(cls, u9VarA, da.a(), k9.c(), ka.b0(), l8.a(), t9.a()) : aa.F(cls, u9VarA, da.a(), k9.c(), ka.a(), null, t9.a());
    }
}
