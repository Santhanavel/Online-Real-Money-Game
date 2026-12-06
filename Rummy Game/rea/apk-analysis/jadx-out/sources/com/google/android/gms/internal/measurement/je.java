package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class je implements ie {
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3721b;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).b().a();
        a = r6VarA.f("measurement.collection.enable_session_stitching_token.client.dev", false);
        f3721b = r6VarA.f("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.ie
    public final boolean D() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ie
    public final boolean E() {
        return ((Boolean) f3721b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ie
    public final boolean zza() {
        return true;
    }
}
