package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x5 extends s6 {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c7 f3802b;

    x5(Context context, c7 c7Var) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.a = context;
        this.f3802b = c7Var;
    }

    @Override // com.google.android.gms.internal.measurement.s6
    final Context a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.s6
    final c7 b() {
        return this.f3802b;
    }

    public final boolean equals(Object obj) {
        c7 c7Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s6) {
            s6 s6Var = (s6) obj;
            if (this.a.equals(s6Var.a()) && ((c7Var = this.f3802b) != null ? c7Var.equals(s6Var.b()) : s6Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        c7 c7Var = this.f3802b;
        return iHashCode ^ (c7Var == null ? 0 : c7Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f3802b) + "}";
    }
}
