package com.google.android.datatransport.runtime.z.j;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes2.dex */
final class g0 extends k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3388b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3389e;
    private final int f;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends k0.a {
        private Long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3390b;
        private Integer c;
        private Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f3391e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0 a() {
            String str = "";
            if (this.a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f3390b == null) {
                str = str + " loadBatchSize";
            }
            if (this.c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f3391e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new g0(this.a.longValue(), this.f3390b.intValue(), this.c.intValue(), this.d.longValue(), this.f3391e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0.a d(int i) {
            this.f3390b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0.a e(int i) {
            this.f3391e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.z.j.k0.a
        k0.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.z.j.k0
    int b() {
        return this.d;
    }

    @Override // com.google.android.datatransport.runtime.z.j.k0
    long c() {
        return this.f3389e;
    }

    @Override // com.google.android.datatransport.runtime.z.j.k0
    int d() {
        return this.c;
    }

    @Override // com.google.android.datatransport.runtime.z.j.k0
    int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f3388b == k0Var.f() && this.c == k0Var.d() && this.d == k0Var.b() && this.f3389e == k0Var.c() && this.f == k0Var.e();
    }

    @Override // com.google.android.datatransport.runtime.z.j.k0
    long f() {
        return this.f3388b;
    }

    public int hashCode() {
        long j = this.f3388b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.f3389e;
        return this.f ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f3388b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.f3389e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    private g0(long j, int i, int i2, long j2, int i3) {
        this.f3388b = j;
        this.c = i;
        this.d = i2;
        this.f3389e = j2;
        this.f = i3;
    }
}
