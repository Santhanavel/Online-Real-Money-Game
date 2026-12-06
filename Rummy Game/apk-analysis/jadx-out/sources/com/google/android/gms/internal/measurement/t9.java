package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t9 {
    private static final s9 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s9 f3775b;

    static {
        s9 s9Var;
        try {
            s9Var = (s9) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s9Var = null;
        }
        a = s9Var;
        f3775b = new s9();
    }

    static s9 a() {
        return a;
    }

    static s9 b() {
        return f3775b;
    }
}
