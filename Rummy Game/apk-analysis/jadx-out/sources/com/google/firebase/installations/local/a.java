package com.google.firebase.installations.local;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PersistedInstallation.RegistrationStatus f4724b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4725e;
    private final long f;
    private final String g;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends c.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PersistedInstallation.RegistrationStatus f4726b;
        private String c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f4727e;
        private Long f;
        private String g;

        @Override // com.google.firebase.installations.local.c.a
        public c a() {
            String str = "";
            if (this.f4726b == null) {
                str = " registrationStatus";
            }
            if (this.f4727e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.a, this.f4726b, this.c, this.d, this.f4727e.longValue(), this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a b(String str) {
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a c(long j) {
            this.f4727e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a d(String str) {
            this.a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a e(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a f(String str) {
            this.d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a g(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f4726b = registrationStatus;
            return this;
        }

        @Override // com.google.firebase.installations.local.c.a
        public c.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        b() {
        }

        private b(c cVar) {
            this.a = cVar.d();
            this.f4726b = cVar.g();
            this.c = cVar.b();
            this.d = cVar.f();
            this.f4727e = Long.valueOf(cVar.c());
            this.f = Long.valueOf(cVar.h());
            this.g = cVar.e();
        }
    }

    @Override // com.google.firebase.installations.local.c
    public String b() {
        return this.c;
    }

    @Override // com.google.firebase.installations.local.c
    public long c() {
        return this.f4725e;
    }

    @Override // com.google.firebase.installations.local.c
    public String d() {
        return this.a;
    }

    @Override // com.google.firebase.installations.local.c
    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str3 = this.a;
        if (str3 != null ? str3.equals(cVar.d()) : cVar.d() == null) {
            if (this.f4724b.equals(cVar.g()) && ((str = this.c) != null ? str.equals(cVar.b()) : cVar.b() == null) && ((str2 = this.d) != null ? str2.equals(cVar.f()) : cVar.f() == null) && this.f4725e == cVar.c() && this.f == cVar.h()) {
                String str4 = this.g;
                if (str4 == null) {
                    if (cVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(cVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.c
    public String f() {
        return this.d;
    }

    @Override // com.google.firebase.installations.local.c
    public PersistedInstallation.RegistrationStatus g() {
        return this.f4724b;
    }

    @Override // com.google.firebase.installations.local.c
    public long h() {
        return this.f;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f4724b.hashCode()) * 1000003;
        String str2 = this.c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f4725e;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.g;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.c
    public c.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.a + ", registrationStatus=" + this.f4724b + ", authToken=" + this.c + ", refreshToken=" + this.d + ", expiresInSecs=" + this.f4725e + ", tokenCreationEpochInSecs=" + this.f + ", fisError=" + this.g + "}";
    }

    private a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j, long j2, String str4) {
        this.a = str;
        this.f4724b = registrationStatus;
        this.c = str2;
        this.d = str3;
        this.f4725e = j;
        this.f = j2;
        this.g = str4;
    }
}
