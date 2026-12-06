package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class da {
    private static final ca a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ca f3683b;

    static {
        ca caVar;
        try {
            caVar = (ca) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            caVar = null;
        }
        a = caVar;
        f3683b = new ca();
    }

    static ca a() {
        return a;
    }

    static ca b() {
        return f3683b;
    }
}
