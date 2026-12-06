package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l8 {
    private static final j8 a = new k8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j8 f3728b;

    static {
        j8 j8Var;
        try {
            j8Var = (j8) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            j8Var = null;
        }
        f3728b = j8Var;
    }

    static j8 a() {
        j8 j8Var = f3728b;
        if (j8Var != null) {
            return j8Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static j8 b() {
        return a;
    }
}
