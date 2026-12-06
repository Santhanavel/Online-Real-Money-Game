package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: classes2.dex */
final class n extends CrashlyticsReport.e.d.a.b.AbstractC0251a {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4622b;
    private final String c;
    private final String d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a {
        private Long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4623b;
        private String c;
        private String d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a
        public CrashlyticsReport.e.d.a.b.AbstractC0251a a() {
            String str = "";
            if (this.a == null) {
                str = " baseAddress";
            }
            if (this.f4623b == null) {
                str = str + " size";
            }
            if (this.c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new n(this.a.longValue(), this.f4623b.longValue(), this.c, this.d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a
        public CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a
        public CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a
        public CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a d(long j) {
            this.f4623b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a
        public CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a e(String str) {
            this.d = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a
    public long b() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a
    public String c() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a
    public long d() {
        return this.f4622b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0251a)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.AbstractC0251a abstractC0251a = (CrashlyticsReport.e.d.a.b.AbstractC0251a) obj;
        if (this.a == abstractC0251a.b() && this.f4622b == abstractC0251a.d() && this.c.equals(abstractC0251a.c())) {
            String str = this.d;
            if (str == null) {
                if (abstractC0251a.e() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0251a.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.f4622b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.a + ", size=" + this.f4622b + ", name=" + this.c + ", uuid=" + this.d + "}";
    }

    private n(long j, long j2, String str, String str2) {
        this.a = j;
        this.f4622b = j2;
        this.c = str;
        this.d = str2;
    }
}
