package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: classes2.dex */
final class k extends CrashlyticsReport.e.d {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4610b;
    private final CrashlyticsReport.e.d.a c;
    private final CrashlyticsReport.e.d.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CrashlyticsReport.e.d.AbstractC0261d f4611e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends CrashlyticsReport.e.d.b {
        private Long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4612b;
        private CrashlyticsReport.e.d.a c;
        private CrashlyticsReport.e.d.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CrashlyticsReport.e.d.AbstractC0261d f4613e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d a() {
            String str = "";
            if (this.a == null) {
                str = " timestamp";
            }
            if (this.f4612b == null) {
                str = str + " type";
            }
            if (this.c == null) {
                str = str + " app";
            }
            if (this.d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new k(this.a.longValue(), this.f4612b, this.c, this.d, this.f4613e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b b(CrashlyticsReport.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b c(CrashlyticsReport.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b d(CrashlyticsReport.e.d.AbstractC0261d abstractC0261d) {
            this.f4613e = abstractC0261d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f4612b = str;
            return this;
        }

        b() {
        }

        private b(CrashlyticsReport.e.d dVar) {
            this.a = Long.valueOf(dVar.e());
            this.f4612b = dVar.f();
            this.c = dVar.b();
            this.d = dVar.c();
            this.f4613e = dVar.d();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.a b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.c c() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.AbstractC0261d d() {
        return this.f4611e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d)) {
            return false;
        }
        CrashlyticsReport.e.d dVar = (CrashlyticsReport.e.d) obj;
        if (this.a == dVar.e() && this.f4610b.equals(dVar.f()) && this.c.equals(dVar.b()) && this.d.equals(dVar.c())) {
            CrashlyticsReport.e.d.AbstractC0261d abstractC0261d = this.f4611e;
            if (abstractC0261d == null) {
                if (dVar.d() == null) {
                    return true;
                }
            } else if (abstractC0261d.equals(dVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public String f() {
        return this.f4610b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f4610b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        CrashlyticsReport.e.d.AbstractC0261d abstractC0261d = this.f4611e;
        return (abstractC0261d == null ? 0 : abstractC0261d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.f4610b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.f4611e + "}";
    }

    private k(long j, String str, CrashlyticsReport.e.d.a aVar, CrashlyticsReport.e.d.c cVar, CrashlyticsReport.e.d.AbstractC0261d abstractC0261d) {
        this.a = j;
        this.f4610b = str;
        this.c = aVar;
        this.d = cVar;
        this.f4611e = abstractC0261d;
    }
}
