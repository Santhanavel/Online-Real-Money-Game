package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q8 implements v9 {
    private static final q8 a = new q8();

    private q8() {
    }

    public static q8 c() {
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.v9
    public final u9 a(Class cls) {
        if (!v8.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (u9) v8.m(cls.asSubclass(v8.class)).v(3, null, null);
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.v9
    public final boolean b(Class cls) {
        return v8.class.isAssignableFrom(cls);
    }
}
