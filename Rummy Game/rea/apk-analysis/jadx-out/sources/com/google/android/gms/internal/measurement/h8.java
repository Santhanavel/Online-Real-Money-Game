package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h8 {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3707b;

    h8(Object obj, int i) {
        this.a = obj;
        this.f3707b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h8)) {
            return false;
        }
        h8 h8Var = (h8) obj;
        return this.a == h8Var.a && this.f3707b == h8Var.f3707b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.f3707b;
    }
}
