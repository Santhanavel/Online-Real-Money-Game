package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_StaticSessionData.java */
/* JADX INFO: loaded from: classes2.dex */
final class w extends b0 {
    private final b0.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0.c f4642b;
    private final b0.b c;

    w(b0.a aVar, b0.c cVar, b0.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f4642b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.c = bVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0
    public b0.a a() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0
    public b0.b c() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0
    public b0.c d() {
        return this.f4642b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.a.equals(b0Var.a()) && this.f4642b.equals(b0Var.d()) && this.c.equals(b0Var.c());
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4642b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.f4642b + ", deviceData=" + this.c + "}";
    }
}
