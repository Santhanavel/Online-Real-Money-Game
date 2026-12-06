package com.google.android.datatransport.runtime.z.j;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes2.dex */
final class h0 extends q0 {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.p f3393b;
    private final com.google.android.datatransport.runtime.j c;

    h0(long j, com.google.android.datatransport.runtime.p pVar, com.google.android.datatransport.runtime.j jVar) {
        this.a = j;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f3393b = pVar;
        if (jVar == null) {
            throw new NullPointerException("Null event");
        }
        this.c = jVar;
    }

    @Override // com.google.android.datatransport.runtime.z.j.q0
    public com.google.android.datatransport.runtime.j b() {
        return this.c;
    }

    @Override // com.google.android.datatransport.runtime.z.j.q0
    public long c() {
        return this.a;
    }

    @Override // com.google.android.datatransport.runtime.z.j.q0
    public com.google.android.datatransport.runtime.p d() {
        return this.f3393b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.a == q0Var.c() && this.f3393b.equals(q0Var.d()) && this.c.equals(q0Var.b());
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f3393b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.f3393b + ", event=" + this.c + "}";
    }
}
