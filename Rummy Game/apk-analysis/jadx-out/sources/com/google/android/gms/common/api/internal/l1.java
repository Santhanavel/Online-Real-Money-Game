package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class l1 {
    private final b<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.d f3507b;

    /* synthetic */ l1(b bVar, com.google.android.gms.common.d dVar, k1 k1Var) {
        this.a = bVar;
        this.f3507b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l1)) {
            l1 l1Var = (l1) obj;
            if (com.google.android.gms.common.internal.p.b(this.a, l1Var.a) && com.google.android.gms.common.internal.p.b(this.f3507b, l1Var.f3507b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.c(this.a, this.f3507b);
    }

    public final String toString() {
        com.google.android.gms.common.internal.p.a aVarD = com.google.android.gms.common.internal.p.d(this);
        aVarD.a("key", this.a);
        aVarD.a("feature", this.f3507b);
        return aVarD.toString();
    }
}
