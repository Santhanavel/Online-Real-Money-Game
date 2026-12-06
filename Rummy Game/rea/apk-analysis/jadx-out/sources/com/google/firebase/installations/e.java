package com.google.firebase.installations;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes2.dex */
final class e extends k {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4715b;
    private final long c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends k.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4716b;
        private Long c;

        b() {
        }

        @Override // com.google.firebase.installations.k.a
        public k a() {
            String str = "";
            if (this.a == null) {
                str = " token";
            }
            if (this.f4716b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new e(this.a, this.f4716b.longValue(), this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.k.a
        public k.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.a = str;
            return this;
        }

        @Override // com.google.firebase.installations.k.a
        public k.a c(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.k.a
        public k.a d(long j) {
            this.f4716b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.firebase.installations.k
    public String b() {
        return this.a;
    }

    @Override // com.google.firebase.installations.k
    public long c() {
        return this.c;
    }

    @Override // com.google.firebase.installations.k
    public long d() {
        return this.f4715b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a.equals(kVar.b()) && this.f4715b == kVar.d() && this.c == kVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.f4715b;
        long j2 = this.c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.f4715b + ", tokenCreationTimestamp=" + this.c + "}";
    }

    private e(String str, long j, long j2) {
        this.a = str;
        this.f4715b = j;
        this.c = j2;
    }
}
