package com.google.firebase.perf.metrics.f;

/* JADX INFO: compiled from: FirebasePerfApplicationInfoValidator.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f4848b = com.google.firebase.perf.g.a.e();
    private final com.google.firebase.perf.v1.c a;

    a(com.google.firebase.perf.v1.c cVar) {
        this.a = cVar;
    }

    private boolean g() {
        com.google.firebase.perf.v1.c cVar = this.a;
        if (cVar == null) {
            f4848b.j("ApplicationInfo is null");
            return false;
        }
        if (!cVar.b0()) {
            f4848b.j("GoogleAppId is null");
            return false;
        }
        if (!this.a.Z()) {
            f4848b.j("AppInstanceId is null");
            return false;
        }
        if (!this.a.a0()) {
            f4848b.j("ApplicationProcessState is null");
            return false;
        }
        if (!this.a.Y()) {
            return true;
        }
        if (!this.a.V().U()) {
            f4848b.j("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.a.V().V()) {
            return true;
        }
        f4848b.j("AndroidAppInfo.sdkVersion is null");
        return false;
    }

    @Override // com.google.firebase.perf.metrics.f.e
    public boolean c() {
        if (g()) {
            return true;
        }
        f4848b.j("ApplicationInfo is invalid");
        return false;
    }
}
