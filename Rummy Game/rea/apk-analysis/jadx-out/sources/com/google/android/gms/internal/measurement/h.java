package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements q {
    private final q a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3706b;

    public h() {
        throw null;
    }

    public h(String str) {
        this.a = q.G;
        this.f3706b = str;
    }

    public h(String str, q qVar) {
        this.a = qVar;
        this.f3706b = str;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q F() {
        return new h(this.f3706b, this.a.F());
    }

    public final q a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean b() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final String c() {
        return this.f3706b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3706b.equals(hVar.f3706b) && this.a.equals(hVar.a);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double g() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String h() {
        throw new IllegalStateException("Control is not a String");
    }

    public final int hashCode() {
        return (this.f3706b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q j(String str, v4 v4Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }
}
